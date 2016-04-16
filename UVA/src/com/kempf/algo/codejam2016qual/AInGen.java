package com.kempf.algo.codejam2016qual;

import java.util.Random;

public class AInGen {
	private static final int CASES = 101;
	private static Random randy = new Random( System.currentTimeMillis() );

	public static void main( String[] args ) {
		System.out.println( CASES );

		for ( int i = 0; i < CASES; ++i ) {
			System.out.println( intInRange( 100000, 1000000 ) );
		}
		
		System.out.println( 1000000 );
	}

	private static int intInRange( int lo, int hi ) {
		return randy.nextInt( hi - lo ) + lo;
	}

}
