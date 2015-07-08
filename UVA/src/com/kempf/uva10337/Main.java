package com.kempf.uva10337;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.Arrays;
import java.util.StringTokenizer;

class Main {

	void solve() throws IOException {
		InputReader reader = new InputReader( System.in );
		int cases = reader.nextInt();

		for ( int i = 0; i < cases; ++i ) {
			int dist = reader.nextInt();
			int N = dist / 100;

			int[][] winds = new int[ 10 ][ N ];
			for ( int r = 9; r >= 0; --r ) {
				for ( int c = 0; c < N; ++c ) {
					winds[r][c] = reader.nextInt();
				}
			}

			fly( dist, N, winds );
		}
	}

	private void fly( int dist, int N, int[][] winds ) {
		int[][] fuelNeeds = new int[ 10 ][ N ];
		for ( int i = 0; i < 10; ++i ) {
			Arrays.fill( fuelNeeds[i], Integer.MAX_VALUE );
		}

		fuelNeeds[1][1] = fuelForLeg( winds, 0, 0, LegType.Rise );

		for ( int x = 1; x < N - 1; ++x ) {
			int nextX = x + 1;

			for ( int y = 1; y < 10; ++y ) {
				if ( fuelNeeds[y][x] == Integer.MAX_VALUE ) {
					continue;
				}

				for ( LegType leg : LegType.values() ) {
					int nextY = leg.delY + y;

					if ( nextY > 0 && nextY < 10 ) {
						int fuelToHere = fuelNeeds[y][x] + fuelForLeg( winds, x, y, leg );

						if ( fuelToHere < fuelNeeds[nextY][nextX] ) {
							fuelNeeds[nextY][nextX] = fuelToHere;
						}
					}
				}
			}
		}

		System.out.println( fuelNeeds[1][N - 1] + fuelForLeg( winds, N - 1, 1, LegType.Sink ) );
		System.out.println();
	}

	private int fuelForLeg( int[][] winds, int mileIdx, int heightIdx, LegType legType ) {
		return legType.getGallonsOfFuel() - winds[heightIdx][mileIdx];
	}

	private static enum LegType {
		Rise(
				60,
				1 ),
		Coast(
				30,
				0 ),
		Sink(
				20,
				-1 );

		public int getGallonsOfFuel() {
			return gallonsOfFuel;
		}

		private int gallonsOfFuel;
		private int delY;

		private LegType( int gallonsOfFuel, int delY ) {
			this.gallonsOfFuel = gallonsOfFuel;
			this.delY = delY;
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

	public static void main( String args[] ) {
		Main solver = new Main();

		try {
			solver.solve();
		} catch ( Throwable t ) {
			t.printStackTrace();
		}
	}

}
