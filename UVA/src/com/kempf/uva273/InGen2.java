package com.kempf.uva273;

import java.util.Random;

public class InGen2 {
	private static final int CASES = 20;
	private static Random randy = new Random( System.currentTimeMillis() );

	public static void main( String[] args ) {
		System.out.println( CASES );

		for ( int i = 0; i < CASES; ++i ) {
			System.out.println();

			int segs = 5;
			System.out.println( segs );
			for ( int j = 0; j < segs; ++j ) {
				System.out.println( intInRange( 0, 10 ) + " " + intInRange( 0, 10 ) + " " + intInRange( 0, 10 ) + " " + intInRange( 0, 10 ) );
			}

			int Q = intInRange( 5, segs * segs );
			for ( int q = 0; q < Q; ++q ) {
				System.out.println( intInRange( 1, segs ) + " " + intInRange( 1, segs ) );
			}

			System.out.println( "0 0" );
		}
	}

	private static int intInRange( int lo, int hi ) {
		return randy.nextInt( hi - lo + 1 ) + lo;
	}

}
