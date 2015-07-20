package com.kempf.uva1213;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.ArrayList;
import java.util.List;
import java.util.StringTokenizer;

class Main {
	private static final int MAX_P = 1120;
	private static int[][] dp;

	static {
		dp = new int[ 1121 ][ 15 ];
		List<Integer> ps = primesToN( 1121 );
		int nps = ps.size();

		for ( int pidx = 0; pidx < nps; ++pidx ) {
			int np = ps.get( pidx );

			dp[np][1] = 1;
		}

		for ( int k = 2; k <= 14; ++k ) {
			for ( int pidx = 0; pidx < nps; ++pidx ) {
				int np = ps.get( pidx );

				for ( int idx = 1; idx <= MAX_P; ++idx ) {
					if ( dp[idx][k - 1] != 0 ) {
						if ( idx + np <= MAX_P ) {
                               
						}
					}
				}
			}
		}
		for ( int pidx = 0; pidx < nps; ++pidx ) {
			for ( int j = 1; j <= MAX_P; ++j ) {
				int np = ps.get( j );

				if ( np >= j ) {
					//					dp[ ]
				}

				//				if ( diveTimes[i - 1] <= j ) {
				//					recoveredTreasure[i][j] = Math.max( recoveredTreasure[i - 1][j], recoveredTreasure[i - 1][j - diveTimes[i - 1]] + coins[i - 1] );
				//				} else {
				//					recoveredTreasure[i][j] = recoveredTreasure[i - 1][j];
				//				}
			}
		}
	}

	void solve() throws IOException {
		InputReader reader = new InputReader( System.in );
	}

	private static List<Integer> primesToN( int N ) {
		List<Integer> primes = new ArrayList<Integer>();
		int[] sieve = new int[ N ];
		int limit = (int) Math.sqrt( N );

		for ( int i = 2; i <= limit; ++i ) {
			for ( int j = i + i; j < N; j += i ) {
				sieve[j] = 1;
			}
		}

		for ( int i = 2; i < sieve.length; ++i ) {
			if ( sieve[i] == 0 ) {
				primes.add( i );
			}
		}

		return primes;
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
