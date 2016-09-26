package com.kempf.algo.worldcode.sprint7.B;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.StringTokenizer;

public class Solution {
	private StringBuilder buffer = new StringBuilder( 16384 );

	void solve() throws IOException {
		InputReader reader = new InputReader( System.in );
		int N = reader.nextInt();
		char[] s = reader.readln().trim().toCharArray();
		int len = 0;

		for ( int i = 0; i < 26; ++i ) {
			for ( int j = 0; j < 26; ++j ) {
				if ( i != j ) {
					char a = (char) ( i + 'a' );
					char b = (char) ( j + 'a' );

					buffer.setLength( 0 );

					boolean valid = true;
					char next = 0;
					for ( int n = 0; n < N && valid; ++n ) {
						if ( s[n] == a || s[n] == b ) {
							if ( next == 0 ) {
								next = s[n];
							}

							if ( s[n] == next ) {
								buffer.append( s[n] );
							} else {
								valid = false;
							}

							if ( next == a ) {
								next = b;
							} else {
								next = a;
							}
						}
					}

					if ( valid ) {
						if ( buffer.length() > len ) {
							len = buffer.length();
						}
					}
				}
			}
		}

		if ( len == 1 ) {
			len = 0;
		}
		System.out.println( len );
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

		public double nextDouble() {
			String next = next();

			if ( next == null ) {
				return -1;
			}

			return Double.parseDouble( next );
		}

		public long nextLong() {
			String next = next();

			if ( next == null ) {
				return -1;
			}

			return Long.parseLong( next );
		}

		public int nextInt() {
			String next = next();

			if ( next == null ) {
				return -1;
			}

			return Integer.parseInt( next );
		}
	}

	public static void main( String args[] ) throws IOException {
		new Solution().solve();
	}

}
