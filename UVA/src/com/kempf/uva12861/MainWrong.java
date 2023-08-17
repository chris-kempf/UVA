package com.kempf.uva12861;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.StringTokenizer;

class MainWrong {
	private StringBuilder buffer = new StringBuilder( 16384 );

	void solve() throws IOException {
		InputReader reader = new InputReader( System.in );
		int N;

		while ( ( N = reader.nextInt() ) != -1 ) {
			int[] cts = new int[ 24 ];

			for ( int n = 0; n < N; ++n ) {
				++cts[reader.nextInt() + 11];
			}

			for ( int h = 0; h < cts.length; ++h ) {
				if ( cts[h] % 2 == 0 ) {
					cts[h] = 0;
				} else {
					cts[h] = 1;
				}
			}

			int minGap = 0;

			for ( int i = 0; i < cts.length; ++i ) {
				if ( cts[i] > 0 ) {
					int best = Integer.MAX_VALUE;
					int bidx = -1;

					for ( int j = i + 1; j < i + 24; ++j ) {
						int jmod = j % 24;

						if ( cts[jmod] > 0 ) {
							int gap = Math.min( Math.abs( i - jmod ), 24 - Math.abs( i - jmod ) );
							if ( gap < best ) {
								best = gap;
								bidx = jmod;
							}
						}
					}

					cts[i] = 0;
					cts[bidx] = 0;
					minGap += best;
				}
			}

			buffer.append( minGap ).append( '\n' );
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
		new MainWrong().solve();
	}

}
