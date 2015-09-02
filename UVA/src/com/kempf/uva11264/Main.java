package com.kempf.uva11264;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.HashSet;
import java.util.Set;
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
		Set<Long> collected = new HashSet<Long>();

		for ( int idx = coins.length - 1; idx >= 0; --idx ) {
			if ( sum >= coins[idx] ) {
				collected.add( coins[idx] );
				sum -= coins[idx];
				++idx;
			}
		}

		return collected.size();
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
