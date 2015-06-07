package com.kempf.uva11321;

import java.util.Random;

public class InGen {
	private static int LEN = 20;

	public static void main( String[] args ) {
		Random randy = new Random( System.currentTimeMillis() );

		System.out.println( LEN + " " + 5 );
		for ( int i = 0; i < LEN - 3; ++i ) {
			System.out.println( randy.nextInt( 10000 ) - 5000 );
		}

		System.out.println( Integer.MIN_VALUE );
		System.out.println( Integer.MAX_VALUE );
		System.out.println( Integer.MIN_VALUE );
		System.out.println( "0 0" );
	}

}
