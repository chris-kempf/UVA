package com.kempf.algo.worldcode.week23.D;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.StringTokenizer;

public class SolutionOrig {
	private static final long MOD = 1000000007;

	void solve() throws IOException {
		InputReader reader = new InputReader( System.in );
		char[] s = reader.next().toCharArray();
		int m = reader.nextInt();

		boolean sameChar = true;
		char c = s[0];
		for ( int i = 1; i < s.length; ++i ) {
			if ( s[i] != c ) {
				sameChar = false;
				break;
			}
		}

		long ts = m / s.length;
		if ( sameChar ) {
			ts = m;
		}

		//		System.out.println( ts % MOD );
		System.out.println( ts );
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
		new SolutionOrig().solve();
	}

}
