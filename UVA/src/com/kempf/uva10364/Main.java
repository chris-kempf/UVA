package com.kempf.uva10364;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.StringTokenizer;

class Main {
	private StringBuilder buffer = new StringBuilder( 16384 );

	void solve() throws IOException {
		InputReader reader = new InputReader( System.in );
		int cases = reader.nextInt();

		for ( int a = 0; a < cases; ++a ) {
			int sticks = reader.nextInt();
			int[] lens = new int[ sticks ];
			int totalLen = 0;

			for ( int s = 0; s < sticks; ++s ) {
				lens[s] = reader.nextInt();
				totalLen += lens[s];
			}

			if ( totalLen % 4 != 0 ) {
				buffer.append( "no" ).append( '\n' );
			} else {
				boolean[][] knapsack = new boolean[ lens.length + 1 ][ totalLen + 1 ];
				for ( int i = 0; i <= lens.length; ++i ) {
					knapsack[i][0] = true;
				}

				for ( int i = 1; i <= lens.length; ++i ) {
					for ( int j = 1; j <= totalLen; ++j ) {
						if ( knapsack[i - 1][j] ) {
							knapsack[i][j] = true;
						} else if ( j - lens[i - 1] >= 0 ) {
							knapsack[i][j] = knapsack[i - 1][j - lens[i - 1]];
						}
					}
				}

				int sideLen = totalLen / 4;
				boolean square = knapsack[sticks][sideLen] && knapsack[sticks][sideLen * 2] && knapsack[sticks][sideLen * 3]
						&& knapsack[sticks][sideLen * 4];

				buffer.append( square ? "yes" : "no" ).append( '\n' );
			}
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
		new Main().solve();
	}

}
