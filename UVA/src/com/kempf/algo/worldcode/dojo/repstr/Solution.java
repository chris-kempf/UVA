package com.kempf.algo.worldcode.dojo.repstr;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.StringTokenizer;

public class Solution {

	void solve() throws IOException {
		InputReader reader = new InputReader( System.in );
		char[] s = reader.readln().trim().toCharArray();
		int as = 0;

		for ( char c : s ) {
			if ( c == 'a' ) {
				++as;
			}
		}

		long N = reader.nextLong();

		long ans = 0;
		if ( N < s.length ) {
			for ( int i = 0; i < N; ++i ) {
				if ( s[i] == 'a' ) {
					++ans;
				}
			}
		} else if ( N == s.length ) {
			ans = as;
		} else {
			long toN = 0;

			for ( long i = N / s.length * s.length; i < N; ++i ) {
				if ( s[(int) ( i % s.length )] == 'a' ) {
					++toN;
				}
			}

			ans = toN + as * ( N / s.length );
		}

		System.out.println( ans );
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
