package com.kempf.uva10963;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.StringTokenizer;

class Main {

	void solve() throws IOException {
		StringTokenizer data;
		int cases = Integer.parseInt( Main.readln().trim() );

		for ( int i = 0; i < cases; ++i ) {
			if ( i > 0 ) {
				System.out.println();
			}
			
			Main.readln();
			int cols = Integer.parseInt( Main.readln().trim() );
			int dif = -1;
			boolean canFill = true;

			for ( int c = 0; c < cols; ++c ) {
				data = new StringTokenizer( Main.readln() );
				int north = Integer.parseInt( data.nextToken() );
				int south = Integer.parseInt( data.nextToken() );

				int curDif = south - north;
				if ( dif == -1 ) {
					dif = curDif;
				} else if ( dif != curDif ) {
					canFill = false;
				}
			}

			if ( canFill ) {
				System.out.println( "yes" );
			} else {
				System.out.println( "no" );
			}
		}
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
