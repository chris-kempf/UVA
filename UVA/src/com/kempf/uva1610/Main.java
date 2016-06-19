package com.kempf.uva1610;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.StringTokenizer;

class Main {
	private StringBuilder buffer = new StringBuilder( 16384 );

	void solve() throws IOException {
		InputReader reader = new InputReader( System.in );
		int N;
		List<String> names = new ArrayList<String>();

		while ( ( N = reader.nextInt() ) != 0 ) {
			names.clear();

			for ( int n = 0; n < N; ++n ) {
				names.add( reader.next() );
			}

			Collections.sort( names );
			String a = names.get( N / 2 - 1 );
			String b = names.get( N / 2 );

			int A = a.length();
			int B = b.length();
			int len = Math.min( A, B );
			for ( int i = 0; i < len; ++i ) {
				if ( a.charAt( i ) == b.charAt( i ) ) {
					buffer.append( a.charAt( i ) );
				} else {
					if ( i == A - 1 ) {
						buffer.append( a.charAt( i ) );
					} else {
						char pos = (char) ( a.charAt( i ) + 1 );

						if ( i == B - 1 && pos == b.charAt( i ) ) {
							//							buffer.append( a.substring( i ) );
							if ( A - B == 1 ) {
								buffer.append( a.charAt( i ) ).append( a.charAt( i + 1 ) );
							} else {
								buffer.append( a.charAt( i ) );

								int idx = i + 1;
								while ( idx < A && a.charAt( idx ) == 'Z' ) {
									buffer.append( a.charAt( idx++ ) );
								}

								if ( idx < A - 1 ) {
									buffer.append( (char) ( a.charAt( idx ) + 1 ) );
								} else if ( idx == A - 1 ) {
									buffer.append( a.charAt( idx ) );
								}
							}
						} else if ( pos >= 'Z' || pos == b.charAt( i ) ) {
							buffer.append( b.charAt( i ) );
						} else {
							buffer.append( pos );
						}
					}
					break;
				}
			}

			buffer.append( '\n' );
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
