package com.kempf.codejam20161B;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.StringTokenizer;

class Borig {
	private StringBuilder buffer = new StringBuilder( 16384 );

	void solve() throws IOException {
		InputReader reader = new InputReader( System.in );
		int cases = reader.nextInt();

		for ( int i = 1; i <= cases; ++i ) {
			char[] coders = reader.next().toCharArray();
			char[] jammers = reader.next().toCharArray();
            
			boolean determinedWinner = true;
			char coder = 0;
			char jammer = 0;
			boolean fillEq = false;
			for ( int j = 0, lim = coders.length; j < lim; ++j ) {
				if ( coders[j] == '?' && jammers[j] == '?' ) {
					if ( !determinedWinner ) {
						coders[j] = '0';
						jammers[j] = '0';
					}
				} else if ( coders[j] != '?' && jammers[j] == '?' ) {

				} else if ( coders[j] == '?' && jammers[j] != '?' ) {

				} else if ( coders[j] != '?' && jammers[j] != '?' ) {
					if ( !determinedWinner ) {
						int delta = coders[j] - jammers[j];
						if ( Math.abs( delta ) > 5 ) {
							if ( delta < 0 ) {
								coders[j - 1] = '1';
								coder = '0';
								jammer = '9';
							} else {
								jammers[j - 1] = '1';
								coder = '9';
								jammer = '0';
							}
						} else {
							if ( coders[j] > jammers[j] ) {
								jammer = '9';
								coder = '0';
							} else if ( coders[j] < jammers[j] ) {
								coder = '9';
								jammer = '0';
							} else {
								fillEq = true;
							}
						}
					}

					determinedWinner = false;
				}
			}
		}
		System.out.print( buffer );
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

	static class FastIntInputReader {
		private BufferedReader reader;
		private int idx;
		private String next;
		private int len;

		public FastIntInputReader( InputStream stream ) {
			reader = new BufferedReader( new InputStreamReader( stream ) );
		}

		public void next() throws IOException {
			next = reader.readLine().trim();
			idx = 0;
			len = next.length();
		}

		public int nextInt() throws IOException {
			if ( next == null || idx >= len ) {
				next();
			}

			while ( idx < len && next.charAt( idx ) == ' ' ) {
				++idx;
			}

			int num = 0;
			char ch;
			boolean neg = false;
			while ( idx < len && ( ch = next.charAt( idx ) ) != ' ' ) {
				if ( ch == '-' ) {
					neg = true;
				} else {
					num *= 10;
					num += ch - 48;
				}

				++idx;
			}

			return neg ? -num : num;
		}
	}

	public static void main( String args[] ) throws IOException {
		new Borig().solve();
	}

}
