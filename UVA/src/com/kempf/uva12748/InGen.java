package com.kempf.uva12748;

import java.util.Random;

public class InGen {
	private static final int CASES = 500;
	private static Random randy = new Random( System.currentTimeMillis() );

	public static void main( String[] args ) {
		System.out.println( CASES );

		for ( int i = 0; i < CASES; ++i ) {
			int R = intInRange( 1, 100 );
			int Q = intInRange( 1, 10 );

			System.out.println( R + " " + Q );

			for ( int j = 0; j < R; ++j ) {
				System.out.println( ( intInRange( 1, 2001 ) - 1000 ) + " " + ( intInRange( 1, 2001 ) - 1000 ) + " " + ( intInRange( 1, 1000 ) ) );
			}

			for ( int j = 0; j < Q; ++j ) {
				System.out.println( ( intInRange( 1, 2001 ) - 1000 ) + " " + ( intInRange( 1, 2001 ) - 1000 ) );
			}
			System.out.println();
		}
	}

	private static int intInRange( int lo, int hi ) {
		return randy.nextInt( hi - lo ) + lo;
	}

}
