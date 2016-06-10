package com.kempf.uva1597;

import java.util.Random;

public class InGen {
	private static final int CASES = 20;
	private static StringBuilder buf = new StringBuilder( 32 );
	private static Random randy = new Random( System.currentTimeMillis() );

	public static void main( String[] args ) {
		System.out.println( 5 );

		for ( int i = 0; i < 5; ++i ) {
			for ( int k = 0; k < 10; ++k ) {
				for ( int m = 0; m < 80; ++m ) {
					int next = randy.nextInt( 128 );
					if ( next < 32 ) {
						continue;
					}

					System.out.print( (char) next );
				}

				System.out.println();
			}

			System.out.println( "**********" );
		}
	}

	private static int intInRange( int lo, int hi ) {
		return randy.nextInt( hi - lo ) + lo;
	}

}
