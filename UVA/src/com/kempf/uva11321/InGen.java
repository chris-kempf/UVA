package com.kempf.uva11321;

import java.util.Random;

public class InGen {
	private static int LEN = 500;

	public static void main( String[] args ) {
		Random randy = new Random( System.currentTimeMillis() );

		System.out.println( LEN + " " + 2 );
		for ( int i = 0; i < LEN; ++i ) {
			int next = randy.nextInt();

			if ( Math.abs( next % 2 ) == 1 ) {
				++next;
			}
			System.out.println( next );
		}

		System.out.println( "0 0" );
	}

}
