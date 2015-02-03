package com.kempf.uva111;

import java.io.IOException;
import java.util.HashMap;
import java.util.Map;
import java.util.StringTokenizer;

class Main {

	void solve() {
		int numEvents = readInt();
		int[] correctRawOrder = readInts( numEvents );
		Map<Integer, Integer> eventToIndex = getEventToIndex( correctRawOrder );

		while ( true ) {
			int[] studentOrder = readInts( numEvents );

			if ( studentOrder.length == 0 ) {
				return;
			}

			int[] corrected = mapStudentOrderToCorrectOrder( studentOrder, eventToIndex );
			int[] longest = new int[ numEvents ];
			longest[0] = 1;

			int longestCorrectStretch = 1;
			for ( int i = 1; i < corrected.length; ++i ) {
				int longestCorrectStretchIncludingI = 1;
				int cur = corrected[i];

				for ( int j = 0; j < i; ++j ) {
					if ( cur > corrected[j] ) {
						int possibleLongestRun = longest[j] + 1;

						if ( possibleLongestRun > longestCorrectStretchIncludingI ) {
							longestCorrectStretchIncludingI = possibleLongestRun;
						}
					}
				}

				if ( longestCorrectStretchIncludingI > longestCorrectStretch ) {
					longestCorrectStretch = longestCorrectStretchIncludingI;
				}
				longest[i] = longestCorrectStretchIncludingI;
			}

			System.out.println( longestCorrectStretch );
		}
	}

	private int[] mapStudentOrderToCorrectOrder( int[] student, Map<Integer, Integer> correct ) {
		int[] corrected = new int[ student.length ];

		for ( int i = 0; i < student.length; ++i ) {
			corrected[student[i] - 1] = correct.get( i );
		}

		return corrected;
	}

	private Map<Integer, Integer> getEventToIndex( int[] order ) {
		Map<Integer, Integer> eventToIndex = new HashMap<Integer, Integer>( order.length );

		for ( int i = 0; i < order.length; ++i ) {
			eventToIndex.put( i, order[i] - 1 );
		}

		return eventToIndex;
	}

	protected int[] readInts( int num ) {
		int[] ints = new int[ num ];

		String input = Main.readln( 1024 );
		if ( input == null || input.trim().isEmpty() ) {
			return new int[ 0 ];
		}

		StringTokenizer data = new StringTokenizer( input );
		for ( int i = 0; i < ints.length; ++i ) {
			ints[i] = Integer.parseInt( data.nextToken() );
		}

		return ints;
	}

	protected int readInt() {
		String input = Main.readln( 32 );
		StringTokenizer data = new StringTokenizer( input );
		return Integer.parseInt( data.nextToken() );
	}

	static String readln( int maxLg ) {
		byte lin[] = new byte[ maxLg ];
		int lg = 0, car = -1;

		try {
			while ( lg < maxLg ) {
				car = System.in.read();
				if ( ( car < 0 ) || ( car == '\n' ) )
					break;
				lin[lg++] += car;
			}
		} catch ( IOException e ) {
			return ( null );
		}

		if ( ( car < 0 ) && ( lg == 0 ) )
			return ( null );
		return ( new String( lin, 0, lg ) );
	}

	public static void main( String args[] ) {
		Main myWork = new Main();
		myWork.solve();
	}

}
