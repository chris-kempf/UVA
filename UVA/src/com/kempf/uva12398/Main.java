package com.kempf.uva12398;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.StringTokenizer;

class Main {
	private static int[] dr = new int[] { -1, 0, 1, 0 };
	private static int[] dc = new int[] { 0, -1, 0, 1 };

	void solve() throws IOException {
		InputReader reader = new InputReader( System.in );
		String clicks;
		int caseid = 1;

		while ( ( clicks = reader.readln() ) != null ) {
			byte[][] grid = new byte[ 3 ][ 3 ];

			for ( char ch : clicks.trim().toCharArray() ) {
				int idx = ch - 'a';
				int r = idx / 3;
				int c = idx % 3;

				++grid[r][c];
				if ( grid[r][c] == 10 ) {
					grid[r][c] = 0;
				}
				for ( int delidx = 0; delidx < dr.length; ++delidx ) {
					int nr = r + dr[delidx];
					int nc = c + dc[delidx];

					if ( nr >= 0 && nr < 3 && nc >= 0 && nc < 3 ) {
						++grid[nr][nc];
						if ( grid[nr][nc] == 10 ) {
							grid[nr][nc] = 0;
						}
					}
				}
			}

			System.out.println( String.format( "Case #%d:", caseid++ ) );
			System.out.println( String.format( "%d %d %d", grid[0][0], grid[0][1], grid[0][2] ) );
			System.out.println( String.format( "%d %d %d", grid[1][0], grid[1][1], grid[1][2] ) );
			System.out.println( String.format( "%d %d %d", grid[2][0], grid[2][1], grid[2][2] ) );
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

	public static void main( String args[] ) {
		Main solver = new Main();

		try {
			solver.solve();
		} catch ( Throwable t ) {
			t.printStackTrace();
		}
	}

}
