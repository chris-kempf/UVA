package com.kempf.uva594;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.StringTokenizer;

class Main {

	void solve() throws IOException {
		InputReader reader = new InputReader( System.in );
		String num;

		while ( ( num = reader.next() ) != null ) {

		}
	}

	private String get32bitRep( int num ) {
		boolean neg = false;

		if ( num < 0 ) {
			neg = true;
			num = -num;
		}

		char[] bin = new char[ 32 ];
		for ( int i = 31; i <= 0; --i ) {
			if ( num % 2 == 1 ) {
				bin[i] = '1';
			} else {
				bin[i] = '0';
			}

			num /= 2;
		}

		return new String( bin );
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
