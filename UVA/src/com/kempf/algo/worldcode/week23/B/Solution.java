package com.kempf.algo.worldcode.week23.B;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.StringTokenizer;

public class Solution {
	private static final double EPS = 1e-7;

	void solve() throws IOException {
		InputReader reader = new InputReader( System.in );
		int N = reader.nextInt();
		char[][] grid = new char[ N ][];

		for ( int n = 0; n < N; ++n ) {
			grid[n] = reader.next().toCharArray();
		}

		int maxRadius = 0;
		for ( int r = 0; r < N; ++r ) {
			for ( int c = 0; c < N; ++c ) {
				if ( grid[r][c] == '.' ) {
					boolean light = true;
					double x = r + 0.5;
					double y = c + 0.5;
					int rad = 1;

					while ( light ) {
						boolean haveLightHouseWithRad = true;
						double r2 = rad;

						if ( r - rad >= 0 && r + rad < N && c - rad >= 0 && c + rad < N ) {
							for ( int lr = r - rad; lr <= r + rad && haveLightHouseWithRad; ++lr ) {
								for ( int lc = c - rad; lc <= c + rad; ++lc ) {
									double delx = x - ( lr + 0.5 );
									double dely = y - ( lc + 0.5 );
									double d = Math.sqrt( delx * delx + dely * dely );

									if ( ( d < r2 || Math.abs( d - r2 ) < EPS ) && grid[lr][lc] == '*' ) {
										haveLightHouseWithRad = false;
										break;
									}
								}
							}
						} else {
							haveLightHouseWithRad = false;
						}

						if ( haveLightHouseWithRad ) {
							if ( rad > maxRadius ) {
								maxRadius = rad;
							}
						}

						light = haveLightHouseWithRad;
						++rad;
					}
				}
			}
		}

		System.out.println( maxRadius );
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
