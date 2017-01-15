package com.kempf.algo.worldcode.woc28.C;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.StringTokenizer;

public class Solution3 {
	private static int[] mask;

	static {
		mask = new int[ 22 ];
		mask[0] = 1;
		for ( int i = 1; i < mask.length; ++i ) {
			mask[i] = mask[i - 1] << 1;
		}
	}

	void solve() throws IOException {
		InputReader reader = new InputReader( System.in );
		int N = reader.nextInt();
		String s = reader.readln().trim();

		int ct = 0;
		int max = (int) Math.pow( 2, N );
		for ( int state = 1; state < max; ++state ) {
			int num = 0;
			int id = 0;

			for ( int n = N - 1; n >= 0 && id < 3; --n ) {
				if ( ( mask[n] & state ) == mask[n] ) {
					int dig = s.charAt( n ) - '0';

					if ( id == 0 ) {
						num = dig;
					} else if ( id == 1 ) {
						num += dig * 10;
					} else if ( id == 2 ) {
						num += dig * 100;
					}

					++id;
				}
			}

			if ( num % 8 == 0 ) {
				++ct;
			}

		}

		System.out.println( ct );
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
		new Solution3().solve();
	}

}
