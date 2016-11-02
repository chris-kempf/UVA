package com.kempf.uva265;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;
import java.util.StringTokenizer;

class Main2 {
	private StringBuilder buffer = new StringBuilder( 16384 );

	void solve() throws IOException {
		InputReader reader = new InputReader( System.in );
		boolean first = true;

		while ( true ) {
			String employer = reader.readln();

			if ( employer == null || "-1".equals( employer ) ) {
				break;
			}

			if ( !first ) {
				buffer.append( '\n' );
			}

			ISymbolTable symbols = new SymbolTable();
			Diplomat[] all = new Diplomat[ 10 ];
			all[0] = new Diplomat( employer, symbols );

			for ( int i = 1; i < 10; ++i ) {
				all[i] = new Diplomat( reader.readln().trim(), symbols );
			}

			int[] idx = new int[] { 1, 2, 3, 4, 5, 6, 7, 8, 9 };
			Diplomat[] seating = new Diplomat[ 10 ];
			seating[0] = all[0];

			PermutationGenerator gen = new LexicographicPermutationGenerator( idx );

			boolean found = valid( seating, idx, all );
			while ( !found && gen.hasNext() ) {
				gen.next();
				found = valid( seating, idx, all );
			}

			if ( found ) {
				char language = seating[0].commonLanguage( seating[9] );
				for ( int i = 0; i < 10; ++i ) {
					buffer.append( i + 1 ).append( ' ' ).append( language ).append( ' ' ).append( symbols.getSymbolForId( seating[i].country ) )
							.append( ' ' ).append( language = seating[i].commonLanguage( seating[( i + 1 ) % 10] ) ).append( '\n' );
				}
			} else {
				buffer.append( "NO SOLUTION EXISTS\n" );
			}
			reader.readln();
			first = false;
		}

		System.out.print( buffer );
	}

	private boolean valid( Diplomat[] seating, int[] idx, Diplomat[] all ) {
		for ( int i = 0; i < idx.length; ++i ) {
			seating[i + 1] = all[idx[i]];
		}

		for ( int i = 0; i < 10; ++i ) {
			Diplomat a = seating[i];
			Diplomat b = seating[( i + 1 ) % 10];

			if ( !a.canSitNextTo( b ) ) {
				return false;
			}
		}

		return true;
	}

	private static class Diplomat {
		private int country;
		private String languages;
		private Set<Integer> relations = new HashSet<Integer>();

		public Diplomat( String dip, ISymbolTable symbols ) {
			String[] els = dip.split( "\\s+" );
			country = symbols.getIdForSymbol( els[0] );
			languages = els[1];

			relations.add( country );
			for ( int i = 2; i < els.length; ++i ) {
				relations.add( symbols.getIdForSymbol( els[i] ) );
			}
		}

		public boolean canSitNextTo( Diplomat other ) {
			return other.relations.contains( country ) && relations.contains( other.country ) && commonLanguage( other ) != 0;
		}

		private char commonLanguage( Diplomat other ) {
			for ( int i = 0, lim = languages.length(); i < lim; ++i ) {
				if ( other.languages.indexOf( languages.charAt( i ) ) >= 0 ) {
					return languages.charAt( i );
				}
			}

			return 0;
		}
	}

	protected static interface ISymbolTable {

		public int getSymbolCount();

		public String getSymbolForId( int id );

		public int getIdForSymbol( String symbol );

	}

	protected static class SymbolTable implements ISymbolTable {
		private Map<String, Integer> nameToId = new HashMap<String, Integer>();
		private Map<Integer, String> idToName = new HashMap<Integer, String>();
		private int nextId;

		@Override
		public int getSymbolCount() {
			return nameToId.size();
		}

		@Override
		public String getSymbolForId( int id ) {
			return idToName.get( id );
		}

		@Override
		public int getIdForSymbol( String symbol ) {
			Integer id = nameToId.get( symbol );

			if ( id == null ) {
				id = nextId;
				nameToId.put( symbol, id );
				idToName.put( id, symbol );
				++nextId;
			}

			return id;
		}
	}

	public class LexicographicPermutationGenerator implements PermutationGenerator {
		private int[] indices;
		private int i;
		private int j;
		private int inspected;

		public LexicographicPermutationGenerator( int[] indices ) {
			this.indices = indices;
		}

		@Override
		public boolean hasPrevious() {
			// TODO Auto-generated method stub
			return false;
		}

		@Override
		public void previous() {
			// TODO Auto-generated method stub

		}

		@Override
		public boolean hasNext() {
			int N = indices.length;
			i = N - 1;
			while ( i > 0 && indices[i - 1] >= indices[i] ) {
				--i;
			}

			j = N;

			while ( i > 0 && j > 0 && indices[j - 1] <= indices[i - 1] ) {
				--j;
			}

			return i > 0 && j > 0;
		}

		@Override
		public void next() {
			swap( i - 1, j - 1 );

			i++;
			j = indices.length;
			while ( i < j ) {
				swap( i - 1, j - 1 );
				i++;
				j--;
			}
		}

		@Override
		public int getInspectedCount() {
			return inspected;
		}

		private void swap( int i, int j ) {
			int temp = indices[i];
			indices[i] = indices[j];
			indices[j] = temp;
		}

	}

	private static interface PermutationGenerator {

		public boolean hasPrevious();

		public void previous();

		public boolean hasNext();

		public void next();

		public int getInspectedCount();

	}

	static class InputReader {
		private BufferedReader reader;
		private StringTokenizer tokenizer;

		public InputReader( InputStream stream ) {
			reader = new BufferedReader( new InputStreamReader( stream ) );
			tokenizer = null;
		}

		public String readln() throws IOException {
			return reader.readLine();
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

		public double nextDouble() {
			String next = next();

			if ( next == null ) {
				return -1;
			}

			return Double.parseDouble( next );
		}

		public long nextLong() {
			String next = next();

			if ( next == null ) {
				return -1;
			}

			return Long.parseLong( next );
		}

		public int nextInt() {
			String next = next();

			if ( next == null ) {
				return -1;
			}

			return Integer.parseInt( next );
		}
	}

	public static void main( String args[] ) throws IOException {
		new Main2().solve();
	}

}
