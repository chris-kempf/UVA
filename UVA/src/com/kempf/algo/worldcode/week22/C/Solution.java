package com.kempf.algo.worldcode.week22.C;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.Arrays;
import java.util.StringTokenizer;

public class Solution {
	private InputReader reader;

	void solve() throws IOException {
		reader = new InputReader( System.in );
		int N = reader.nextInt();
		long[] X = load( N );
		long[] Y = load( N );

		long subs = 0;
		long adds = 0;

		for ( int n = 0; n < N; ++n ) {
			if ( X[n] > Y[n] ) {
				subs += X[n] - Y[n];
			} else {
				adds += Y[n] - X[n];
			}
		}

		if ( subs != adds ) {
			System.out.println( -1 );
		} else {
			System.out.println( subs );
		}
	}

	private long[] load( int N ) {
		long[] ns = new long[ N ];

		for ( int n = 0; n < N; ++n ) {
			ns[n] = reader.nextInt();
		}

		Arrays.sort( ns );
		return ns;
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
