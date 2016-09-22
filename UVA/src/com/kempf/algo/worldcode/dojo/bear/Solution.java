package com.kempf.algo.worldcode.dojo.bear;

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
		char[] c = reader.readln().trim().toCharArray();

		int left = N - 1;
		int[] cts = new int[ 4 ];
		int maxCt = N / 4;

		while ( left >= 0 ) {
			Base b = Base.valueOf( String.valueOf( c[left] ) );

			++cts[b.ordinal()];
			if ( cts[b.ordinal()] > maxCt ) {
				break;
			} else {
				--left;
			}
		}

		Arrays.fill( cts, 0 );
		int right = 0;
		int idx = 0;
		while ( idx < left ) {
			Base b = Base.valueOf( String.valueOf( c[idx] ) );
			++cts[b.ordinal()];

			int targ = cts[0];
			boolean foundEq = true;
			for ( int i = 1; i < cts.length && foundEq; ++i ) {
				if ( cts[i] != targ ) {
					foundEq = false;
				}
			}

			if ( foundEq ) {
				right = idx;
				Arrays.fill( cts, 0 );
			}

			++idx;
		}

		System.out.println( left - right + 1 );
	}

	private static enum Base {
		A, T, C, G;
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
