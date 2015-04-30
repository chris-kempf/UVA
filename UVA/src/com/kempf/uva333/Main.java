package com.kempf.uva333;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.StringTokenizer;

class Main {

	void solve() throws IOException {
		String input;

		while ( ( input = Main.readln() ) != null ) {
			input = input.trim();

			int digits = 0;
			int s1 = 0;
			int s2 = 0;
			boolean bogus = false;
			for ( char ch : input.toCharArray() ) {
				if ( ch == '-' ) {
					continue;
				}

				if ( digits == 9 && ch == 'X' ) {
					s1 += 10;
					s2 += s1;
					++digits;
				} else if ( Character.isDigit( ch ) ) {
					++digits;
					s1 += ch - '0';
					s2 += s1;
				} else {
					bogus = true;
				}
			}

			if ( bogus || digits != 10 || s2 % 11 != 0 ) {
				System.out.println( String.format( "%s is incorrect.", input ) );
			} else {
				System.out.println( String.format( "%s is correct.", input ) );
			}
		}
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
