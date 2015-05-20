package com.kempf.uva10003;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.Arrays;
import java.util.StringTokenizer;

class CopyOfMain {

	private int[][] dp = new int[ 55 ][ 55 ];

	void solve() throws IOException {
		InputReader reader = new InputReader( System.in );
		int len;

		while ( ( len = reader.nextInt() ) != 0 ) {
			int numCuts = reader.nextInt();
			int[] cuts = new int[ numCuts + 2 ];
			cuts[0] = 0;

			for ( int j = 1; j <= numCuts; ++j ) {
				cuts[j] = reader.nextInt();
			}

			cuts[cuts.length - 1] = len;
			System.out.println( String.format( "The minimum cutting is %d.", getCost( cuts ) ) );
		}
	}

	public int getCost( int[] cuts ) {
		int n = cuts.length;

		for ( int i = 0; i < n; ++i ) {
			Arrays.fill( dp[i], 0, n, 0 );
		}

		for ( int ii = 1; ii < n; ii++ ) {
			for ( int i = 0; i < n - ii; i++ ) {
				int j = i + ii;
				dp[i][j] = Integer.MAX_VALUE;

				for ( int k = i; k < j; k++ ) {
					int q = dp[i][k] + dp[k + 1][j] + cuts[j] - cuts[i];

					if ( q < dp[i][j] ) {
						dp[i][j] = q;
					}
				}
			}
		}

		return dp[0][n - 1];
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
		CopyOfMain solver = new CopyOfMain();

		try {
			solver.solve();
		} catch ( Throwable t ) {
			t.printStackTrace();
		}
	}

}
