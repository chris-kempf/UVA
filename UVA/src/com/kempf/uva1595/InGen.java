package com.kempf.uva1595;

import java.util.Random;

public class InGen {
	private static final int CASES = 20;
	private static Random randy = new Random( System.currentTimeMillis() );

	public static void main( String[] args ) {
		System.out.println( CASES );

		for ( int c = 0; c < CASES; ++c ) {
			int P = randy.nextInt( 1000 ) + 10;
			System.out.println( P );

			for ( int p = 0; p < P; ++p ) {
				System.out.println( intInRange( -10000, 10000 ) + " " + intInRange( -10000, 10000 ) );
			}
		}
	}

	private static int intInRange( int lo, int hi ) {
		return randy.nextInt( hi - lo ) + lo;
	}

}
