package com.kempf.uva538;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.HashMap;
import java.util.Map;
import java.util.StringTokenizer;

class Main {

	private static final int UNSET = -1;

	void solve() throws IOException {
		InputReader reader = new InputReader( System.in );
		int caseId = 1;

		while ( true ) {
			int travelers = reader.nextInt();
			int trans = reader.nextInt();

			if ( travelers == 0 && trans == 0 ) {
				break;
			}

			SymbolTable nameToIdx = new SymbolTable();
			int[] total = new int[ travelers ];

			for ( int i = 0; i < travelers; ++i ) {
				nameToIdx.getIdForSymbol( reader.next() );
			}

			for ( int i = 0; i < trans; ++i ) {
				String payer = reader.next();
				String payee = reader.next();
				int amount = reader.nextInt();
				total[nameToIdx.getIdForSymbol( payer )] -= amount;
				total[nameToIdx.getIdForSymbol( payee )] += amount;
			}

			payback( caseId, nameToIdx, total );
			++caseId;
		}
	}

	private void payback( int caseId, SymbolTable nameToIdx, int[] total ) {
		StringBuilder buffer = new StringBuilder( 1024 );
		buffer.append( String.format( "Case #%d", caseId ) ).append( '\n' );

		int nextNeg = UNSET;
		for ( int i = 0; i < total.length; ++i ) {
			if ( total[i] < 0 && nextNeg == UNSET ) {
				nextNeg = i;
			} else if ( total[i] > 0 ) {
				String iName = nameToIdx.getSymbolForId( i );

				while ( total[i] > 0 ) {
					if ( nextNeg == UNSET ) {
						nextNeg = 0;
					}
					while ( total[nextNeg] >= 0 ) {
						++nextNeg;
					}

					int abs = Math.abs( total[nextNeg] );
					if ( abs > total[i] ) {
						buffer.append( iName ).append( ' ' ).append( nameToIdx.getSymbolForId( nextNeg ) ).append( ' ' ).append( total[i] )
								.append( '\n' );
						total[nextNeg] += total[i];
						total[i] = 0;
					} else {
						buffer.append( iName ).append( ' ' ).append( nameToIdx.getSymbolForId( nextNeg ) ).append( ' ' ).append( abs ).append( '\n' );
						total[i] -= abs;
						total[nextNeg] = 0;
						nextNeg = UNSET;
					}
				}
			}
		}

		System.out.println( buffer );
	}

	protected static class SymbolTable {
		private Map<String, Integer> nameToId = new HashMap<String, Integer>();
		private Map<Integer, String> idToName = new HashMap<Integer, String>();
		private int nextId;

		public int getSymbolCount() {
			return nameToId.size();
		}

		public String getSymbolForId( int id ) {
			return idToName.get( id );
		}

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
