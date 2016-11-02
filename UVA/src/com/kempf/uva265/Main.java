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

class Main {
	private static int[] masks;

	static {
		masks = new int[ 10 ];
		masks[1] = 2;

		for ( int i = 2; i < masks.length; ++i ) {
			masks[i] = masks[i - 1] << 1;
		}
	}

	private StringBuilder buffer = new StringBuilder( 16384 );
	private boolean found;
	private Diplomat[] ans = new Diplomat[ 10 ];
	private Diplomat[] all;

	void solve() throws IOException {
		InputReader reader = new InputReader( System.in );

		while ( true ) {
			String employer = reader.readln();

			if ( employer == null || "-1".equals( employer ) ) {
				break;
			}

			ISymbolTable symbols = new SymbolTable();
			all = new Diplomat[ 10 ];
			all[0] = new Diplomat( employer, symbols );

			for ( int i = 1; i < 10; ++i ) {
				all[i] = new Diplomat( reader.readln().trim(), symbols );
			}

			for ( int i = 1; i < 10; ++i ) {
				all[0].relations.add( all[i].country );
			}

			Diplomat[] seating = new Diplomat[ 10 ];
			seating[0] = all[0];
			found = false;
			backtrack( 1, 0, seating );

			if ( found ) {
				char language = ans[0].commonLanguage( seating[9] );
				for ( int i = 0; i < 10; ++i ) {
					buffer.append( i + 1 ).append( ' ' ).append( language ).append( ' ' ).append( symbols.getSymbolForId( ans[i].country ) )
							.append( ' ' ).append( language = ans[( i + 1 ) % 10].commonLanguage( ans[i] ) ).append( '\n' );
				}
			} else {
				buffer.append( "NO SOLUTION EXISTS\n" );
			}

			buffer.append( '\n' );
			reader.readln();
		}

		System.out.print( buffer );
	}

	private void backtrack( int sidx, int used, Diplomat[] seating ) {
		if ( !found ) {
			if ( sidx == 10 ) {
				if ( seating[9].canSitNextTo( seating[0] ) ) {
					found = true;
					System.arraycopy( seating, 0, ans, 0, 10 );
				}
			} else {
				for ( int did = 1; did < 10; ++did ) {
					if ( ( masks[did] & used ) == 0 ) {
						Diplomat next = all[did];

						if ( seating[sidx - 1].canSitNextTo( next ) ) {
							seating[sidx] = next;
							backtrack( sidx + 1, used + masks[did], seating );
						}
					}
				}
			}
		}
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
		new Main().solve();
	}

}
