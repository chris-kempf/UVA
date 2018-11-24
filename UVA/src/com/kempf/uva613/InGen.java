package com.kempf.uva613;

import java.util.Random;

/**
 * @author anacharsis
 * @since Mar 17, 2016
 */

public class InGen {

	public static void main( String[] args ) {
		Random r = new Random( System.currentTimeMillis() );
		StringBuilder b = new StringBuilder( 6000 );

		for ( int i = 0; i < 500; ++i ) {
			int M = r.nextInt( 75 ) + 5;

			for ( int j = 0; j < M; ++j ) {
				b.append( r.nextInt( 10 ) );
			}

			b.append( '\n' );
		}

		b.append( "-1\n" );
		System.out.println( b );
	}

}
