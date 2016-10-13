package com.kempf.uva412;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.StringTokenizer;

class Main {
	private StringBuilder buffer = new StringBuilder( 16384 );

	void solve() throws IOException {
		InputReader reader = new InputReader( System.in );
		int N;

		while ( ( N = reader.nextInt() ) > 0 ) {
			int[] ns = new int[ N ];

			for ( int n = 0; n < N; ++n ) {
				ns[n] = reader.nextInt();
			}

			int possiblePairs = N * ( N - 1 ) / 2;
			int noCommons = 0;
			for ( int i = 0; i < N; ++i ) {
				for ( int j = i + 1; j < N; ++j ) {
					if ( gcd( ns[i], ns[j] ) == 1 ) {
						++noCommons;
					}
				}
			}

			if ( noCommons == 0 ) {
				buffer.append( "No estimate for this data set.\n" );
			} else {
				buffer.append( String.format( "%.6f%n", Math.sqrt( possiblePairs * 6.0 / noCommons ) ) );
			}
		}

		System.out.print( buffer );
	}

	private int gcd( int a, int b ) {
		while ( b != 0 ) {
			int t = b;
			b = a % b;
			a = t;
		}

		return a;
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
