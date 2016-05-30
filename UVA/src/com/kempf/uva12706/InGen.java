package com.kempf.uva12706;

import java.util.Random;

public class InGen {
	private static final int CASES = 50;
	private static Random randy = new Random( System.currentTimeMillis() );

	public static void main( String[] args ) {
		System.out.println( CASES );

		for ( int i = 0; i < CASES; ++i ) {
			int N = intInRange( 1, 20000 );
//			int M = intInRange( 1, N );
			int M = 10;
			System.out.println( N + " " + M );

			for ( int j = 0; j < N; ++j ) {
				System.out.print( intInRange( 1, 10 ) + " " );
			}
			System.out.println();

			for ( int j = 0; j < M; ++j ) {
				System.out.print( intInRange( 1, 10 ) + " " );
			}
			System.out.println();
		}
	}

	private static int intInRange( int lo, int hi ) {
		return randy.nextInt( hi - lo ) + lo;
	}

}
