package com.kempf.uva338;

import java.util.Random;

public class InGen {

	public static void main( String[] args ) {
		Random randy = new Random( System.currentTimeMillis() );

		for ( int i = 0; i < 50; ++i ) {
			System.out.println( randy.nextInt( 1000000000 ) + " " + randy.nextInt( 1000000000 ) );
		}

		System.out.println( "0 -1" );
	}

}
