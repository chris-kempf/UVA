package com.kempf.uva10677;

import java.util.Random;

public class InGen {
	private final static int CASES = 500;

	public static void main( String[] args ) {
		Random randy = new Random( System.currentTimeMillis() );
		System.out.println( CASES );

		for ( int i = 0; i < CASES; ++i ) {
			int b1 = randy.nextInt( 89 ) + 10;
			int b2 = randy.nextInt( 99 - b1 ) + b1 + 1;

			int r1 = randy.nextInt( 9999 ) + 1;
			int r2 = randy.nextInt( 9999 - r1 ) + r1 + 1;

			System.out.println( b1 + " " + b2 + " " + r1 + " " + r2 );
		}
	}
}
