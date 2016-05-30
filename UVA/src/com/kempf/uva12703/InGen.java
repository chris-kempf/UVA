package com.kempf.uva12703;

import java.util.Random;

public class InGen {
	private static final int CASES = 100;
	private static Random randy = new Random( System.currentTimeMillis() );

	public static void main( String[] args ) {
		System.out.println( CASES );
		for ( int i = 0; i < CASES; ++i ) {
			System.out.println( intInRange( 2, 40 ) + " " + intInRange( 2, 1000 ) + " " + intInRange( 2, 1000 ) );
		}
	}

	private static int intInRange( int lo, int hi ) {
		return randy.nextInt( hi - lo ) + lo;
	}

}
