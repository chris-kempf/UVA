package com.kempf.uva641;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.Arrays;
import java.util.StringTokenizer;

class Main {

	void solve() throws IOException {
		InputReader reader = new InputReader( System.in );
		int k;
		Untwister cipher = new Untwister();

		while ( ( k = reader.nextInt() ) != 0 ) {
			System.out.println( cipher.untwist( reader.next(), k ) );
		}
	}

	private static class Untwister {
		private static final char[] plain = "_abcdefghijklmnopqrstuvwxyz.".toCharArray();

		public String untwist( String cipherText, int k ) {
			int n = cipherText.length();
			char[] clear = new char[ n ];
			int[] plaincode = new int[ n ];
			char[] cs = cipherText.toCharArray();

			for ( int i = 0; i < n; ++i ) {
				int ciphercode = 0;

				if ( cs[i] == '.' ) {
					ciphercode = 27;
				} else if ( cs[i] == '_' ) {
					ciphercode = 0;
				} else {
					ciphercode = Arrays.binarySearch( plain, cs[i] );
				}

				plaincode[k * i % n] = Math.abs( ( ciphercode + i ) % 28 );
			}

			for ( int i = 0; i < n; ++i ) {
				clear[i] = plain[plaincode[i]];
			}

			return new String( clear );
		}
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
