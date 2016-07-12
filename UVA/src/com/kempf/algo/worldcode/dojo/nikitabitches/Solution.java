package com.kempf.algo.worldcode.dojo.nikitabitches;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.StringTokenizer;

public class Solution {

	void solve() throws IOException {
		InputReader reader = new InputReader( System.in );
		int T = reader.nextInt();

		for ( int t = 0; t < T; ++t ) {
			int N = reader.nextInt();
			long[] ns = new long[ N ];

			for ( int n = 0; n < N; ++n ) {
				ns[n] = reader.nextInt();
			}

			System.out.println( score( 0, N, ns ) );
		}
	}

	private int score( int start, int end, long[] ns ) {
		if ( end - start <= 1 ) {
			return 0;
		}

		long sum = 0;
		for ( int i = start; i < end; ++i ) {
			sum += ns[i];
		}

		if ( sum % 2 != 0 ) {
			return 0;
		}

		long targ = sum / 2;
		for ( int i = end - 1; i >= start; --i ) {
			sum -= ns[i];

			if ( sum == targ ) {
				return 1 + Math.max( score( start, i, ns ), score( i, end, ns ) );
			}
		}

		return 0;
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
