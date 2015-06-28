package com.kempf.uva10534;

import java.util.Random;

public class InGen {

	public static void main( String[] args ) {
		Random randy = new Random( System.currentTimeMillis() );

		for ( int j = 0; j < 25; ++j ) {
			System.out.println( 10000 );
			for ( int i = 0; i < 10000; ++i ) {
				System.out.print( randy.nextInt() + " " );

				if ( ( i + 1 ) % 100 == 0 ) {
					System.out.println();
				}
			}
		}

		System.out.println( -1 );
	}

}
