package com.kempf.uva11342;

import java.util.Random;

public class CopyOfInBuilder {

	public static void main( String[] args ) {
		Random randy = new Random( System.currentTimeMillis() );

		System.out.println( 10000 );
		for ( int i = 0; i < 10000; ++i ) {
			System.out.println( i + 1 );
		}

		System.out.println();
	}

}
