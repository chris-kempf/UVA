package com.kempf.uva10908;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.StringTokenizer;

class Main {

	void solve() throws IOException {
		InputReader reader = new InputReader( System.in );
		int cases = reader.nextInt();

		for ( int i = 0; i < cases; ++i ) {
			int m = reader.nextInt();
			int n = reader.nextInt();
			int q = reader.nextInt();

			System.out.println( String.format( "%d %d %d", m, n, q ) );
			char[][] grid = new char[ m ][];
			for ( int j = 0; j < m; ++j ) {
				grid[j] = reader.next().toCharArray();
			}

			for ( int j = 0; j < q; ++j ) {
				int r = reader.nextInt();
				int c = reader.nextInt();
				char targ = grid[r][c];
				int maxSide = 1;

				for ( int k = 1;; ++k ) {
					int ulr = r - k;
					int ulc = c - k;

					if ( ulr < 0 || ulc < 0 ) {
						break;
					}

					int lrr = r + k;
					int lrc = c + k;
					if ( lrr >= m || lrc >= n ) {
						break;
					}

					boolean allMatch = true;
					for ( int nr = ulr; nr <= lrr; ++nr ) {
						if ( grid[nr][ulc] != targ || grid[nr][lrc] != targ ) {
							allMatch = false;
							break;
						}
					}

					for ( int nc = ulc; nc <= lrc; ++nc ) {
						if ( grid[ulr][nc] != targ || grid[lrr][nc] != targ ) {
							allMatch = false;
							break;
						}
					}

					if ( allMatch ) {
						maxSide = k * 2 + 1;
					} else {
						break;
					}
				}

				System.out.println( maxSide );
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

	public static void main( String args[] ) {
		Main solver = new Main();

		try {
			solver.solve();
		} catch ( Throwable t ) {
			t.printStackTrace();
		}
	}

}
