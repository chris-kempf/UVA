package com.kempf.uva10920;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.Arrays;
import java.util.StringTokenizer;

class Main {

	private static long[] circles;

	static {
		circles = new long[ 50000 ];

		for ( long i = 1; i < 100000; i += 2 ) {
			circles[(int) ( i / 2 )] = i * i;
		}
	}

	void solve() throws IOException {
		String input;
		StringTokenizer data;

		while ( ( input = Main.readln() ) != null ) {
			data = new StringTokenizer( input );
			int sz = Integer.parseInt( data.nextToken() );
			long p = Long.parseLong( data.nextToken() );

			if ( sz == 0 && p == 0 ) {
				break;
			}

			int idx = Arrays.binarySearch( circles, p );
			int ring = idx < 0 ? -idx - 1 : idx;
			solveForCoords( sz, p, ring );
		}
	}

	private void solveForCoords( int sz, long p, int ring ) {
		if ( p == 0 ) {
			int mid = sz / 2 + 1;
			System.out.println( new Coord( mid, mid ) );
			return;
		}

		long highVal = circles[ring];
		long curVal = highVal;

		int ringSize = ring * 2 + 1;
		int ringLevelDelta = ringSize - 1;

		for ( RingType ringType : RingType.values() ) {
			if ( p <= curVal && p >= curVal - ringLevelDelta ) {
				System.out.println( calcCoords( p, ringType, sz, curVal, ring, ringLevelDelta ) );
				return;
			} else {
				curVal -= ringLevelDelta;
			}
		}
	}

	private Coord calcCoords( long p, RingType type, int sz, long curVal, int ring, int ringLevelDelta ) {
		int mid = sz / 2 + 1;

		if ( p == 1 ) {
			return new Coord( mid, mid );
		}

		switch ( type ) {
			case Right :
				return new Coord( mid - ring + p - curVal + ringLevelDelta, mid + ring );
			case Bottom :
				if ( curVal - ringLevelDelta == p ) {
					return new Coord( mid - ring, mid - ring );
				} else {
					return new Coord( mid - ring, mid - ring + p - curVal + ringLevelDelta );
				}
			case Left :
				return new Coord( mid - ring + curVal - p, mid - ring );
			case Top :
				return new Coord( mid + ring, mid - ring + curVal - p );
		}

		return null;
	}

	private static class Coord {
		private long line;
		private long column;

		public Coord( long line, long column ) {
			this.line = line;
			this.column = column;
		}

		@Override
		public String toString() {
			return "Line = " + line + ", column = " + column + ".";
		}

	}

	private static enum RingType {
		Right, Bottom, Left, Top
	}

	private static BufferedReader br = new BufferedReader( new InputStreamReader( System.in ), 65536 );

	static String readln() throws IOException {
		return br.readLine();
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
