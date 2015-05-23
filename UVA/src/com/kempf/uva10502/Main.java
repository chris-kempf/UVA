package com.kempf.uva10502;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.StringTokenizer;

class Main {

	void solve() throws IOException {
		InputReader reader = new InputReader( System.in );
		int rows;

		while ( ( rows = reader.nextInt() ) != 0 ) {
			int cols = reader.nextInt();
			char[][] grid = new char[ rows ][];

			for ( int i = 0; i < rows; ++i ) {
				grid[i] = reader.next().toCharArray();
			}

			count( grid, rows, cols );
		}
	}

	private void count( char[][] grid, int rows, int cols ) {
		int rects = 0;

		for ( int r = 0; r < rows; ++r ) {
			for ( int c = 0; c < cols; ++c ) {
				if ( grid[r][c] == '1' ) {
					int maxCol = cols;

					for ( int dr = 0; dr + r < rows && grid[r + dr][c] == '1'; ++dr ) {
						for ( int dc = 0; dc + c < maxCol; ++dc ) {
							if ( grid[r + dr][c + dc] == '1' ) {
								++rects;
							} else {
								maxCol = c + dc;
							}
						}
					}
				}
			}
		}

		System.out.println( rects );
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
