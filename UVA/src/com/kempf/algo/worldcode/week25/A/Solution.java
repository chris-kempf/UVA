package com.kempf.algo.worldcode.week25.A;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.StringTokenizer;

public class Solution {

	void solve() throws IOException {
		InputReader reader = new InputReader( System.in );
		int sza = reader.nextInt();
		int szb = reader.nextInt();

		int[] A = new int[ sza ];
		int[] B = new int[ szb ];

		for ( int a = 0; a < sza; ++a ) {
			A[a] = reader.nextInt();
		}

		for ( int b = 0; b < szb; ++b ) {
			B[b] = reader.nextInt();
		}

		int tweens = 0;

		for ( int x = 1; x <= 100; ++x ) {
			if ( areFactorsOfX( A, x ) && xIsFactorOf( B, x ) ) {
				++tweens;
			}
		}
		
		System.out.println( tweens );
	}

	private boolean xIsFactorOf( int[] ns, int x ) {
		for ( int n : ns ) {
			if ( n % x != 0 ) {
				return false;
			}
		}
		return true;
	}

	private boolean areFactorsOfX( int[] ns, int x ) {
		for ( int n : ns ) {
			if ( x % n != 0 ) {
				return false;
			}
		}

		return true;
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
