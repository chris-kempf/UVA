package com.kempf.uva562;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.StringTokenizer;

class Main {

	void solve() throws IOException {
		InputReader reader = new InputReader( System.in );
		int cases = reader.nextInt();
		int[] coins = new int[ 100 ];

		for ( int i = 0; i < cases; ++i ) {
			int n = reader.nextInt();

			for ( int j = 0; j < n; ++j ) {
				coins[j] = reader.nextInt();
			}

			System.out.println( divvyCoins( n, coins ) );
		}
	}

	private int divvyCoins( int n, int[] denoms ) {
		int totalValue = sum( n, denoms );

		if ( n == 1 ) {
			return denoms[0];
		}

		boolean[][] partitions = new boolean[ totalValue / 2 + 1 ][ n + 1 ];
		for ( int i = 0; i < n + 1; ++i ) {
			partitions[0][i] = true;
		}

		for ( int i = 1; i <= totalValue / 2; i++ ) {
			for ( int j = 1; j <= n; j++ ) {
				if ( denoms[j - 1] <= i ) {
					partitions[i][j] = partitions[i][j - 1] || partitions[i - denoms[j - 1]][j - 1];
				} else {
					partitions[i][j] = partitions[i][j - 1];
				}
			}
		}

		int idx = totalValue / 2;

		while ( idx >= 0 && !partitions[idx][n] ) {
			--idx;
		}

		int a = idx;
		int b = totalValue - idx;
		return Math.abs( a - b );
	}

	public boolean balancePartition( int n, int[] S ) {
		int N = sum( n, S );
		boolean[][] P = new boolean[ N / 2 + 1 ][ n + 1 ];

		for ( int i = 0; i < n + 1; i++ )
			P[0][i] = true;

		for ( int i = 1; i <= N / 2; i++ )
			for ( int j = 1; j <= n; j++ )
				if ( S[j - 1] <= i )
					P[i][j] = P[i][j - 1] || P[i - S[j - 1]][j - 1];
				else
					P[i][j] = P[i][j - 1];

		return P[N / 2][n];
	}

	private int sum( int n, int[] scs ) {
		int total = 0;

		for ( int i = 0; i < n; ++i ) {
			total += scs[i];
		}

		return total;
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
