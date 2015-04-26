package com.kempf.uva12503;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.StringTokenizer;

class Main {

	void solve() throws IOException {
		int cases = Integer.parseInt( Main.readln().trim() );
		int[] moves = new int[ 100 ];

		for ( int i = 0; i < cases; ++i ) {
			int loc = 0;
			int n = Integer.parseInt( Main.readln().trim() );

			for ( int j = 0; j < n; ++j ) {
				String ins = Main.readln().toUpperCase();

				if ( "RIGHT".equals( ins ) ) {
					++loc;
					moves[j] = 1;
				} else if ( "LEFT".equals( ins ) ) {
					--loc;
					moves[j] = -1;
				} else {
					int idx = Integer.parseInt( ins.replaceAll( "SAME AS", "" ).trim() ) - 1;
					loc += moves[idx];
					moves[j] = moves[idx];
				}
			}

			System.out.println( loc );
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
