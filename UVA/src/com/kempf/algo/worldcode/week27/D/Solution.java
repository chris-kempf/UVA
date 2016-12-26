package com.kempf.algo.worldcode.week27.D;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.StringTokenizer;

public class Solution {
	private StringBuilder buffer = new StringBuilder( 16384 );

	void solve() throws IOException {
		InputReader reader = new InputReader( System.in );
		int Q = reader.nextInt();

		for ( int q = 0; q < Q; ++q ) {
			int N = reader.nextInt();
			int[] ns = new int[ N ];

			for ( int n = 0; n < N; ++n ) {
				ns[n] = reader.nextInt();
			}

			boolean won = nimber( ns ) != 0;
			buffer.append( won ? 'W' : 'L' ).append( '\n' );
		}

		System.out.print( buffer );
	}

	private int nimber( int[] ns ) {
		int xor = 0;

		for ( int n : ns ) {
			if ( n % 2 == 1 ) {
				xor ^= ( n + 1 );
			} else {
				xor ^= ( n - 1 );
			}
		}

		return xor;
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
