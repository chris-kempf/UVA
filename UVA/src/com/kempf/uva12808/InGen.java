package com.kempf.uva12808;

import java.util.Random;

public class InGen {
	private static final int CASES = 500;
	private static Random randy = new Random( System.currentTimeMillis() );

	public static void main( String[] args ) {
		System.out.println( CASES );

		for ( int i = 0; i < CASES; ++i ) {
			int V = intInRange( 1000, 20000 );
			int D = intInRange( 50, 50000 );
			int H = intInRange( 50, 100000 );
			int L = intInRange( 5000, 50000 );

			System.out.println( L + " " + D + " " + H + " " + V );
		}
	}

	private static int intInRange( int lo, int hi ) {
		return randy.nextInt( hi - lo ) + lo;
	}

}
