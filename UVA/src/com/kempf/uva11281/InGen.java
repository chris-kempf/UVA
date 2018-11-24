package com.kempf.uva11281;

import java.util.Random;

/**
 * @author anacharsis
 * @since Jun 21, 2016
 */

public class InGen {
	private static final int CASES = 50;
	private static Random r = new Random( System.currentTimeMillis() );

	public static void main( String[] args ) {
		for ( int i = 0; i < CASES; ++i ) {
			int holes = nextInt( 10, 100 );
			System.out.println( holes );

			for ( int h = 0; h < holes; ++h ) {
				if ( h > 0 ) {
					System.out.print( " " );
				}
				System.out.print( nd( 10, 100 ) );
			}
			System.out.println();

			int ts = nextInt( 1, 26 );
			System.out.println( ts );

			for ( int t = 0; t < ts; ++t ) {
				System.out.println( nd( 10, 100 ) + " " + nd( 10, 100 ) + " " + nd( 10, 100 ) );
			}
		}
	}

	private static double nd( int lo, int hi ) {
		return r.nextDouble() * nextInt( lo, hi );
	}

	public static int nextInt( int lo, int hi ) {
		return r.nextInt( hi - lo + 1 ) + lo;
	}
}
