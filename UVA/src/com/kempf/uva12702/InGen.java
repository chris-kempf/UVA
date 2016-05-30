package com.kempf.uva12702;

import java.util.Random;

public class InGen {
	private static final int CASES = 25;
	private static Random randy = new Random( System.currentTimeMillis() );

	public static void main( String[] args ) {
		System.out.println( CASES );

		for ( int i = 0; i < CASES; ++i ) {
			int r = intInRange( 2, 100 );
			int c = intInRange( 2, 100 );
			System.out.println( r + " " + c );

			for ( int rp = 0; rp < r; ++rp ) {
				for ( int cp = 0; cp < c; ++cp ) {
					if ( rp == 0 || cp == 0 || rp == r - 1 || cp == c - 1 ) {
						System.out.print( "0 " );
					} else {
						System.out.print( randy.nextInt( 2 ) + " " );
					}
				}

				System.out.println();
			}

			int sr = intInRange( 1, r + 1 );
			if ( sr > 10 ) {
				sr = 10;
			}

			System.out.println( sr + " " + sr );
			for ( int j = 0; j < sr; ++j ) {
				for ( int k = 0; k < sr; ++k ) {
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
