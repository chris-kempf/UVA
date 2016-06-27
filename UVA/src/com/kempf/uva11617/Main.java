package com.kempf.uva11617;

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
			int C = reader.nextInt();
			int R = reader.nextInt();

			int steps = 0;
			int c = 0;
			int extraRowSteps = 0;

			for ( int r = 0; r < R; ++r ) {
				char[] row = reader.next().toCharArray();

				int left = -1;
				int right = -1;
				for ( int col = 0; col < row.length; ++col ) {
					if ( ( row[col] - '0' ) % 2 == 0 ) {
						if ( left == -1 ) {
							left = col;
						}

						right = col;
					}
				}

				if ( left == -1 ) {
					++extraRowSteps;
				} else if ( r == 0 ) {
					c = right;
					steps += right;
				} else {
					steps += extraRowSteps + 1;
					extraRowSteps = 0;

					if ( Math.abs( c - left ) < Math.abs( c - right ) ) {
						steps += 2 * Math.abs( c - left ) + Math.abs( c - right );
						c = right;
					} else {
						steps += 2 * Math.abs( c - right ) + Math.abs( c - left );
						c = left;
					}
				}
			}

			buffer.append( steps ).append( '\n' );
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
