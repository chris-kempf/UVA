package com.kempf.algo.worldcode.woc28.E;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.StringTokenizer;

public class Solution {

	void solve() throws IOException {
		InputReader reader = new InputReader( System.in );

		reader.nextInt();
		int rems = reader.nextInt();
		String c = reader.next();

		System.out.println( white( c, rems ) );
	}

	private double white( String c, int rems ) {
		if ( rems == 0 ) {
			return 0.0;
		}

		int N = c.length();
		double best = 0.0;
		int remed = 0;

		for ( int n = 0; n < N; ++n ) {
			if ( c.charAt( n ) == 'W' ) {

			} else {
				int idx = N - n - 1;
				if ( c.charAt( idx ) == 'W' ) {

				}
			}
		}

		return 0;
	}

	private String subsy( String s, int i ) {
		if ( i == 0 ) {
			return s.substring( 1 );
		} else if ( i == s.length() - 1 ) {
			return s.substring( 0, s.length() - 1 );
		} else {
			return s.substring( 0, i ) + s.substring( i + 1, s.length() );
		}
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
