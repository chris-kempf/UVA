package com.kempf.uva12455;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.StringTokenizer;

class Main {

	private static int[] masks;

	static {
		masks = new int[ 20 ];
		masks[0] = 1;

		for ( int i = 1; i < masks.length; ++i ) {
			masks[i] = masks[i - 1] << 1;
		}
	}

	void solve() throws IOException {
		InputReader reader = new InputReader( System.in );
		int cases = reader.nextInt();

		for ( int i = 0; i < cases; ++i ) {
			int target = reader.nextInt();
			int numBars = reader.nextInt();
			int[] bars = new int[ numBars ];

			for ( int j = 0; j < bars.length; ++j ) {
				bars[j] = reader.nextInt();
			}

			solder( bars, numBars, target );
		}
	}

	private void solder( int[] bars, int numBars, int target ) {
		int states = (int) Math.pow( 2, numBars );
		boolean madeRod = false;

		for ( int i = 1; i <= states; ++i ) {
			int cur = 0;

			for ( int j = 0; j < numBars; ++j ) {
				if ( ( i & masks[j] ) == masks[j] ) {
					cur += bars[j];

					if ( cur > target ) {
						break;
					}
				}
			}

			if ( cur == target ) {
				madeRod = true;
				break;
			}
		}

		System.out.println( madeRod ? "YES" : "NO" );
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
