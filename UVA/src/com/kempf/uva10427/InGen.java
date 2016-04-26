package com.kempf.uva10427;

import java.util.Random;

public class InGen {
	private static final int CASES = 500;
	private static Random randy = new Random( System.currentTimeMillis() );

	public static void main( String[] args ) {
		for ( int i = 0; i < CASES; ++i ) {
			System.out.println( intInRange( 1, 100000000 ) );
		}
	}

	private static int intInRange( int lo, int hi ) {
		return randy.nextInt( hi - lo ) + lo;
	}

}
