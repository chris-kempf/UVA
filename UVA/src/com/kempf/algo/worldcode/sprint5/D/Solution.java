package com.kempf.algo.worldcode.sprint5.D;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.StringTokenizer;

public class Solution {
	private static final long MOD = 1000000007;

	void solve() throws IOException {
		InputReader reader = new InputReader( System.in );
		int cases = reader.nextInt();
		long[] facts = facts( 500000 );

		for ( int i = 0; i < cases; ++i ) {
			int ints = reader.nextInt();
			int lis = reader.nextInt();

			if ( ints == lis ) {
				System.out.println( 1 );
			} else {
				int gap = ints - lis;
				long denom = facts[lis] * facts[gap] % MOD;
				long ans = facts[ints] / denom;
				long sub = ans;
				long subExtend = ans;

				long pow = lis;
				for ( int g = 1; g < gap; ++g ) {
					pow *= lis;
					pow %= MOD;
					++subExtend;
					sub += subExtend;
				}

				if ( ints - lis == 1 ) {
					long copy = ans - 1;
					ans *= pow;
					ans -= copy;
				} else {
					ans *= pow;
					ans -= sub;
				}

				ans %= MOD;
				System.out.println( ans );
			}
		}
	}

	private long[] facts( int f ) {
		long[] facts = new long[ f + 1 ];
		facts[0] = 1;
		facts[1] = 1;

		for ( int i = 2; i <= f; ++i ) {
			facts[i] = ( facts[i - 1] * i ) % MOD;
		}

		return facts;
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

		public double nextDouble() {
			String next = next();

			if ( next == null ) {
				return -1;
			}

			return Double.parseDouble( next );
		}

		public long nextLong() {
			String next = next();

			if ( next == null ) {
				return -1;
			}

			return Long.parseLong( next );
		}

		public int nextInt() {
			String next = next();

			if ( next == null ) {
				return -1;
			}

			return Integer.parseInt( next );
		}
	}

	public static void main( String args[] ) throws IOException {
		new Solution().solve();
	}

}
