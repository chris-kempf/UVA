package com.kempf.uva10576;

import java.util.Random;

public class InGen {

	public static void main( String[] args ) {
		Random randy = new Random( System.currentTimeMillis() );

		for ( int i = 0; i < 100; ++i ) {
			System.out.println( randy.nextInt( 100000 ) + 1 + " " + randy.nextInt( 100000 ) + 1 );
		}
	}

}
