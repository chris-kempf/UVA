package com.kempf.uva957;

import java.util.Random;

public class InGen {
	private static final int CASES = 50;
	private static final int YEARS = 10000;
	private static final int POPES = 3000;

	private static Random randy = new Random( System.currentTimeMillis() );

	public static void main( String[] args ) {
		for ( int i = 0; i < CASES; ++i ) {
			int Y = randy.nextInt( 100 ) + 1;
			System.out.println( Y );

			int popes = randy.nextInt( POPES ) + 1;
			System.out.println( popes );

			int y = 1;
			for ( int k = 0; k < popes; ++k ) {
				y += randy.nextInt( 3 );

				if ( y > YEARS ) {
					y = YEARS;
				}

				System.out.println( y );
			}

			System.out.println();
		}
	}

	private static int intInRange( int lo, int hi ) {
		return randy.nextInt( hi - lo ) + lo;
	}

}
