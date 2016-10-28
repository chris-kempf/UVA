package com.kempf.uva13124;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.Arrays;
import java.util.StringTokenizer;

class Main {
	private static final int[] dr = new int[] { 0, 1, 1, 1 };
	private static final int[] dc = new int[] { 1, 0, 1, -1 };

	private StringBuilder buffer = new StringBuilder( 16384 );

	void solve() throws IOException {
		InputReader reader = new InputReader( System.in );

		while ( true ) {
			int R = reader.nextInt();

			if ( R == -1 ) {
				break;
			}

			int C = reader.nextInt();
			int W = reader.nextInt();
			char[][] grid = new char[ R ][];
			for ( int r = 0; r < R; ++r ) {
				grid[r] = reader.readln().trim().toCharArray();
			}

			int found = 0;
			for ( int w = 0; w < W; ++w ) {
				String target = reader.readln().trim();

				if ( found( grid, R, C, target ) ) {
					++found;
				}
			}

			buffer.append( found ).append( '\n' );
		}

		System.out.print( buffer );
	}

	private boolean found( char[][] grid, int R, int C, String word ) {
		int[] targCts = ct( word );
		int[] cts = new int[ 26 ];
		int lettersNeeded = word.length();

		for ( int sr = 0; sr < R; ++sr ) {
			for ( int sc = 0; sc < C; ++sc ) {
				for ( int del = 0; del < dr.length; ++del ) {
					Arrays.fill( cts, 0 );
					int matched = 0;
					int wr = sr;
					int wc = sc;

					while ( wr < R && wc < C && wc >= 0 && matched < lettersNeeded ) {
						int letter = grid[wr][wc] - 'a';
						++cts[letter];

						if ( cts[letter] > targCts[letter] ) {
							break;
						}

						++matched;
						wr += dr[del];
						wc += dc[del];
					}

					if ( matched == lettersNeeded ) {
						return true;
					}
				}
			}
		}

		return false;
	}

	private int[] ct( String word ) {
		int[] cts = new int[ 26 ];

		for ( char c : word.toCharArray() ) {
			++cts[c - 'a'];
		}

		return cts;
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
