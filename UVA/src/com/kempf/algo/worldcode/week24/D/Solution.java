package com.kempf.algo.worldcode.week24.D;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.StringTokenizer;

public class Solution {

	void solve() throws IOException {
		InputReader reader = new InputReader( System.in );

		int cols = reader.nextInt();
		long rows = reader.nextLong();
		int[] ns = new int[ cols ];

		for ( int c = 0; c < cols; ++c ) {
			ns[c] = reader.nextInt();
		}

		if ( rows == 1 ) {
			print( ns );
			return;
		}

		long xorShift = 1;
		while ( xorShift < rows ) {
			int[] temp = new int[ cols ];
			for ( int c = 0; c < cols; ++c ) {
				temp[c] = ns[c] ^ ns[(int) ( ( c + xorShift ) % cols )];
			}

			xorShift *= 2;
			ns = temp;

			if ( xorShift * 2 > rows ) {
				rows -= ( xorShift - 1 );
				xorShift = 1;
			}
		}

		print( ns );
	}

	private void print( int[] ns ) {
		for ( int i = 0; i < ns.length; ++i ) {
			if ( i > 0 ) {
				System.out.print( " " );
			}
			System.out.print( ns[i] );
		}

		System.out.println();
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
