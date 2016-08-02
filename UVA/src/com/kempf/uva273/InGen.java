package com.kempf.uva273;

import java.util.Random;

public class InGen {
	private static final int CASES = 20;
	private static Random randy = new Random( System.currentTimeMillis() );

	public static void main( String[] args ) {
		System.out.println( CASES );

		for ( int i = 0; i < CASES; ++i ) {
			System.out.println();

			System.out.println( 12 );
			for ( int j = 0; j < 12; ++j ) {
				System.out.println( intInRange( 0, 100 ) + " " + intInRange( 0, 100 ) + " " + intInRange( 0, 100 ) + " " + intInRange( 0, 100 ) );
			}

			int Q = intInRange( 5, 12 * 12 );
			for ( int q = 0; q < Q; ++q ) {
				System.out.println( intInRange( 1, 12 ) + " " + intInRange( 1, 12 ) );
			}

			System.out.println( "0 0" );
		}
	}

	private static int intInRange( int lo, int hi ) {
		return randy.nextInt( hi - lo + 1 ) + lo;
	}

}
