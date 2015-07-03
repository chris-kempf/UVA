package com.kempf.uva11368;

import java.util.Random;

public class InGen {
	private static final int CASES = 10;
	private static final int CASE_SZ = 100;

	public static void main( String[] args ) {
		Random randy = new Random( 2638473938302L );
		System.out.println( CASES );

		for ( int i = 0; i < CASES; ++i ) {
			System.out.println( CASE_SZ );

			for ( int j = 0; j < CASE_SZ; ++j ) {
				System.out.println( randy.nextInt( 10000 ) + " " + randy.nextInt( 10000 ) );
			}
		}
	}
}
