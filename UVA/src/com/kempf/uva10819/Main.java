package com.kempf.uva10819;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.StringTokenizer;

class Main {

	void solve() throws IOException {
		InputReader reader = new InputReader( System.in );
		int money;

		int[] prices = new int[ 100 ];
		int[] favors = new int[ 100 ];

		while ( ( money = reader.nextInt() ) != -1 ) {
			int itemCount = reader.nextInt();

			for ( int i = 0; i < itemCount; ++i ) {
				prices[i] = reader.nextInt();
				favors[i] = reader.nextInt();
			}

			shop( prices, favors, itemCount, money );
		}
	}

	private void shop( int[] prices, int[] favors, int items, int money ) {
		int maxToSpend = money > 1800 ? money + 200 : money;
		int[][] maxFavors = new int[ items + 1 ][ maxToSpend + 1 ];

		for ( int i = 1; i <= items; ++i ) {
			for ( int j = 0; j <= maxToSpend; ++j ) {
				if ( prices[i - 1] <= j ) {
					int withoutCurrent = maxFavors[i - 1][j];
					int withCurrent = maxFavors[i - 1][j - prices[i - 1]] + favors[i - 1];
					maxFavors[i][j] = Math.max( withoutCurrent, withCurrent );
				} else {
					maxFavors[i][j] = maxFavors[i - 1][j];
				}
			}
		}

		int totalSpent = getTotalSpent( maxFavors, items, prices, maxToSpend );
		if ( totalSpent > 2000 ) {
			System.out.println( maxFavors[items][maxToSpend] );
		} else {
			System.out.println( maxFavors[items][money] );
		}
	}

	private int getTotalSpent( int[][] maxSpent, int items, int[] prices, int budget ) {
		int totalSpent = 0;

		int curCost = budget;
		int curItemIdx = items;
		while ( curItemIdx > 0 ) {
			if ( maxSpent[curItemIdx - 1][curCost] != maxSpent[curItemIdx][curCost] ) {
				totalSpent += prices[curItemIdx - 1];
				curCost -= prices[curItemIdx - 1];
			}

			--curItemIdx;
		}
		
		return totalSpent;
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

	static class FastIntInputReader {
		private BufferedReader reader;
		private int idx;
		private String next;
		private int len;

		public FastIntInputReader( InputStream stream ) {
			reader = new BufferedReader( new InputStreamReader( stream ) );
		}

		public void next() throws IOException {
			next = reader.readLine().trim();
			idx = 0;
			len = next.length();
		}

		public int nextInt() throws IOException {
			if ( next == null || idx >= len ) {
				next();
			}

			while ( idx < len && next.charAt( idx ) == ' ' ) {
				++idx;
			}

			int num = 0;
			char ch;
			boolean neg = false;
			while ( idx < len && ( ch = next.charAt( idx ) ) != ' ' ) {
				if ( ch == '-' ) {
					neg = true;
				} else {
					num *= 10;
					num += ch - 48;
				}

				++idx;
			}

			return neg ? -num : num;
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
