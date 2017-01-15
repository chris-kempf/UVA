package com.kempf.algo.worldcode.euler2;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.StringTokenizer;

public class Solution {
	private static long[] evs;
	static {
		long max = (long) Math.pow( 10, 16 );
		max *= 5;

		evs = new long[ 500 ];
		evs[0] = 2;

		long[] last2 = new long[ 2 ];
		last2[0] = 1;
		last2[1] = 2;

		int idx = 1;
		while ( last2[1] < max ) {
			long next = last2[0] + last2[1];

			if ( next % 2 == 0 ) {
				evs[idx++] = next;
			}

			last2[0] = last2[1];
			last2[1] = next;
		}
	}

	private StringBuilder buffer = new StringBuilder( 16384 );

	void solve() throws IOException {
		InputReader reader = new InputReader( System.in );
		int T = reader.nextInt();

		for ( int t = 0; t < T; ++t ) {
			long N = reader.nextLong();

			long sum = 0;
			for ( int i = 0; i < evs.length; ++i ) {
				if ( evs[i] <= N ) {
					sum += evs[i];
				}
			}

			buffer.append( sum ).append( '\n' );
		}

		System.out.print( buffer );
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
