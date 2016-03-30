package com.kempf.uva1500;

import java.util.Random;

public class InGen {
	private static final int CASES = 20;
	private static Random randy = new Random( System.currentTimeMillis() );

	public static void main( String[] args ) {
		System.out.println( CASES );

		for ( int i = 0; i < CASES; ++i ) {
			int N = randy.nextInt( 50 ) + 1;
			System.out.println( N );

			for ( int j = 0; j < N; ++j ) {
				System.out.print( randy.nextInt( 1000 ) + 1 + " " );
			}

			System.out.println();
		}
	}

	private static int intInRange( int lo, int hi ) {
		return randy.nextInt( hi - lo ) + lo;
	}

}
