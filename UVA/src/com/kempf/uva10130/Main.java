package com.kempf.uva10130;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.StringTokenizer;

class Main {

	private static final int MAX_CAP = 30;

	void solve() throws IOException {
		InputReader reader = new InputReader( System.in );
		int cases = reader.nextInt();
		int[] prices = new int[ 1000 ];
		int[] weights = new int[ 1000 ];

		for ( int i = 0; i < cases; ++i ) {
			int N = reader.nextInt();

			for ( int j = 0; j < N; ++j ) {
				prices[j] = reader.nextInt();
				weights[j] = reader.nextInt();
			}

			int[][] packed = packSack( N, prices, weights );
			int peeps = reader.nextInt();
			int total = 0;

			for ( int j = 0; j < peeps; ++j ) {
				total += packed[N][reader.nextInt()];
			}

			System.out.println( total );
		}
	}

	private int[][] packSack( int N, int[] prices, int[] weights ) {
		int[][] packed = new int[ N + 1 ][ MAX_CAP + 1 ];

		for ( int i = 1; i <= N; ++i ) {
			for ( int j = 0; j <= MAX_CAP; ++j ) {
				if ( weights[i - 1] <= j ) {
					packed[i][j] = Math.max( packed[i - 1][j], packed[i - 1][j - weights[i - 1]] + prices[i - 1] );
				} else {
					packed[i][j] = packed[i - 1][j];
				}
			}
		}

		return packed;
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
