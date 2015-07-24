package com.kempf.uva11517;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.StringTokenizer;

class Main {
	private static final int MAX_PRICE = 10000;

	void solve() throws IOException {
		InputReader reader = new InputReader( System.in );
		int cases = reader.nextInt();

		for ( int i = 0; i < cases; ++i ) {
			int amount = reader.nextInt();
			int[] bills = new int[ reader.nextInt() ];

			for ( int j = 0; j < bills.length; ++j ) {
				bills[j] = reader.nextInt();
			}

			pay( bills, amount );
		}
	}

	/**
	 * int dp[30001];

	dp[0] = 0;
	for (int i=1; i<=30000; i++)
	dp[i] = INFINITE;

	for each coin C do
	for (int v = 30001 - C - 1; v >= 0; v--)
	    if (dp[v] < INFINITE)
	        dp[v+C] = min(dp[v+C], dp[v]+1);

	 * @param bills
	 * @param amount
	 */

	private void pay( int[] bills, int amount ) {
		int[] dp = new int[ MAX_PRICE + 1 ];
		dp[0] = 0;

		for ( int i = 1; i <= MAX_PRICE; i++ ) {
			dp[i] = Integer.MAX_VALUE;
		}

		for ( int bill : bills ) {
			for ( int val = MAX_PRICE - bill; val >= 0; --val ) {
				if ( dp[val] != Integer.MAX_VALUE ) {
					dp[val + bill] = Math.min( dp[val + bill], dp[val] + 1 );
				}
			}
		}

		for ( int i = amount; i <= MAX_PRICE; ++i ) {
			if ( dp[i] != Integer.MAX_VALUE ) {
				System.out.println( i + " " + dp[i] );
				break;
			}
		}
	}

	//	private void pay( int[] bills, int amount ) {
	//		int[] minBillCounts = getMinBillCounts( bills, amount );
	//
	//		for ( int i = amount; i <= MAX_PRICE; ++i ) {
	//			if ( minBillCounts[i] != 0 ) {
	//				System.out.println( i + " " + minBillCounts[i] );
	//				break;
	//			}
	//		}
	//	}

	private int[] getMinBillCounts( int[] bills, int amount ) {
		int[] minBillCounts = new int[ MAX_PRICE + 1 ];

		for ( int value = 1; value <= MAX_PRICE; ++value ) {
			int minBills = Integer.MAX_VALUE;

			for ( int bidx = 0; bidx < bills.length; ++bidx ) {
				int bill = bills[bidx];

				if ( value - bill >= 0 ) {
					int cur = minBillCounts[value - bill] + 1;

					if ( cur < minBills ) {
						minBills = cur;
					}
				}

				minBillCounts[value] = minBills == Integer.MIN_VALUE ? 0 : minBills;
			}
		}

		return minBillCounts;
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
