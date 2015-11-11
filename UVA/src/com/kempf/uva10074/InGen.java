package com.kempf.uva10074;

import java.util.Random;

public class InGen {
	private static final int CASES = 20;
	private static Random randy = new Random( System.currentTimeMillis() );

	public static void main( String[] args ) {
		for ( int i = 0; i < CASES; ++i ) {
			int M = intInRange( 6, 100 );
			int N = intInRange( 6, 100 );

			System.out.println( M + " " + N );

			for ( int m = 0; m < M; ++m ) {
				for ( int n = 0; n < N; ++n ) {
					System.out.print( randy.nextInt( 2 ) + " " );
				}

				System.out.println();
			}
		}
	}

	private static int intInRange( int lo, int hi ) {
		return randy.nextInt( hi - lo ) + lo;
	}

}
