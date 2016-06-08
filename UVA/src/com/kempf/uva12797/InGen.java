package com.kempf.uva12797;

import java.util.Random;

public class InGen {
	private static final int CASES = 50;
	private static Random randy = new Random( System.currentTimeMillis() );

	public static void main( String[] args ) {
		//		System.out.println( CASES );

		System.out.println( 100 );
		for ( int i = 0; i < 100; ++i ) {
			for ( int j = 0; j < 100; ++j ) {
				System.out.print( 'a' );
			}

			System.out.println();
		}
	}

	private static int intInRange( int lo, int hi ) {
		return randy.nextInt( hi - lo ) + lo;
	}

}
