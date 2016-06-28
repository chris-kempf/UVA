package com.kempf.algo.worldcode.weekofcode21.mon;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.StringTokenizer;

public class Solution {
	private static final double EPS = 1e-8;

	void solve() throws IOException {
		InputReader reader = new InputReader( System.in );
		int x1 = reader.nextInt();
		int v1 = reader.nextInt();
		int x2 = reader.nextInt();
		int v2 = reader.nextInt();

		if ( v1 == v2 ) {
			if ( x1 == x2 ) {
				System.out.println( "YES" );
			} else {
				System.out.println( "NO" );
			}
		} else {
			double x = ( (double) x2 - x1 ) / ( (double) v1 - v2 );

			if ( x > 0.0 && Math.abs( Math.round( x ) - x ) < EPS ) {
				System.out.println( "YES" );
			} else {
				System.out.println( "NO" );
			}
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
