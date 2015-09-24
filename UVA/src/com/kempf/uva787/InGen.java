package com.kempf.uva787;

import java.util.Random;

public class InGen {
	private static final int CASES = 200;
	private static Random randy = new Random( System.currentTimeMillis() );

	public static void main( String[] args ) {
		for ( int i = 0; i < CASES; ++i ) {
			int sz = randy.nextInt( 100 ) + 1;

			for ( int j = 0; j < sz; ++j ) {
				System.out.print( randy.nextInt( 200000 ) - 100000 + " " );
			}

			System.out.println( -999999 );
		}
	}

	private static int intInRange( int lo, int hi ) {
		return randy.nextInt( hi - lo ) + lo;
	}

}
