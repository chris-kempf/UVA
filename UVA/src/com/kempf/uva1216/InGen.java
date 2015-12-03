package com.kempf.uva1216;

import java.util.Random;

public class InGen {
	private static final int CASES = 10;
	private static Random randy = new Random( System.currentTimeMillis() );

	public static void main( String[] args ) {
		System.out.println( CASES );

		for ( int i = 0; i < CASES; ++i ) {
			int zappers = intInRange( 10, 1000 );
			int sensors = intInRange( 1, zappers );

			System.out.println( sensors );
			for ( int j = 0; j < zappers; ++j ) {
				System.out.println( intInRange( 0, 100000 ) + " " + intInRange( 0, 100000 ) );
			}

			System.out.println( -1 );
		}
	}

	private static int intInRange( int lo, int hi ) {
		return randy.nextInt( hi - lo ) + lo;
	}

}
