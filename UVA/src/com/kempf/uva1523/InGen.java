package com.kempf.uva1523;

import java.util.Random;

public class InGen {
	private static final int CASES = 500;
	private static Random randy = new Random( System.currentTimeMillis() );

	public static void main( String[] args ) {
		for ( int i = 0; i < CASES; ++i ) {
			for ( int j = 0; j < 8; ++j ) {
				if ( j > 0 ) {
					System.out.print( ' ' );
				}
				System.out.print( intInRange( 1, 3000 ) );
			}

			System.out.println();
		}
		System.out.println( "0 0 0 0 0 0 0 0" );
	}

	private static int intInRange( int lo, int hi ) {
		return randy.nextInt( hi - lo + 1 ) + lo;
	}

}
