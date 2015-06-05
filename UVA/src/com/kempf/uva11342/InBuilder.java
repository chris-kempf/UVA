package com.kempf.uva11342;

import java.util.Random;

public class InBuilder {

	public static void main( String[] args ) {
		Random randy = new Random( System.currentTimeMillis() );

		System.out.println( 10000 );
		for ( int i = 0; i < 10000; ++i ) {
			System.out.println( randy.nextInt( 50000 ) );
		}

		System.out.println();
	}

}
