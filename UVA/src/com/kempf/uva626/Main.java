package com.kempf.uva626;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;
import java.util.StringTokenizer;

class Main {

	void solve() throws IOException {
		InputReader reader = new InputReader( System.in );
		int N;
		Comparator<Eco> ecoComp = new EcoComp();

		while ( ( N = reader.nextInt() ) != -1 ) {
			int[][] grid = new int[ N ][ N ];
			for ( int i = 0; i < N; ++i ) {
				for ( int j = 0; j < N; ++j ) {
					grid[i][j] = reader.nextInt();
				}
			}

			List<Eco> ecos = new ArrayList<Eco>();
			for ( int i = 0; i < N; ++i ) {
				for ( int j = 0; j < N; ++j ) {
					for ( int k = 0; k < N; ++k ) {
						if ( i < j && j < k || i > j && j > k ) {
							if ( grid[i][j] == 1 && grid[j][k] == 1 && grid[k][i] == 1 ) {
								ecos.add( new Eco( new int[] { i, j, k } ) );
							}
						}
					}
				}
			}

			Collections.sort( ecos, ecoComp );
			for ( Eco eco : ecos ) {
				System.out.println( eco );
			}

			System.out.println( String.format( "total:%d", ecos.size() ) );
			System.out.println();
		}
	}

	private static class EcoComp implements Comparator<Eco> {

		@Override
		public int compare( Eco o1, Eco o2 ) {
			int d1 = o1.eco[0] - o2.eco[0];
			if ( d1 != 0 ) {
				return d1;
			}

			int d2 = o1.eco[1] - o2.eco[1];
			if ( d2 != 0 ) {
				return d2;
			}

			return o1.eco[2] - o2.eco[2];
		}

	}

	private static class Eco {
		private int[] eco;

		public Eco( int[] eco ) {
			this.eco = eco;
		}

		@Override
		public String toString() {
			StringBuilder buffer = new StringBuilder( 32 );

			for ( int i = 0; i < eco.length; ++i ) {
				buffer.append( eco[i] + 1 ).append( ' ' );
			}

			return buffer.toString().trim();
		}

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
