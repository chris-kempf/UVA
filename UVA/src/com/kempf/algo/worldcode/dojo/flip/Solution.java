package com.kempf.algo.worldcode.dojo.flip;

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
			int n = reader.nextInt();
			int twon = 2 * n;
			int[][] m = new int[ twon ][ twon ];

			for ( int r = 0; r < twon; ++r ) {
				for ( int c = 0; c < twon; ++c ) {
					m[r][c] = reader.nextInt();
				}
			}

			int max = 0;
			for ( int r = 0; r < n; ++r ) {
				for ( int c = 0; c < n; ++c ) {
					int best = Math.max( m[r][c], Math.max( m[r][twon - c - 1], Math.max( m[twon - r - 1][c], m[twon - r - 1][twon - c - 1] ) ) );
					max += best;
				}
			}

			buffer.append( max ).append( '\n' );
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
