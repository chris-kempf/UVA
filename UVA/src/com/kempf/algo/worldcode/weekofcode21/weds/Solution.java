package com.kempf.algo.worldcode.weekofcode21.weds;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.StringTokenizer;

public class Solution {
	private static long[] fact;
	private static double[] pows;

	static {
		pows = new double[ 63 ];
		pows[0] = 1;
		fact = new long[ 19 ];
		fact[0] = 1;

		for ( int i = 1; i < fact.length; ++i ) {
			fact[i] = fact[i - 1] * i;
		}

		for ( int i = 1; i < pows.length; ++i ) {
			pows[i] = 1.0 / ( (long) 1 << i );
		}
	}

	void solve() throws IOException {
		InputReader reader = new InputReader( System.in );
		int N = reader.nextInt();
		int[] P = new int[ N ];
		int[] counts = new int[ 101 ];

		for ( int n = 0; n < N; ++n ) {
			P[n] = reader.nextInt();
			++counts[P[n]];
		}

		long events = 0;
		for ( int c = 0; c < 101; ++c ) {
			if ( counts[c] > 1 ) {
				events += fact[counts[c]];
			}
		}

		if ( events == 0 ) {
			events = 1;
		}

		double prob = fact[N] / events;
		double ev = 0.0;
		for ( int i = 1; i < pows.length; ++i ) {
			ev += prob * pows[i];
		}

		System.out.println( String.format( "%.6f%n", ev ) );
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
