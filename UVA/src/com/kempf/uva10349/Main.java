package com.kempf.uva10349;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.StringTokenizer;

class Main {
	private StringBuilder buffer = new StringBuilder( 16384 );

	void solve() throws IOException {
		InputReader reader = new InputReader( System.in );
		int T = reader.nextInt();

		for ( int t = 0; t < T; ++t ) {
			int R = reader.nextInt();
			int C = reader.nextInt();

			boolean[][] ants = new boolean[ R ][ C ];

			for ( int r = 0; r < R; ++r ) {
				String row = reader.readln().trim();

				for ( int c = 0; c < C; ++c ) {
					if ( row.charAt( c ) == '*' ) {
						ants[r][c] = true;
					}
				}
			}

			buffer.append( Math.min( favorRows( R, C, copy( ants ) ), favorCols( R, C, copy( ants ) ) ) ).append( '\n' );
		}

		System.out.print( buffer );
	}

	private boolean[][] copy( boolean[][] ants ) {
		boolean[][] copy = new boolean[ ants.length ][ ants[0].length ];

		for ( int r = 0; r < ants.length; ++r ) {
			System.arraycopy( ants[r], 0, copy[r], 0, ants[r].length );
		}

		return copy;
	}

	private int favorRows( int R, int C, boolean[][] ants ) {
		int placed = 0;

		for ( int r = 0; r < R; ++r ) {
			for ( int c = 0; c < C; ++c ) {
				if ( ants[r][c] ) {
					ants[r][c] = false;
					++placed;

					if ( r + 1 < R && ants[r + 1][c] && c + 1 < C && ants[r][c + 1] && r + 2 < R && ants[r + 2][c] ) {
						ants[r][c + 1] = false;
					} else if ( r + 1 < R && ants[r + 1][c] ) {
						ants[r + 1][c] = false;
					} else if ( c + 1 < C && ants[r][c + 1] ) {
						ants[r][c + 1] = false;
					}
				}
			}
		}

		return placed;
	}

	private int favorCols( int R, int C, boolean[][] ants ) {
		int placed = 0;

		for ( int r = 0; r < R; ++r ) {
			for ( int c = 0; c < C; ++c ) {
				if ( ants[r][c] ) {
					ants[r][c] = false;
					++placed;

					if ( c + 1 < C && ants[r][c + 1] ) {
						ants[r][c + 1] = false;
					} else if ( r + 1 < R && ants[r + 1][c] ) {
						ants[r + 1][c] = false;
					}
				}
			}
		}

		return placed;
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
