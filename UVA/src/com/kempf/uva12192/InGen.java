package com.kempf.uva12192;

import java.util.Random;

public class InGen {
	private static final int CASES = 100;
	private static final int MIN_R = 2;
	private static final int MAX_R = 20;
	private static Random randy = new Random( System.currentTimeMillis() );

	public static void main( String[] args ) {
		for ( int i = 0; i < CASES; ++i ) {
			int rows = intInRange( MIN_R, MAX_R );
			int cols = intInRange( MIN_R, MAX_R );

			System.out.println( rows + " " + cols );
			int cur = 0;

			int[] last = new int[ cols ];
			for ( int r = 0; r < rows; ++r ) {
				for ( int c = 0; c < cols; ++c ) {
					if ( c == 0 ) {
						cur = intInRange( last[c] + 10, last[c] + 20 );
					} else {
						int next = intInRange( cur + 5, cur + 10 );
						cur = Math.max( next, last[c] + 5 );
					}

					last[c] = cur;
				}

				for ( int c = 0; c < cols; ++c ) {
					if ( c > 0 ) {
						System.out.print( ' ' );
					}

					System.out.print( last[c] );
				}

				System.out.println();
			}

			int Q = intInRange( 30, 90 );
			System.out.println( Q );
			for ( int q = 0; q < Q; ++q ) {
				int min = randy.nextInt( last[cols - 1] * 2 );
				int max = intInRange( min, last[cols - 1] * 4 );
				System.out.println( min + " " + max );
			}

		}

		System.out.println( "0 0" );
	}

	private static int intInRange( int lo, int hi ) {
		return randy.nextInt( hi - lo ) + lo;
	}

}
