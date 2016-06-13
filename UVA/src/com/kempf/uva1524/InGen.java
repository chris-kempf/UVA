package com.kempf.uva1524;

import java.util.Random;

public class InGen {
	private static final int CASES = 500;
	private static Random randy = new Random( System.currentTimeMillis() );

	public static void main( String[] args ) {
		for ( int i = 0; i < CASES; ++i ) {
			int deg = intInRange( 2, 100 );
			System.out.println( deg );

			for ( int j = 0; j <= deg; ++j ) {
				if ( j > 0 ) {
					System.out.print( ' ' );
				}

				System.out.print( nextDouble( 10 ) );
			}

			System.out.println();
			double start = nextDouble( 2 );
			double end = nextDouble( 10 );
			while ( start > end ) {
				end = nextDouble( 10 );
			}

			System.out.println( start + " " + end );
		}

		System.out.println( 0 );
	}

	private static double nextDouble( int top ) {
		return randy.nextDouble();
	}

	private static int intInRange( int lo, int hi ) {
		return randy.nextInt( hi - lo ) + lo;
	}

}
