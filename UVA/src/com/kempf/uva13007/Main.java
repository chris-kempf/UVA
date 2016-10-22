package com.kempf.uva13007;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.StringTokenizer;

class Main {
	private static final int[] cards = new int[] { 1, 10, 100, 1000, 10000 };
	private StringBuilder buffer = new StringBuilder( 16384 );

	void solve() throws IOException {
		InputReader reader = new InputReader( System.in );

		while ( true ) {
			int ps = reader.nextInt();

			if ( ps == -1 ) {
				break;
			}

			int rounds = reader.nextInt();
			int ta = 0;
			int tp = 0;

			for ( int r = 0; r < rounds; ++r ) {
				int budget = reader.nextInt();

				int total = 0;
				int me = reader.nextInt();
				for ( int m = 1; m < ps; ++m ) {
					total += reader.nextInt();
				}

				if ( total + me <= budget ) {
					ta += me;
				}

				int possible = 0;
				for ( int c : cards ) {
					if ( c + total <= budget ) {
						possible = c;
					}
				}

				tp += possible;
			}

			buffer.append( tp - ta ).append( '\n' );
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
