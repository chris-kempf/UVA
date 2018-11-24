package com.kempf.uva983;

import java.util.Random;

/**
 * @author anacharsis
 * @since Nov 12, 2015
 */

public class InGen {

	public static void main( String[] args ) {
		Random r = new Random( System.currentTimeMillis() );

		for ( int i = 0; i < 5; ++i ) {
			int N = r.nextInt( 20 ) + 5;
			int M = r.nextInt( N - 2 ) + 1;

			System.out.println( "" + N + " " + M );
			for ( int j = 0, lim = N * N; j < lim; ++j ) {
				System.out.println( r.nextInt( 16 ) );
			}
		}

	}
}
