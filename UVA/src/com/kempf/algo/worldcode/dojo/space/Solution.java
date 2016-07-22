package com.kempf.algo.worldcode.dojo.space;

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
		int M = reader.nextInt();
		int[] st = new int[ M ];

		for ( int m = 0; m < M; ++m ) {
			st[m] = reader.nextInt();
		}

		Arrays.sort( st );
		int d = 0;
		for ( int i = 0; i < st.length - 1; ++i ) {
			int next = ( st[i + 1] - st[i] ) / 2;

			if ( next > d ) {
				d = next;
			}
		}

		if ( st[0] > d ) {
			d = st[0];
		}

		if ( N - 1 - st[M - 1] > d ) {
			d = N - 1 - st[M - 1];
		}

		System.out.println( d );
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
