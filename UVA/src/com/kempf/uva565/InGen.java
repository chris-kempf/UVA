package com.kempf.uva565;

import java.util.Random;

/**
 * @author anacharsis
 * @since Nov 18, 2015
 */

public class InGen {
	private static final int CASES = 50;
	private static Random randy = new Random( System.currentTimeMillis() );

	public static void main( String[] args ) {
		for ( int i = 0; i < CASES; ++i ) {
			int lists = randy.nextInt( 12 ) + 1;

			for ( int k = 0; k < lists; ++k ) {
				boolean[] ps = new boolean[ 16 ];
				int prefs = randy.nextInt( 5 ) + 1;

				for ( int m = 0; m < prefs; ++m ) {
					int j = randy.nextInt( 16 );

					if ( ps[j] ) {
						--m;
					} else {
						ps[j] = true;
						boolean incdec = randy.nextBoolean();

						if ( incdec ) {
							System.out.print( '+' );
						} else {
							System.out.print( '-' );
						}

						System.out.print( (char) ( j + 'A' ) );
					}
				}
				System.out.println( ";" );
			}

			System.out.println( '.' );
		}
	}
}
