package com.kempf.uva10083;

import java.util.Random;

public class InGen {

	public static void main( String[] args ) {
		Random randy = new Random( System.currentTimeMillis() );
		for ( int i = 0; i < 200; ++i ) {
			System.out.println( Math.abs( randy.nextInt( 1000 + 1 ) ) + " " + Math.abs( randy.nextInt( 1000 ) + 1 ) + " "
					+ Math.abs( randy.nextInt( 1000 ) + 1 ) );
		}
	}
}
