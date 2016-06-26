package com.kempf.algo.worldcode.sprint4.E;

import java.util.Random;

public class InGen {
	private static final int P = 5;
	private static Random randy = new Random( System.currentTimeMillis() );

	public static void main( String[] args ) {
		System.out.println( P );

		for ( int p = 0; p < P; ++p ) {
			int N = intInRange( 500, 600 );
			System.out.println( N );

			for ( int r = 0; r < 2; ++r ) {
				for ( int i = 0; i < N; ++i ) {
					System.out.print( (char) ( randy.nextInt( 26 ) + 'a' ) );
				}

				System.out.println();
			}
		}
	}

	private static int intInRange( int lo, int hi ) {
		return randy.nextInt( hi - lo + 1 ) + lo;
	}

}
