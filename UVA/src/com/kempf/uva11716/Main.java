package com.kempf.uva11716;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.StringTokenizer;

class Main {

	void solve() throws IOException {
		InputReader reader = new InputReader( System.in );
		int cases = reader.nextInt();

		for ( int i = 0; i < cases; ++i ) {
			System.out.println( decode( reader.readln() ) );
		}
	}

	private String decode( String cipher ) {
		int len = cipher.length();
		int sq = (int) Math.round( Math.sqrt( len ) );

		if ( sq * sq != len ) {
			return "INVALID";
		}

		char[] mess = new char[ len ];
		char[] cs = cipher.toCharArray();
		int idx = 0;

		for ( int i = 0; i < sq; ++i ) {
			for ( int j = i; j < len; j += sq ) {
				mess[idx++] = cs[j];
			}
		}

		return new String( mess );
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

	public static void main( String args[] ) {
		Main solver = new Main();

		try {
			solver.solve();
		} catch ( Throwable t ) {
			t.printStackTrace();
		}
	}

}
