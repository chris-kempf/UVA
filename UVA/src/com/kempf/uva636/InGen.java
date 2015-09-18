package com.kempf.uva636;

import java.util.Random;

public class InGen {

	public static void main( String[] args ) {
		Random randy = new Random( System.currentTimeMillis() );
		for ( int i = 0; i < 250; ++i ) {
			System.out.println( randy.nextInt( 1000000000 ) + 1 );
		}
		System.out.println( 0 );
	}
}
