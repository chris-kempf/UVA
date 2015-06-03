package com.kempf.uva10660;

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
			int[][] areas = new int[ 5 ][ 5 ];
			int areaRecords = reader.nextInt();

			for ( int j = 0; j < areaRecords; ++j ) {
				areas[reader.nextInt()][reader.nextInt()] = reader.nextInt();
			}

			solve( areas );
		}
	}

	private void solve( int[][] areas ) {
		int bestMinDists = Integer.MAX_VALUE;
		int[] embassies = new int[ 0 ];

		for ( int a = 0; a < 25; ++a ) {
			for ( int b = a + 1; b < 25; ++b ) {
				for ( int c = b + 1; c < 25; ++c ) {
					for ( int d = c + 1; d < 25; ++d ) {
						for ( int e = d + 1; e < 25; ++e ) {
							int[] possibleEmbassyLocations = new int[] { a, b, c, d, e };
							int curCost = bestCost( areas, possibleEmbassyLocations );

							if ( curCost < bestMinDists ) {
								bestMinDists = curCost;
								embassies = possibleEmbassyLocations;
							}
						}
					}
				}
			}
		}

		StringBuilder buffer = new StringBuilder( 64 );
		for ( int i = 0; i < embassies.length; ++i ) {
			buffer.append( embassies[i] );

			if ( i < embassies.length - 1 ) {
				buffer.append( ' ' );
			}
		}

		System.out.println( buffer );
	}

	private int bestCost( int[][] areas, int[] embassies ) {
		int[][] dists = new int[ 5 ][ 25 ];

		for ( int i = 0; i < embassies.length; ++i ) {
			int embR = embassies[i] / 5;
			int embC = embassies[i] % 5;

			for ( int r = 0; r < 5; ++r ) {
				for ( int c = 0; c < 5; ++c ) {
					dists[i][r * 5 + c] = areas[r][c] * dist( embR, embC, r, c );
				}
			}
		}

		int dist = 0;
		for ( int area = 0; area < 25; ++area ) {
			int min = Integer.MAX_VALUE;

			for ( int c = 0; c < 5; ++c ) {
				if ( dists[c][area] < min ) {
					min = dists[c][area];
				}
			}

			dist += min;
		}

		return dist;
	}

	private int dist( int r, int c, int dr, int dc ) {
		return Math.abs( r - dr ) + Math.abs( c - dc );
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
