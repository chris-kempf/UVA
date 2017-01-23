package com.kempf.algo.worldcode.euler11;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.Arrays;
import java.util.StringTokenizer;

public class Solution {
	private static final int[] dr = new int[] { 0, 1, 1, 1 };
	private static final int[] dc = new int[] { 1, 0, 1, -1 };

	void solve() throws IOException {
		InputReader reader = new InputReader( System.in );
		int[][] ns = new int[ 20 ][ 20 ];

		for ( int r = 0; r < 20; ++r ) {
			for ( int c = 0; c < 20; ++c ) {
				ns[r][c] = reader.nextInt();
			}
		}

		int best = Integer.MIN_VALUE;
		for ( int r = 0; r < 20; ++r ) {
			for ( int c = 0; c < 20; ++c ) {
				int[] pos = new int[ 4 ];
				Arrays.fill( pos, 1 );

				for ( int len = 0; len < 4; ++len ) {
					for ( int del = 0; del < dr.length; ++del ) {
						int nr = r + dr[del] * len;
						int nc = c + dc[del] * len;

						if ( nr < 20 && nc < 20 && nr >= 0 && nc >= 0 ) {
							pos[del] *= ns[nr][nc];
						} else {
							pos[del] = Integer.MIN_VALUE;
						}
					}
				}

				for ( int p : pos ) {
					if ( p > best ) {
						best = p;
					}
				}
			}
		}

		System.out.println( best );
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
