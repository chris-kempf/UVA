package com.kempf.uva13081;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.StringTokenizer;

class Main {
	private StringBuilder buffer = new StringBuilder( 16384 );

	void solve() throws IOException {
		InputReader reader = new InputReader( System.in );
		int cases = reader.nextInt();

		for ( int i = 0; i < cases; ++i ) {
			long L = reader.nextLong();
			long R = reader.nextLong();

			if ( L == 0 && R == 0 ) {
				buffer.append( 1 ).append( '\n' );
			} else if ( R % 4 == 1 ) {
				buffer.append( 0 ).append( '\n' );
			} else {
				long Rcopy = R;

				while ( Rcopy % 4 != 1 ) {
					--Rcopy;
				}

				if ( Rcopy >= L ) {
					buffer.append( 0 ).append( '\n' );
				} else {
					++Rcopy;
					long andy = -1;
					long xory = Rcopy;
					while ( Rcopy <= R ) {
						if ( Rcopy >= L ) {
							if ( andy == -1 ) {
								andy = xory;
							} else {
								andy &= xory;
							}
						}

						++Rcopy;
						xory ^= Rcopy;
					}

					buffer.append( andy ).append( '\n' );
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

	public static void main( String args[] ) throws IOException {
		new Main().solve();
	}

}
