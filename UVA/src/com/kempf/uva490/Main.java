package com.kempf.uva490;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.StringTokenizer;

class Main {

	void solve() throws IOException {
		String input;
		char[][] grid = new char[ 100 ][ 100 ];
		int max = 0;
		int col = 0;

		while ( ( input = Main.readln() ) != null ) {
			if ( "fgh".equals( input ) ) {
				break;
			}

			int len = input.length();
			if ( len > max ) {
				max = len;
			}

			for ( int i = 0; i < len; ++i ) {
				grid[i][col] = input.charAt( i );
			}

			++col;
		}

		StringBuilder buffer = new StringBuilder( col * 100 );
		for ( int i = 0; i < max; ++i ) {
			for ( int j = col - 1; j >= 0; --j ) {
				if ( grid[i][j] != 0 ) {
					buffer.append( grid[i][j] );
				} else {
					buffer.append( ' ' );
				}
			}

			buffer.append( '\n' );
		}

		System.out.print( buffer );
	}

	private String readNextNonEmptyLine() throws IOException {
		String input = Main.readln();

		while ( input.trim().isEmpty() ) {
			input = Main.readln();
		}

		return input;
	}

	private static BufferedReader br = new BufferedReader( new InputStreamReader( System.in ), 65536 );

	static String readln() throws IOException {
		return br.readLine();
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
