package com.kempf.algo.worldcode.dojo.clouds2;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.Arrays;
import java.util.StringTokenizer;

public class Solution {

	void solve() throws IOException {
		InputReader reader = new InputReader( System.in );
		int N = reader.nextInt();
		boolean[] safe = new boolean[ N ];
		for ( int n = 0; n < N; ++n ) {
			if ( reader.nextInt() == 0 ) {
				safe[n] = true;
			}
		}

		int[] dists = new int[ N ];
		Arrays.fill( dists, Integer.MAX_VALUE );
		dists[0] = 0;

		for ( int c = 0; c < N; ++c ) {
			if ( safe[c] ) {
				if ( c + 1 < N && safe[c + 1] ) {
					dists[c + 1] = Math.min( dists[c + 1], dists[c] + 1 );
				}

				if ( c + 2 < N && safe[c + 2] ) {
					dists[c + 2] = Math.min( dists[c + 2], dists[c] + 1 );
				}
			}
		}

		System.out.println( dists[N - 1] );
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
