package com.kempf.uva13047;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.StringTokenizer;

class Main {
	private StringBuilder buffer = new StringBuilder( 16384 );

	void solve() throws IOException {
		InputReader reader = new InputReader( System.in );
		int T = reader.nextInt();

		for ( int t = 1; t <= T; ++t ) {
			String a = reader.readln().trim();
			int max = 0;

			for ( int i = 0, len = a.length(); i < len; ++i ) {
				if ( a.charAt( i ) == '>' ) {
					int cur = 1;

					if ( i - 1 >= 0 ) {
						char ac = 0;
						if ( a.charAt( i - 1 ) == '-' ) {
							ac = '-';
						} else if ( a.charAt( i - 1 ) == '=' ) {
							ac = '=';
						}

						if ( ac != 0 ) {
							++cur;

							int idx = i - 2;
							while ( idx >= 0 && a.charAt( idx ) == ac ) {
								--idx;
								++cur;
							}
						}
					}
					max = Math.max( cur, max );
				} else if ( a.charAt( i ) == '<' ) {
					int cur = 1;
					if ( i + 1 < len ) {
						char ac = 0;
						if ( a.charAt( i + 1 ) == '-' ) {
							ac = '-';
						} else if ( a.charAt( i + 1 ) == '=' ) {
							ac = '=';
						}

						if ( ac != 0 ) {
							++cur;

							int idx = i + 2;
							while ( idx < len && a.charAt( idx ) == ac ) {
								++idx;
								++cur;
							}
						}
					}
					max = Math.max( cur, max );
				}
			}

			buffer.append( "Case " ).append( t ).append( ": " ).append( max == 0 ? -1 : max ).append( '\n' );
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

	public static void main( String args[] ) throws IOException {
		new Main().solve();
	}

}
