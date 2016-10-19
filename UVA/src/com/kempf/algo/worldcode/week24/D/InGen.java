package com.kempf.algo.worldcode.week24.D;

import java.util.Random;

public class InGen {
	private static final int CASES = 20;
	private static Random randy = new Random( System.currentTimeMillis() );

	public static void main( String[] args ) {
		int n = 70;
		int m = 4000;
		System.out.println( n + " " + m );

		for ( int i = 0; i < n; ++i ) {
			System.out.print( intInRange( 1, 1000000 ) + " " );
		}
	}

	private static int intInRange( int lo, int hi ) {
		return randy.nextInt( hi - lo + 1 ) + lo;
	}

}
