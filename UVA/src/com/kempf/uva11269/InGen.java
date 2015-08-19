package com.kempf.uva11269;

import java.util.Random;

public class InGen {

	public static void main( String[] args ) {
		Random randy = new Random( System.currentTimeMillis() );

		for ( int i = 0; i < 10; ++i ) {
			System.out.println( 5 );
			for ( int j = 0; j < 5; ++j ) {
				System.out.print( randy.nextInt( 10 ) + 1 );
				System.out.print( ' ' );
			}

			System.out.println();
			for ( int j = 0; j < 5; ++j ) {
				System.out.print( randy.nextInt( 10 ) + 1 );
				System.out.print( ' ' );
			}
			System.out.println();
		}
	}

}
