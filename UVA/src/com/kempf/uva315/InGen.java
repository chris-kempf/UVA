package com.kempf.uva315;

import java.util.Random;

public class InGen {
	private static final int CASES = 20;
	private static Random randy = new Random( System.currentTimeMillis() );

	public static void main( String[] args ) {
		for ( int i = 0; i < CASES; ++i ) {
			int N = intInRange( 2, 100 );
			System.out.println( N );

			for ( int n = 0; n < N; ++n ) {
				System.out.print( n + 1 );

				int maxE = N / 2;
				if ( maxE < 1 ) {
					maxE = 2;
				}

				int E = intInRange( 1, maxE );
				for ( int e = 0; e < E; ++e ) {
					System.out.print( " " + intInRange( 1, N ) );
				}

				System.out.println();
			}

			System.out.println( 0 );
		}

		System.out.println( 0 );
	}

	private static int intInRange( int lo, int hi ) {
		return randy.nextInt( hi - lo ) + lo;
	}

}
