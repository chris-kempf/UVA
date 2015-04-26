package com.kempf.uva12554;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.StringTokenizer;

class Main {

	void solve() throws IOException {
		String[] bday = "Happy birthday to you Happy birthday to you Happy birthday to Rujia Happy birthday to you".split( " " );
		int lenBday = bday.length;
		int n = Integer.parseInt( Main.readln().trim() );
		String[] singers = new String[ n ];

		for ( int i = 0; i < singers.length; ++i ) {
			singers[i] = Main.readln();
		}

		int idx = 0;
		while ( true ) {
			System.out.println( String.format( "%s: %s", singers[idx % n], bday[idx % lenBday] ) );

			++idx;
			if ( idx >= n && idx % lenBday == 0 ) {
				break;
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
