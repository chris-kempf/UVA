package com.kempf.uva311;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.StringTokenizer;

class Main {

	private static final int SIX_IDX = 5;
	private static final int FIVE_IDX = 4;
	private static final int FOUR_IDX = 3;
	private static final int THREE_IDX = 2;
	private static final int TWO_IDX = 1;
	private static final int ONE_IDX = 0;

	void solve() throws IOException {
		int[] packets = new int[ 6 ];
		InputReader reader = new InputReader( System.in );
		boolean done = false;

		while ( !done ) {
			done = true;

			for ( int i = 0; i < packets.length; ++i ) {
				packets[i] = reader.nextInt();

				if ( packets[i] > 0 ) {
					done = false;
				}
			}

			if ( !done ) {
				pack( packets );
			}
		}
	}

	private void pack( int[] packets ) {
		int boxes = packets[SIX_IDX];
		packets[SIX_IDX] = 0;

		for ( int i = packets.length - 2; i >= 0; --i ) {
			if ( i == FIVE_IDX ) {
				while ( packets[FIVE_IDX] > 0 ) {
					++boxes;
					--packets[FIVE_IDX];
					packets[ONE_IDX] -= 11;
				}
			} else if ( i == FOUR_IDX ) {
				while ( packets[FOUR_IDX] > 0 ) {
					++boxes;
					--packets[FOUR_IDX];

					if ( packets[TWO_IDX] >= 5 ) {
						packets[TWO_IDX] -= 5;
					} else {
						int rem = 20 - packets[TWO_IDX] * 4;
						packets[TWO_IDX] = 0;
						packets[ONE_IDX] -= rem;
					}
				}
			} else if ( i == THREE_IDX ) {
				while ( packets[THREE_IDX] > 0 ) {
					++boxes;

					if ( packets[THREE_IDX] >= 4 ) {
						packets[THREE_IDX] -= 4;
					} else {
						if ( packets[THREE_IDX] == 3 ) {
							if ( packets[TWO_IDX] >= 1 ) {
								--packets[TWO_IDX];
								packets[ONE_IDX] -= 5;
							} else {
								packets[ONE_IDX] -= 9;
							}
						} else if ( packets[THREE_IDX] == 2 ) {
							if ( packets[TWO_IDX] >= 3 ) {
								packets[TWO_IDX] -= 3;
								packets[ONE_IDX] -= 6;
							} else {
								int rem = 18 - packets[TWO_IDX] * 4;
								packets[TWO_IDX] = 0;
								packets[ONE_IDX] -= rem;
							}
						} else if ( packets[THREE_IDX] == 1 ) {
							if ( packets[TWO_IDX] >= 5 ) {
								packets[TWO_IDX] -= 5;
								packets[ONE_IDX] -= 7;
							} else {
								int rem = 27 - packets[TWO_IDX] * 4;
								packets[TWO_IDX] = 0;
								packets[ONE_IDX] -= rem;
							}
						}

						packets[THREE_IDX] = 0;
					}
				}
			} else if ( i == TWO_IDX ) {
				while ( packets[TWO_IDX] > 0 ) {
					++boxes;

					if ( packets[i] >= 9 ) {
						packets[i] -= 9;
					} else {
						int rem = 36 - packets[i] * 4;
						packets[ONE_IDX] -= rem;
						packets[TWO_IDX] = 0;
					}
				}
			} else if ( i == ONE_IDX ) {
				while ( packets[ONE_IDX] > 0 ) {
					++boxes;
					packets[i] -= 36;
				}
			}
		}

		System.out.println( boxes );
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
