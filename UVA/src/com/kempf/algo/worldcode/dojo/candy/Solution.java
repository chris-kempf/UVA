package com.kempf.algo.worldcode.dojo.candy;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.StringTokenizer;

public class Solution {

	void solve() throws IOException {
		InputReader reader = new InputReader( System.in );
		int N = reader.nextInt();
		int[] rate = new int[ N ];

		for ( int n = 0; n < N; ++n ) {
			rate[n] = reader.nextInt();
		}

		int[] dec = decreasing( rate, N );
		int candyAss = 1;
		if ( N > 1 && rate[0] > rate[1] ) {
			candyAss = 2;
		}

		long total = 0;
		for ( int n = 0; n < N - 1; ++n ) {
			total += candyAss;

			if ( rate[n + 1] > rate[n] ) {
				++candyAss;
			} else {
				if ( candyAss > 1 ) {
					--candyAss;
				}
			}
		}

		total += candyAss;
		System.out.println( total );
	}

	private int[] decreasing( int[] rate, int N ) {
		int[] dec = new int[ N ];

		for ( int i = 0; i < N; ++i ) {
			int run = 1;

			int i2 = i + 1;
			while ( i2 < N && rate[i2] < rate[i2 - 1] ) {
				++run;
				++i2;
			}

			dec[i] = run;
		}

		return dec;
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
