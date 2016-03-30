package com.kempf.uva1213;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.ArrayList;
import java.util.List;
import java.util.StringTokenizer;

class Main {
	private static int MAX_P = 1121;
	private static int SET_SZ = 14;

	private int dp[][] = new int[ MAX_P + 1 ][ SET_SZ + 1 ];
	private List<Integer> ps = primesToN( MAX_P );

	void solve() throws IOException {
		InputReader reader = new InputReader( System.in );
		StringBuilder buffer = new StringBuilder( 2048 );
		init();
		
		while ( true ) {
			int n = reader.nextInt();
			int k = reader.nextInt();

			if ( n == 0 && k == 0 ) {
				break;
			}

			buffer.append( waysToMakeSum( n, k ) ).append( '\n' );
		}

		System.out.print( buffer );
	}

	private void init() {
		dp[0][0] = 1;

		for ( int num = 0, lim = ps.size(); num < lim; num++ ) {
			int p = ps.get( num );

			for ( int i = MAX_P; i >= p; i-- ) {
				for ( int j = 1; j <= SET_SZ; j++ ) {
					dp[i][j] += dp[i - p][j - 1];
				}
			}
		}
	}

	protected int waysToMakeSum( int sum, int numPrimes ) {
		return dp[sum][numPrimes];
	}

	private List<Integer> primesToN( int N ) {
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
