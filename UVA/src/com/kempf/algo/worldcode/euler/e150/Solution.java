package com.kempf.algo.worldcode.euler.e150;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.StringTokenizer;

public class Solution {
	private StringBuilder buffer = new StringBuilder( 16384 );

	void solve() throws IOException {
		InputReader reader = new InputReader( System.in );
		int N = reader.nextInt();
		int K = reader.nextInt();

		List<Integer> tris = new ArrayList<Integer>();
		int[][] grid = new int[ N ][ N ];
		for ( int i = 0; i < N; ++i ) {
			for ( int j = 0; j < i + 1; ++j ) {
				grid[i][j] = reader.nextInt();
				tris.add( grid[i][j] );
			}
		}

		for ( int sr = 0; sr < N; ++sr ) {
			for ( int sc = 0; sc < sr + 1; ++sc ) {
				int total = grid[sr][sc];

				int r = sr + 1;
				int spread = 2;
				while ( r < N ) {
					for ( int c = sc; c < sc + spread; ++c ) {
						total += grid[r][c];
					}

					tris.add( total );
					++r;
					++spread;
				}
			}
		}

		Collections.sort( tris );
		for ( int k = 0; k < K; ++k ) {
			buffer.append( tris.get( k ) ).append( '\n' );
		}
		System.out.print( buffer );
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
