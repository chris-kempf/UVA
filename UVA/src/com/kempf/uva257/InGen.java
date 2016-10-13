package com.kempf.uva257;

import java.util.Random;

public class InGen {
	private static final int CASES = 5000;
	private static Random randy = new Random( System.currentTimeMillis() );

	public static void main( String[] args ) {
		StringBuilder buffer = new StringBuilder( 500 * 80 );

		for ( int i = 0; i < CASES; ++i ) {
			int len = 0;

			while ( len < 255 ) {
				int word = intInRange( 1, 80 );
				for ( int c = 0; c < word; ++c ) {
					buffer.append( (char) ( randy.nextInt( 25 ) + 'A' ) );
				}

				buffer.append( ' ' );
				len += word;
			}

			buffer.append( '\n' );
		}

		System.out.print( buffer );
	}

	private static int intInRange( int lo, int hi ) {
		return randy.nextInt( hi - lo + 1 ) + lo;
	}

}
