package com.kempf.uva11308;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.StringTokenizer;

class Main {

	void solve() throws IOException {
		int binders = Integer.parseInt( Main.readln().trim() );
		StringTokenizer tokey;

		for ( int i = 0; i < binders; ++i ) {
			String binderName = Main.readln().toUpperCase();
			System.out.println( binderName );
			tokey = new StringTokenizer( Main.readln() );

			int ingredients = Integer.parseInt( tokey.nextToken() );
			int recipes = Integer.parseInt( tokey.nextToken() );
			int budget = Integer.parseInt( tokey.nextToken() );

			Pantry pantry = loadPantry( ingredients );

			List<Recipe> recipeList = new ArrayList<Recipe>();
			for ( int n = 0; n < recipes; ++n ) {
				Recipe recipe = new Recipe( Main.readln() );
				int k = Integer.parseInt( Main.readln().trim() );

				for ( int m = 0; m < k; ++m ) {
					String[] ingredient = Main.readln().split( " " );
					recipe.addIngredient( pantry.getCost( ingredient[0], Integer.parseInt( ingredient[1] ) ) );
				}

				recipeList.add( recipe );
			}

			Collections.sort( recipeList );
			boolean foundOne = false;
			for ( Recipe recipe : recipeList ) {
				if ( recipe.cost <= budget ) {
					System.out.println( recipe.name );
					foundOne = true;
				}
			}

			if ( !foundOne ) {
				System.out.println( "Too expensive!" );
			}

			System.out.println();
		}
	}

	private Pantry loadPantry( int ingredients ) throws IOException {
		Pantry pantry = new Pantry();
		StringTokenizer toke;

		for ( int i = 0; i < ingredients; ++i ) {
			toke = new StringTokenizer( Main.readln() );
			pantry.addIngredient( toke.nextToken(), Integer.parseInt( toke.nextToken() ) );
		}

		return pantry;
	}

	private static class Recipe implements Comparable<Recipe> {
		private String name;
		private int cost;

		public Recipe( String name ) {
			this.name = name;
		}

		public void addIngredient( int ingredientCost ) {
			cost += ingredientCost;
		}

		@Override
		public int compareTo( Recipe o ) {
			int costDif = cost - o.cost;

			if ( costDif != 0 ) {
				return costDif;
			}

			return name.compareTo( o.name );
		}
	}

	private static class Pantry {
		private Map<String, Integer> ingredientToCost = new HashMap<String, Integer>();

		public void addIngredient( String ingredient, int cost ) {
			ingredientToCost.put( ingredient, cost );
		}

		public int getCost( String ingredient, int units ) {
			return ingredientToCost.get( ingredient ) * units;
		}
	}

	private static BufferedReader br = new BufferedReader( new InputStreamReader( System.in ), 65536 );

	static String readln() throws IOException {
		return br.readLine();
	}

	static class InputReader {
		private BufferedReader reader;
		private StringTokenizer tokenizer;

		public InputReader( InputStream stream ) {
			reader = new BufferedReader( new InputStreamReader( stream ) );
			tokenizer = null;
		}

		public String next() {
			while ( tokenizer == null || !tokenizer.hasMoreTokens() ) {
				try {
					tokenizer = new StringTokenizer( reader.readLine() );
				} catch ( Throwable e ) {
					return null;
				}

			}

			return tokenizer.nextToken();
		}

		public int nextInt() {
			String next = next();

			if ( next == null ) {
				return -1;
			}

			return Integer.parseInt( next );
		}
	}

	public static void main( String args[] ) {
		Main solver = new Main();

		try {
			solver.solve();
		} catch ( Throwable t ) {
			t.printStackTrace();
		}
	}

}
