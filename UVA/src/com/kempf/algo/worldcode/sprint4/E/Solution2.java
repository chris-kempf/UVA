package com.kempf.algo.worldcode.sprint4.E;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.Arrays;
import java.util.HashSet;
import java.util.Set;
import java.util.StringTokenizer;

public class Solution2 {
	private static final int[] dr = new int[] { -1, 0, 1, 0 };
	private static final int[] dc = new int[] { 0, -1, 0, 1 };

	private StringBuilder buffer = new StringBuilder( 16384 );
	private Set<String> paths = new HashSet<String>();
	private int max;
	private int N;
	private boolean[][] seen;
	private char[][] grid;

	void solve() throws IOException {
		InputReader reader = new InputReader( System.in );
		int P = reader.nextInt();

		for ( int p = 0; p < P; ++p ) {
			N = reader.nextInt();
			grid = new char[ 2 ][];
			grid[0] = reader.readln().trim().toCharArray();
			grid[1] = reader.readln().trim().toCharArray();
			paths.clear();
			max = 2 * N;
			char[] path = new char[ max ];
			seen = new boolean[ 2 ][ N ];

			backtrack( path, 0, 0, 0 );
//			for ( int r = 0; r < 2; ++r ) {
//				for ( int c = 0; c < N; ++c ) {
//					Arrays.fill( seen[0], false );
//					Arrays.fill( seen[1], false );
//					backtrack( path, 0, r, c );
//				}
//			}

			buffer.append( paths.size() ).append( '\n' );
		}

		System.out.print( buffer );
	}

	private void backtrack( char[] path, int pidx, int r, int c ) {
		if ( pidx == max ) {
			paths.add( new String( path ) );
		} else {
			for ( int del = 0; del < dr.length; ++del ) {
				int nr = r + dr[del];
				int nc = c + dc[del];

				if ( nr >= 0 && nr < 2 && nc >= 0 && nc < N && !seen[nr][nc] ) {
					path[pidx] = grid[nr][nc];
					seen[nr][nc] = true;
					backtrack( path, pidx + 1, nr, nc );
					seen[nr][nc] = false;
				}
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
		new Solution2().solve();
	}

}
