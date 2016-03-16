package com.kempf.uva10170;

import java.util.Random;

public class InGen {
	private static final int CASES = 20;
	private static Random randy = new Random( System.currentTimeMillis() );

	public static void main( String[] args ) {
		for ( int i = 0; i < CASES; ++i ) {
			System.out.println( intInRange( 1, 10000 ) + " " + intInRange( 4, Integer.MAX_VALUE - 20 ) );
		}

		System.out.println( "-1" );
	}

	private static int intInRange( int lo, int hi ) {
		return randy.nextInt( hi - lo ) + lo;
	}

}
