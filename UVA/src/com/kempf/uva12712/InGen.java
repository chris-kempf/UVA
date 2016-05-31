package com.kempf.uva12712;

import java.util.Random;

public class InGen {
	private static final int CASES = 1000;
	private static Random randy = new Random( System.currentTimeMillis() );

	public static void main( String[] args ) {
		System.out.println( CASES );

		for ( int i = 0; i < CASES; ++i ) {
			int r = intInRange( 1, 100 );
			int buttons = r * r;
			int max = intInRange( 1, buttons );
			int min = intInRange( 1, max );
			System.out.println( r + " " + min + " " + max );
		}
	}

	private static int intInRange( int lo, int hi ) {
		return randy.nextInt( hi - lo + 1 ) + lo;
	}

}
