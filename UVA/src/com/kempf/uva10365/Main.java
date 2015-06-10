package com.kempf.uva10365;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.StringTokenizer;

class Main {

	void solve() throws IOException {
		InputReader reader = new InputReader( System.in );
		int cases = reader.nextInt();

		for ( int i = 0; i < cases; ++i ) {
			wrap( reader.nextInt() );
		}
	}

	private void wrap( int N ) {
		int minWrap = Integer.MAX_VALUE;
		int worst = N * 4 + 2;
		int maxVol = (int) Math.sqrt( N ) + N;

		for ( int h = 1; h <= N; ++h ) {
			for ( int w = 1; w <= N / h; ++w ) {
				for ( int l = 1; l <= N / h; ++l ) {
					int volume = h * w * l;

					if ( volume >= maxVol ) {
						break;
					}

					if ( volume == N ) {
						int wrap = paper( h, w, l );

						if ( wrap < minWrap ) {
							minWrap = wrap;
						}

						if ( wrap > worst ) {
							break;
						}
					}
				}
			}
		}

		System.out.println( minWrap == Integer.MAX_VALUE ? 0 : minWrap );
	}

	private int paper( int h, int w, int l ) {
		return 2 * w * l + 2 * h * l + 2 * h * w;
	}

	static class InputReader {
		private BufferedReader reader;
		private StringTokenizer tokenizer;

		public InputReader( InputStream stream ) {
			reader = new BufferedReader( new InputStreamReader( stream ) );
			tokenizer = null;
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

		public int nextInt() {
			String next = next();

			if ( next == null ) {
				return -1;
			}

			return Integer.parseInt( next );
		}
	}

	public static void main( String args[] ) {
		Main solver = new Main();

		try {
			solver.solve();
		} catch ( Throwable t ) {
			t.printStackTrace();
		}
	}

}
