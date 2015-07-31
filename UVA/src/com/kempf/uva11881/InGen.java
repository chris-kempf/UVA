package com.kempf.uva11881;

import java.util.Random;

public class InGen {

	public static void main( String[] args ) {
		Random randy = new Random( System.currentTimeMillis() );

		for ( int i = 0; i < 25; ++i ) {
			int t = randy.nextInt( 6 ) + 2;
			System.out.println( t );

			System.out.print( randy.nextInt( 10001 ) - 10001 );
			for ( int j = 0; j < t; ++j ) {
				System.out.print( " " + randy.nextInt( 10001 ) );
			}

			System.out.println();
		}
	}

}
