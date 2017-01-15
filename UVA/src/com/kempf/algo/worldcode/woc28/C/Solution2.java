package com.kempf.algo.worldcode.woc28.C;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.StringTokenizer;

public class Solution2 {
	private static final long MOD = 1000000007;

	void solve() throws IOException {
		InputReader reader = new InputReader( System.in );
		int N = reader.nextInt();
		String s = reader.readln().trim();
		int[] zs = zeros( s );
		long ans = 0;

		for ( int n = N - 1; n >= 0; --n ) {
			int fromHere = 0;
			int num = s.charAt( n ) - '0';
			if ( num == 8 ) {
				++fromHere;
			}

			if ( n - 1 >= 0 && s.charAt( n - 1 ) != '0' ) {
				num += ( s.charAt( n - 1 ) - '0' ) * 10;
				if ( num % 8 == 0 ) {
					++fromHere;
				}
			}

			if ( n - 2 >= 0 ) {
				num += ( s.charAt( n - 2 ) - '0' ) * 100;
				if ( num % 8 == 0 ) {
					fromHere += ( n - 2 ) - zs( n - 3, zs );

					if ( s.charAt( n - 2 ) != '0' ) {
						++fromHere;
					}
				}
			}

			ans += fromHere;
			ans %= MOD;
		}

		System.out.println( ans );
	}

	private int zs( int idx, int[] zs ) {
		if ( idx < 0 ) {
			return 0;
		}

		return zs[idx];
	}

	private int[] zeros( String s ) {
		int[] ct = new int[ s.length() ];

		for ( int n = 1, N = s.length(); n < N; ++n ) {
			if ( s.charAt( n ) == '0' ) {
				ct[n] = ct[n - 1] + 1;
			} else {
				ct[n] = ct[n - 1];
			}
		}

		return ct;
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
		new Solution2().solve();
	}

}
