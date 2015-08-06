package com.kempf.uva12187;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.StringTokenizer;

class Main {
	private static int[] dr = new int[] { -1, 0, 1, 0 };
	private static int[] dc = new int[] { 0, -1, 0, 1 };
	private int[][] copy = new int[ 101 ][ 101 ];

	void solve() throws IOException {
		InputReader reader = new InputReader( System.in );
		StringBuilder buffer = new StringBuilder( 8096 );
		int[][] grid = new int[ 101 ][ 101 ];

		while ( true ) {
			int N = reader.nextInt();
			int R = reader.nextInt();
			int C = reader.nextInt();
			int K = reader.nextInt();

			if ( allZero( N, R, C, K ) ) {
				break;
			}

			for ( int r = 0; r < R; ++r ) {
				for ( int c = 0; c < C; ++c ) {
					grid[r][c] = reader.nextInt();
				}
			}

			fight( R, C, N, K, grid );

			for ( int r = 0; r < R; ++r ) {
				for ( int c = 0; c < C; ++c ) {
					if ( c > 0 ) {
						buffer.append( ' ' );
					}

					buffer.append( grid[r][c] );
				}

				buffer.append( '\n' );
			}
		}

		System.out.print( buffer );
	}

	private void fight( int R, int C, int N, int K, int[][] grid ) {
		for ( int k = 0; k < K; ++k ) {
			copy( R, C, grid );

			for ( int r = 0; r < R; ++r ) {
				for ( int c = 0; c < C; ++c ) {
					int curKingdom = copy[r][c];
					int canBeat = curKingdom + 1;
					if ( canBeat == N ) {
						canBeat = 0;
					}

					for ( int del = 0; del < dr.length; ++del ) {
						int nr = r + dr[del];
						int nc = c + dc[del];

						if ( nr >= 0 && nr < R && nc >= 0 && nc < C ) {
							if ( copy[nr][nc] == canBeat ) {
								grid[nr][nc] = curKingdom;
							}
						}
					}
				}
			}
		}
	}

	private void copy( int R, int C, int[][] grid ) {
		for ( int r = 0; r < R; ++r ) {
			System.arraycopy( grid[r], 0, copy[r], 0, C );
		}
	}

	private boolean allZero( int... a ) {
		for ( int i = 0; i < a.length; ++i ) {
			if ( a[i] != 0 ) {
				return false;
			}
		}

		return true;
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

		public int nextInt() {
			String next = next();

			if ( next == null ) {
				return -1;
			}

			return Integer.parseInt( next );
		}
	}

	static class FastIntInputReader {
		private BufferedReader reader;
		private int idx;
		private String next;
		private int len;

		public FastIntInputReader( InputStream stream ) {
			reader = new BufferedReader( new InputStreamReader( stream ) );
		}

		public void next() throws IOException {
			next = reader.readLine().trim();
			idx = 0;
			len = next.length();
		}

		public int nextInt() throws IOException {
			if ( next == null || idx >= len ) {
				next();
			}

			while ( idx < len && next.charAt( idx ) == ' ' ) {
				++idx;
			}

			int num = 0;
			char ch;
			boolean neg = false;
			while ( idx < len && ( ch = next.charAt( idx ) ) != ' ' ) {
				if ( ch == '-' ) {
					neg = true;
				} else {
					num *= 10;
					num += ch - 48;
				}

				++idx;
			}

			return neg ? -num : num;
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
