package com.kempf.uva868;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.StringTokenizer;

class Main {
	private static final int[] dr = new int[] { -1, 0, 1, 0 };
	private static final int[] dc = new int[] { 0, -1, 0, 1 };
	private StringBuilder buffer = new StringBuilder( 16384 );
	private boolean[][] seen;
	private int[][] grid;
	private int R;
	private int C;
	private int endCol;

	void solve() throws IOException {
		InputReader reader = new InputReader( System.in );
		int cases = reader.nextInt();

		for ( int i = 0; i < cases; ++i ) {
			if ( i > 0 ) {
				buffer.append( '\n' );
			}

			R = reader.nextInt();
			C = reader.nextInt();

			grid = new int[ R ][ C ];
			for ( int r = 0; r < R; ++r ) {
				for ( int c = 0; c < C; ++c ) {
					grid[r][c] = reader.nextInt();
				}
			}

			seen = new boolean[ R ][ C ];
			boolean done = false;
			for ( int c = 0; c < C && !done; ++c ) {
				if ( grid[0][c] == 1 ) {
					endCol = Integer.MAX_VALUE;
					seen[0][c] = true;
					backtrack( 0, c, 1, 2 );
					seen[0][c] = false;

					if ( endCol != Integer.MAX_VALUE ) {
						buffer.append( 1 ).append( ' ' ).append( c + 1 ).append( '\n' );
						buffer.append( R ).append( ' ' ).append( endCol + 1 ).append( '\n' );
						done = true;
						break;
					}
				}
			}
		}

		System.out.print( buffer );
	}

	private void backtrack( int r, int c, int digit, int len ) {
		if ( r == R - 1 ) {
			if ( c < endCol ) {
				endCol = c;
			}
		} else {
			int nextDigit = digit + 1;
			if ( nextDigit > len ) {
				nextDigit = 1;
				++len;
			}

			for ( int del = 0; del < dr.length; ++del ) {
				int nr = r + dr[del];
				int nc = c + dc[del];

				if ( onBoard( nr, nc ) && grid[nr][nc] == digit && !seen[nr][nc] ) {
					seen[nr][nc] = true;
					backtrack( nr, nc, nextDigit, len );
					seen[nr][nc] = false;
				}
			}
		}
	}

	private boolean onBoard( int r, int c ) {
		return r >= 0 && r < R && c >= 0 && c < C;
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

	public static void main( String args[] ) throws IOException {
		new Main().solve();
	}

}
