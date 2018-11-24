package com.kempf.uva11617;

import java.util.Random;

/**
 * @author anacharsis
 * @since Jun 21, 2016
 */

public class InGen {
	private static final int CASES = 100;
	private static Random randy = new Random( System.currentTimeMillis() );

 
	public static void main( String[] args ) {
		StringBuilder buffer = new StringBuilder( 16384 );
		buffer.append( CASES ).append( '\n' );
		for ( int i = 0; i < CASES; ++i ) {
			int R = nextInt( 1, 100 );
			int C = nextInt( 1, 100 );
			buffer.append( C ).append( ' ' ).append( R ).append( '\n' );

			for ( int r = 0; r < R; ++r ) {
				for ( int c = 0; c < C; ++c ) {
					buffer.append( randy.nextInt( 9 ) + 1 );
				}
				buffer.append( '\n' );
			}
		}

		System.out.print( buffer );
	}

	public static int nextInt( int lo, int hi ) {
		return randy.nextInt( hi - lo + 1 ) + lo;
	}
}
