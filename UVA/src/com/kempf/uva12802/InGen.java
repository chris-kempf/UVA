package com.kempf.uva12802;

import java.util.Random;

public class InGen {
	private static final int CASES = 50;
	private static Random randy = new Random( System.currentTimeMillis() );

	public static void main( String[] args ) {
		for ( int i = 0; i < 10000; ++i ) {
			System.out.println( randy.nextInt( 1000000 ) + 1 );
		}
	}

	private static int intInRange( int lo, int hi ) {
		return randy.nextInt( hi - lo ) + lo;
	}

}
