package com.kempf.uva1709;

import java.util.Random;

/**
 * @author anacharsis
 * @since Oct 28, 2015
 */

public class InGen {
	private static Random randy = new Random( System.currentTimeMillis() );

	public static void main( String[] args ) {
		StringBuilder buffer = new StringBuilder( 8096 );

		for ( int i = 0; i < 100; ++i ) {
			buffer.append( next( 1, 1000 ) ).append( ' ' );
			buffer.append( next( 0, 1000 ) ).append( ' ' );
			buffer.append( next( 0, 1000 ) ).append( ' ' );
			buffer.append( next( 0, 1000 ) ).append( ' ' );
			buffer.append( next( 0, 1000 ) ).append( ' ' );
			buffer.append( next( 1, 1000000 ) ).append( '\n' );
		}
		
		System.out.print( buffer );
	}

	private static int next( int min, int max ) {
		return randy.nextInt( max - min + 1 ) + min;
	}
}
