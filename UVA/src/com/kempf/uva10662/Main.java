package com.kempf.uva10662;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.StringTokenizer;

class Main {

	void solve() throws IOException {
		InputReader reader = new InputReader( System.in );
		int travel;
		int rest;
		int hotel;
		List<Honeymoon> honeymoons = new ArrayList<Honeymoon>( 8000 );

		while ( ( travel = reader.nextInt() ) != -1 ) {
			rest = reader.nextInt();
			hotel = reader.nextInt();

			int[][] travelRest = getGrid( travel, rest + 1, reader );
			int[][] restHotel = getGrid( rest, hotel + 1, reader );
			int[][] hotelTravel = getGrid( hotel, travel + 1, reader );
			honeymoons.clear();

			for ( int t = 0; t < travel; ++t ) {
				for ( int r = 0; r < rest; ++r ) {
					for ( int h = 0; h < hotel; ++h ) {
						int cost = travelRest[t][0] + restHotel[r][0] + hotelTravel[h][0];

						if ( travelRest[t][r + 1] == 0 && restHotel[r][h + 1] == 0 && hotelTravel[h][t + 1] == 0 ) {
							honeymoons.add( new Honeymoon( t, r, h, cost ) );
						}
					}
				}
			}

			Collections.sort( honeymoons );

			if ( honeymoons.isEmpty() ) {
				System.out.println( "Don't get married!" );
			} else {
				System.out.println( honeymoons.get( 0 ) );
			}
		}
	}

	private int[][] getGrid( int numRecords, int numColumns, InputReader reader ) {
		int[][] grid = new int[ numRecords ][ numColumns ];

		for ( int i = 0; i < numRecords; ++i ) {
			for ( int j = 0; j < numColumns; ++j ) {
				grid[i][j] = reader.nextInt();
			}
		}

		return grid;
	}

	private static class Honeymoon implements Comparable<Honeymoon> {
		private int travelId;
		private int restId;
		private int hotelId;
		private int cost;

		public Honeymoon( int travelId, int restId, int hotelId, int cost ) {
			this.travelId = travelId;
			this.restId = restId;
			this.hotelId = hotelId;
			this.cost = cost;
		}

		@Override
		public String toString() {
			StringBuilder buffer = new StringBuilder( 10 );
			buffer.append( travelId ).append( ' ' ).append( restId ).append( ' ' ).append( hotelId ).append( ':' ).append( cost );
			return buffer.toString();
		}

		@Override
		public int compareTo( Honeymoon o ) {
			return cost - o.cost;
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
