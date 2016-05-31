package com.kempf.uva12708;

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
			long num = reader.nextLong();
			if ( num % 2 == 0 ) {
				buffer.append( num / 2 ).append( '\n' );
			} else {
				long greatestDiv = num / 2;

				for ( long p = greatestDiv; p >= 1; --p ) {
					if ( prime( p ) ) {
						buffer.append( p ).append( '\n' );
						break;
					}
				}
			}
		}

		System.out.print( buffer );
	}

	private boolean prime( long n ) {
		if ( n == 2 || n == 1 ) {
			return true;
		}

		if ( n % 2 == 0 ) {
			return false;
		}

		int lim = (int) Math.ceil( Math.sqrt( n ) );
		for ( int i = 3; i < lim; i += 2 ) {
			if ( n % i == 0 ) {
				return false;
			}
		}

		return true;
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
