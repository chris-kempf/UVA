package com.kempf.uva541;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.StringTokenizer;

class Main {

	void solve() throws IOException {
		InputReader reader = new InputReader( System.in );
		int N;

		while ( ( N = reader.nextInt() ) != 0 ) {
			int[][] grid = new int[ N ][ N ];

			for ( int i = 0; i < N; ++i ) {
				for ( int j = 0; j < N; ++j ) {
					grid[i][j] = reader.nextInt();
				}
			}

			checkParity( grid );
		}
	}

	private void checkParity( int[][] grid ) {
		if ( parity( grid ) ) {
			System.out.println( "OK" );
			return;
		}

		for ( int i = 0; i < grid.length; ++i ) {
			for ( int j = 0; j < grid.length; ++j ) {
				int orig = grid[i][j];

				if ( orig == 1 ) {
					grid[i][j] = 0;
				} else {
					grid[i][j] = 1;
				}

				if ( parity( grid ) ) {
					System.out.println( String.format( "Change bit (%d,%d)", i + 1, j + 1 ) );
					return;
				}

				grid[i][j] = orig;
			}
		}

		System.out.println( "Corrupt" );
	}

	private boolean parity( int[][] grid ) {
		return horizP( grid ) && vertP( grid );
	}

	private boolean vertP( int[][] grid ) {
		for ( int col = 0; col < grid.length; ++col ) {
			int parity = 0;

			for ( int r = 0; r < grid.length; ++r ) {
				if ( grid[r][col] == 1 ) {
					++parity;
				}
			}

			if ( parity % 2 != 0 ) {
				return false;
			}
		}

		return true;
	}

	private boolean horizP( int[][] grid ) {
		for ( int i = 0; i < grid.length; ++i ) {
			int parity = 0;

			for ( int j = 0; j < grid.length; ++j ) {
				if ( grid[i][j] == 1 ) {
					++parity;
				}
			}

			if ( parity % 2 != 0 ) {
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
