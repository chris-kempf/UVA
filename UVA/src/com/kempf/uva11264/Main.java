package com.kempf.uva11264;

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
			int numCoins = reader.nextInt();
			long[] coins = new long[ numCoins ];
			long sum = 0;
			int maxCollected = 0;

			for ( int j = 0; j < numCoins; ++j ) {
				coins[j] = reader.nextInt();
				sum += coins[j];
				int collected = collect( coins, j + 1, sum );

				if ( collected > maxCollected ) {
					maxCollected = collected;
				}
			}

			System.out.println( maxCollected );
		}
	}

	private int collect( long[] coins, int numCoins, long sum ) {
		int col = 0;

		while ( sum > 0 ) {
			for ( int i = numCoins - 1; i >= 0; --i ) {
				if ( coins[i] <= sum ) {
					++col;

					while ( coins[i] <= sum ) {
						sum -= coins[i];
					}
				}
			}
		}

		return col;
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
