package com.kempf.uva222;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.StringTokenizer;

class Main {
	private double tripCost;

	void solve() throws IOException {
		InputReader reader = new InputReader( System.in );
		double dist;
		int caseId = 1;

		while ( ( dist = reader.nextDouble() ) > 0.0 ) {
			double tankCap = reader.nextDouble();
			double mpg = reader.nextDouble();
			double cost = reader.nextDouble();
			int numStations = reader.nextInt();

			Station[] stations = new Station[ numStations + 1 ];
			for ( int i = 0; i < numStations; ++i ) {
				stations[i] = new Station( reader );
			}

			stations[numStations] = new Station( dist, 0 );
			travel( caseId, tankCap, mpg, cost, stations );
			++caseId;
		}
	}

	private void travel( int caseId, double tankCap, double mpg, double cost, Station[] stations ) {
		tripCost = Double.MAX_VALUE;
		backtrack( tankCap, tankCap, mpg, cost, stations, 0, 0.0 );

		System.out.println( String.format( "Data Set #%d", caseId ) );
		System.out.println( String.format( "minimum cost = $%.2f", tripCost ) );
	}

	private void backtrack( double tankCapacity, double gallonsLeft, double mpg, double cost, Station[] stations, int stationIdx, double traveled ) {
		if ( stationIdx == stations.length - 1 ) {
			if ( cost < tripCost ) {
				tripCost = cost;
			}
		} else {
			Station curStation = stations[stationIdx];
			double distTraveledBetweenStations = curStation.distFromOrigin - traveled;
			double gallonsUsed = distTraveledBetweenStations / mpg;
			double curLeft = gallonsLeft - gallonsUsed;
			Station next = stations[stationIdx + 1];
			double distToNext = next.distFromOrigin - curStation.distFromOrigin;

			if ( distToNext / mpg > curLeft ) {
				double gasNeeded = tankCapacity - curLeft;
				double stationCost = Math.round( curStation.costPerGallon * gasNeeded + 200.00 ) / 100.0;
				backtrack( tankCapacity, tankCapacity, mpg, cost + stationCost, stations, stationIdx + 1, curStation.distFromOrigin );
			} else if ( curLeft < tankCapacity / 2.0 ) {
				double gasNeeded = tankCapacity - curLeft;
				double stationCost = Math.round( curStation.costPerGallon * gasNeeded + 200.00 ) / 100.0;
				//fill
				backtrack( tankCapacity, tankCapacity, mpg, cost + stationCost, stations, stationIdx + 1, curStation.distFromOrigin );

				//don't fill;
				backtrack( tankCapacity, curLeft, mpg, cost, stations, stationIdx + 1, curStation.distFromOrigin );
			} else {
				backtrack( tankCapacity, curLeft, mpg, cost, stations, stationIdx + 1, curStation.distFromOrigin );
			}
		}
	}

	private static class Station {
		private double distFromOrigin;
		private double costPerGallon;

		public Station( InputReader reader ) {
			this( reader.nextDouble(), reader.nextDouble() );
		}

		public Station( double distFromOrigin, double costPerGallon ) {
			this.distFromOrigin = distFromOrigin;
			this.costPerGallon = costPerGallon;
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

		public double nextDouble() {
			String next = next();

			if ( next == null ) {
				return -1;
			}

			return Double.parseDouble( next );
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
