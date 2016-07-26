package com.kempf.algo.worldcode.dojo.cavity;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.StringTokenizer;

public class Solution {
	private static int[] dr = new int[] { -1, 0, 1, 0 };
	private static int[] dc = new int[] { 0, -1, 0, 1 };

	private StringBuilder buffer = new StringBuilder( 16384 );

	void solve() throws IOException {
		InputReader reader = new InputReader( System.in );
		int N = reader.nextInt();
		char[][] m = new char[ N ][];

		for ( int n = 0; n < N; ++n ) {
			m[n] = reader.readln().trim().toCharArray();
		}

		for ( int r = 1; r < N - 1; ++r ) {
			for ( int c = 1; c < N - 1; ++c ) {
				boolean cav = true;

				for ( int del = 0; del < dr.length; ++del ) {
					if ( m[r][c] <= m[r + dr[del]][c + dc[del]] ) {
						cav = false;
						break;
					}
				}

				if ( cav ) {
					m[r][c] = 'X';
				}
			}
		}

		for ( int r = 0; r < N; ++r ) {
			buffer.append( new String( m[r] ) ).append( '\n' );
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
