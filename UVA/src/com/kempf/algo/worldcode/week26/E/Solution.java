package com.kempf.algo.worldcode.week26.E;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.StringTokenizer;

public class Solution {

	void solve() throws IOException {
		InputReader reader = new InputReader( System.in );
		int N = reader.nextInt();

		int ps = N - 2;
		int lim = N / 2 + N % 2;
		for ( int a = 2; a <= N; ++a ) {
			for ( int b = a + 1; b <= N; ++b ) {
				boolean done = false;
				
				for ( int i = 1; i <= b && !done; ++i ) {
					int cur = i * a;
					int left = N - cur;

					if ( left % b == 0 ) {
						++ps;
						done = true;
						break;
					}
				}
			}
		}

		System.out.println( ps );
	}

	private int gcd( int a, int b ) {
		while ( b != 0 ) {
			int t = b;
			b = a % b;
			a = t;
		}

		return a;
	}

	private boolean sol( int a, int b ) {
		int s = 0;
		int t = 1;

		while ( b != 0 ) {
			int q = a / b;
			int temp = b;
			b = a % b;
			a = temp;

			if ( b != 0 ) {
				int ns = t - q * s;
				int nt = s - q * t;
				s = ns;
				t = nt;
			}
		}

		return s > 0 && t > 0;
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
