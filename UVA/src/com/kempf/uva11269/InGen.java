package com.kempf.uva11269;

import java.util.Random;

public class InGen {
	private static final int JOBS = 20;

	public static void main( String[] args ) {
		Random randy = new Random( System.currentTimeMillis() );

		for ( int i = 0; i < 50; ++i ) {
			System.out.println(  JOBS );
			for ( int j = 0; j < JOBS; ++j ) {
				System.out.print( randy.nextInt( 500 ) + 1 );
				System.out.print( ' ' );
			}

			System.out.println();
			for ( int j = 0; j < JOBS; ++j ) {
				System.out.print( randy.nextInt( 500 ) + 1 );
				System.out.print( ' ' );
			}
			System.out.println();
		}
	}

}
