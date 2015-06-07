package com.kempf.uva10344;

import java.util.Random;

public class InGen {
	private static int LEN = 1000;

	public static void main( String[] args ) {
		Random randy = new Random( System.currentTimeMillis() );

		for ( int i = 0; i < LEN; ++i ) {
			for ( int j = 0; j < 5; ++j ) {
				System.out.print( randy.nextInt( 49 ) + 1 + " " );
			}

			System.out.println();
		}

		System.out.println( "0 0 0 0 0" );
	}
}
