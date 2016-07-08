package com.kempf.uva11042;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.StringTokenizer;

class Main {
	private static long[][] pascal;

	static {
		pascal = new long[ 64 ][ 65 ];

		pascal[1][0] = 1;
		pascal[2][0] = 1;
		pascal[2][1] = 2;
		pascal[2][2] = 1;

		for ( int i = 3; i < pascal.length; ++i ) {
			for ( int j = 0; j <= i; ++j ) {
				if ( j == 0 || j == i ) {
					pascal[i][j] = 1;
				} else {
					pascal[i][j] = pascal[i - 1][j] + pascal[i - 1][j - 1];
				}
			}
		}
	}

	private StringBuilder buffer = new StringBuilder( 16384 );

	void solve() throws IOException {
		InputReader reader = new InputReader( System.in );
		int cases = reader.nextInt();

		for ( int i = 0; i < cases; ++i ) {
			long a = reader.nextInt();
			long b = reader.nextInt();

			if ( b == 0 ) {
				buffer.append( "1\n" );
			} else {
				boolean found = false;

				for ( int pow = 2; pow < pascal.length; ++pow ) {
					long[] terms = new long[ pow + 1 ];

					for ( int j = 0; j <= pow; ++j ) {
						terms[j] = pascal[pow][j] * (long) Math.pow( a, pow - j ) * (long) Math.pow( b, j );
					}

					if ( valid( terms ) ) {
						buffer.append( pow ).append( '\n' );
						found = true;
						break;
					}
				}

				if ( !found ) {
					buffer.append( "TOO COMPLICATED\n" );
				}
			}
		}

		System.out.print( buffer );
	}

	private boolean valid( long[] terms ) {
		long whole = terms[0];
		long imag = 0;

		for ( int i = 1; i < terms.length; ++i ) {
			int iv = i % 4;

			if ( iv == 1 ) {
				imag += terms[i];
			} else if ( iv == 2 ) {
				whole -= terms[i];
			} else if ( iv == 3 ) {
				imag -= terms[i];
			} else {
				whole += terms[i];
			}
		}

		if ( Math.abs( whole ) > 1073741824 ) {
			return false;
		}

		return imag == 0;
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
