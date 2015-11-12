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

			for ( int j = 0; j < numCoins; ++j ) {
				coins[j] = reader.nextInt();
				sum += coins[j];
			}

			System.out.println( collect( coins, sum ) );
		}
	}

	private int collect( long[] coins, long sum ) {
		int uniques = coins( coins, sum );

		for ( int i = coins.length - 1; i >= 0; --i ) {
			sum -= coins[i];
			int nextun = coins( coins, sum );

			if ( nextun > uniques ) {
				uniques = nextun;
			}
		}

		return uniques;
	}

	private int coins( long[] coins, long sum ) {
		int uns = 0;

		for ( int i = coins.length - 1; i >= 0; --i ) {
			if ( sum >= coins[i] ) {
				long d = sum / coins[i];
				sum -= d * coins[i];
				++uns;
			}
		}

		return uns;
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
