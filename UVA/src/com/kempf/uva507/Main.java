package com.kempf.uva507;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.StringTokenizer;

class Main {

	void solve() throws IOException {
		InputReader reader = new InputReader( System.in );
		int cases = reader.nextInt();
		int[] ratings = new int[ 20000 ];

		for ( int i = 1; i <= cases; ++i ) {
			int stops = reader.nextInt();

			for ( int j = 0; j < stops - 1; ++j ) {
				ratings[j] = reader.nextInt();
			}

			BestRoute route = kandane( ratings, stops );
			if ( route.len < 0 ) {
				System.out.println( String.format( "Route %d has no nice parts", i ) );
			} else {
				System.out.println( String.format( "The nicest part of route %d is between stops %d and %d", i, route.i, route.j ) );
			}
		}
	}

	private BestRoute kandane( int[] ints, int stops ) {
		int maxSoFar = 0;
		int maxEndingHere = 0;
		BestRoute route = new BestRoute();
		int nextRouteStart = 1;

		for ( int i = 0; i < stops - 1; i++ ) {
			maxEndingHere += ints[i];

			if ( maxEndingHere < 0 ) {
				maxEndingHere = 0;
				nextRouteStart = i + 2;
			}

			if ( maxEndingHere >= maxSoFar && maxEndingHere > 0 ) {
				int newRouteLen = i + 2 - nextRouteStart;

				if ( maxEndingHere != maxSoFar || newRouteLen > route.j - route.i ) {
					maxSoFar = maxEndingHere;
					route.i = nextRouteStart;
					route.j = i + 2;
					route.len = maxSoFar;
				}
			}
		}

		return route;
	}

	private static class BestRoute {
		private int len = -1;
		private int i;
		private int j;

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
