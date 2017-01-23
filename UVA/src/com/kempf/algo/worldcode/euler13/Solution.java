package com.kempf.algo.worldcode.euler13;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.StringTokenizer;

public class Solution {
	private StringBuilder buffer = new StringBuilder( 16384 );

	void solve() throws IOException {
		InputReader reader = new InputReader( System.in );
		int N = reader.nextInt();

		int[][] grid = new int[ N + 2 ][ 53 ];
		for ( int n = 0; n < N; ++n ) {
			String num = reader.readln().trim();

			int row = n + 1;
			int idx = grid[row].length - 1;
			for ( int c = 49; c >= 0; --c ) {
				grid[row][idx--] = num.charAt( c ) - '0';
			}
		}

		add( grid );

		int answerIdx = grid.length - 1;
		int printed = 0;
		for ( int c = 0; printed < 10; ++c ) {
			if ( printed != 0 || grid[answerIdx][c] != 0 ) {
				buffer.append( grid[answerIdx][c] );
				++printed;
			}
		}
		
		System.out.print( buffer );
	}

	private void add( int[][] grid ) {
		int answerIdx = grid.length - 1;

		for ( int c = grid[0].length - 1; c >= 0; --c ) {
			int sum = 0;

			for ( int r = 0; r < answerIdx; ++r ) {
				sum += grid[r][c];
			}

			grid[answerIdx][c] = sum % 10;
			if ( c != 0 ) {
				grid[0][c - 1] = sum / 10;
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
