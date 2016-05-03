package com.kempf.uva10285;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.StringTokenizer;

class Main {
	private static final int[] dr = new int[] { -1, 0, 1, 0 };
	private static final int[] dc = new int[] { 0, -1, 0, 1 };
	private StringBuilder buffer = new StringBuilder( 16384 );
	private int rows;
	private int cols;
	private int run;
	private boolean[][] seen;
	private int[][] hill;

	void solve() throws IOException {
		InputReader reader = new InputReader( System.in );
		int cases = reader.nextInt();

		for ( int i = 1; i <= cases; ++i ) {
			String name = reader.next();
			rows = reader.nextInt();
			cols = reader.nextInt();

			hill = new int[ rows ][ cols ];
			for ( int r = 0; r < rows; ++r ) {
				for ( int c = 0; c < cols; ++c ) {
					hill[r][c] = reader.nextInt();
				}
			}

			buffer.append( name ).append( ": " ).append( longestRun() ).append( '\n' );
		}

		System.out.print( buffer );
	}

	private int longestRun() {
		int max = 1;

		for ( int r = 0; r < rows; ++r ) {
			for ( int c = 0; c < cols; ++c ) {
				run = 1;
				seen = new boolean[ rows ][ cols ];
				dfs( r, c, 1 );

				if ( run > max ) {
					max = run;
				}
			}
		}

		return max;
	}

	private void dfs( int r, int c, int len ) {
		if ( len > run ) {
			run = len;
		}

		seen[r][c] = true;

		for ( int del = 0; del < dr.length; ++del ) {
			int nr = r + dr[del];
			int nc = c + dc[del];

			if ( nr >= 0 && nr < rows && nc >= 0 && nc < cols && !seen[nr][nc] ) {
				if ( hill[nr][nc] < hill[r][c] ) {
					dfs( nr, nc, len + 1 );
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

	static class FastIntInputReader {
		private BufferedReader reader;
		private int idx;
		private String next;
		private int len;

		public FastIntInputReader( InputStream stream ) {
			reader = new BufferedReader( new InputStreamReader( stream ) );
		}

		public void next() throws IOException {
			next = reader.readLine().trim();
			idx = 0;
			len = next.length();
		}

		public int nextInt() throws IOException {
			if ( next == null || idx >= len ) {
				next();
			}

			while ( idx < len && next.charAt( idx ) == ' ' ) {
				++idx;
			}

			int num = 0;
			char ch;
			boolean neg = false;
			while ( idx < len && ( ch = next.charAt( idx ) ) != ' ' ) {
				if ( ch == '-' ) {
					neg = true;
				} else {
					num *= 10;
					num += ch - 48;
				}

				++idx;
			}

			return neg ? -num : num;
		}
	}

	public static void main( String args[] ) throws IOException {
		new Main().solve();
	}

}
