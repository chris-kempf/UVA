package com.kempf.uva572;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.StringTokenizer;

class Main {

	void solve() throws IOException {
		InputReader reader = new InputReader( System.in );

		while ( true ) {
			int m = reader.nextInt();
			int n = reader.nextInt();

			if ( m == 0 ) {
				break;
			}

			char[][] grid = new char[ m ][];
			for ( int i = 0; i < m; ++i ) {
				grid[i] = reader.next().toCharArray();
			}

			findOil( grid, m, n );
		}
	}

	private void findOil( char[][] grid, int m, int n ) {
		int fieldNum = 1;
		int[][] fields = new int[ m ][ n ];

		for ( int i = 0; i < m; ++i ) {
			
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
