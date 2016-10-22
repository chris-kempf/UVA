package com.kempf.uva13048;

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

		for ( int i = 1; i <= cases; ++i ) {
			String road = reader.next();
			int stations = 0;

			for ( int j = 0, len = road.length(); j < len; ++j ) {
				if ( road.charAt( j ) == '-' ) {
					boolean good = true;

					for ( int k = j + 1; k < j + 3 && k < len; ++k ) {
						if ( road.charAt( k ) == 'B' ) {
							good = false;
						}
					}

					for ( int k = j - 1; k < j + 2 && k < len; ++k ) {
						if ( k >= 0 ) {
							if ( road.charAt( k ) == 'S' ) {
								good = false;
							}
						}
					}

					if ( good ) {
						++stations;
					}
				}
			}

			buffer.append( "Case " ).append( i ).append( ": " ).append( stations ).append( '\n' );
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
