package com.kempf.uva12442;

import java.util.Random;

public class InGen {
	private static final int CASES = 1000;
	private static Random randy = new Random( System.currentTimeMillis() );

	public static void main( String[] args ) {
		int V = 75;

		System.out.println( CASES );

		for ( int j = 0; j < CASES; ++j ) {
			System.out.println( V );

			for ( int i = 0; i < V; ++i ) {
				int next = intInRange( 1, V );

				if ( next != i + 1 ) {
					System.out.println( i + 1 + " " + next );
				} else {
					--i;
				}
			}
		}
	}

	private static int intInRange( int lo, int hi ) {
		return randy.nextInt( hi - lo ) + lo;
	}

}
