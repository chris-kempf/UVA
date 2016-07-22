package com.kempf.uva413;

import java.util.Random;

public class InGen {
	private static final int CASES = 200;
	private static Random randy = new Random( System.currentTimeMillis() );

	public static void main( String[] args ) {
		for ( int i = 0; i < CASES; ++i ) {
			int len = intInRange( 10, 30 );

			for ( int j = 0; j < len; ++j ) {
				if ( j > 0 ) {
					System.out.print( " " );
				}
				System.out.print( intInRange( 1, 50 ) );
			}

			System.out.println( " 0" );
		}
	}

	private static int intInRange( int lo, int hi ) {
		return randy.nextInt( hi - lo + 1 ) + lo;
	}

}
