package com.kempf.algo.worldcode.dojo.gridsearch;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.StringTokenizer;

public class Solution {
	private StringBuilder buffer = new StringBuilder( 16384 );

	void solve() throws IOException {
		InputReader reader = new InputReader( System.in );
		int cases = reader.nextInt();
		for ( int t = 0; t < cases; ++t ) {
			int R = reader.nextInt();
			int C = reader.nextInt();
			String[] grid = new String[ R ];

			for ( int r = 0; r < R; ++r ) {
				grid[r] = reader.next();
			}

			int rp = reader.nextInt();
			int rc = reader.nextInt();
			String[] pat = new String[ rp ];
			for ( int r = 0; r < rp; ++r ) {
				pat[r] = reader.next();
			}

			boolean found = false;
			for ( int r = 0; r < R && !found; ++r ) {
				int idx = 0;

				while ( idx != -1 ) {
					idx = grid[r].indexOf( pat[0], idx );

					if ( idx != -1 ) {
						boolean foundIt = true;

						for ( int pidx = 1; pidx < rp; ++pidx ) {
							if ( r + pidx == R || grid[r + pidx].indexOf( pat[pidx], idx ) != idx ) {
								foundIt = false;
								break;
							}
						}

						if ( foundIt ) {
							found = true;
						}
						++idx;
					}
				}
			}

			System.out.println( found ? "YES" : "NO" );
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
