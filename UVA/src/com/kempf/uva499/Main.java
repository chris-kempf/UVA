package com.kempf.uva499;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.StringTokenizer;

class Main {
	private static char[] ord = "ABCDEFGHIJKLMNOPQRSTUVWXYZabcdefghijklmnopqrstuvwxyz".toCharArray();

	void solve() throws IOException {
		String input;

		while ( ( input = Main.readln() ) != null ) {
			int[] upper = new int[ 26 ];
			int[] lower = new int[ 26 ];
			int max = 0;

			for ( char c : input.toCharArray() ) {
				if ( Character.isAlphabetic( c ) ) {
					if ( Character.isUpperCase( c ) ) {
						int idx = c - 'A';
						++upper[idx];

						if ( upper[idx] > max ) {
							max = upper[idx];
						}
					} else {
						int idx = c - 'a';
						++lower[idx];

						if ( lower[idx] > max ) {
							max = lower[idx];
						}
					}
				}
			}

			StringBuilder buffer = new StringBuilder( 52 );
			for ( int i = 0; i < ord.length; ++i ) {
				if ( i < 26 ) {
					if ( upper[i] == max ) {
						buffer.append( (char) ( i + 'A' ) );
					}
				} else {
					if ( lower[i - 26] == max ) {
						buffer.append( (char) ( i - 26 + 'a' ) );
					}
				}
			}
			
			buffer.append( ' ' ).append( max );
			System.out.println( buffer );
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
