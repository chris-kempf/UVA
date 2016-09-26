package com.kempf.algo.worldcode.sprint7.F;

import java.util.Random;

public class InGen {
	private static final int CASES = 10;
	private static Random randy = new Random( System.currentTimeMillis() );

	public static void main( String[] args ) {
		System.out.println( CASES );

		for ( int i = 0; i < CASES; ++i ) {
			System.out.println( 10 );

			for ( int j = 0; j < 10; ++j ) {
				int sp = intInRange( 0, 100 );
				int ep = intInRange( sp + 1, sp + 50 );
				int sr = intInRange( 50, 150 );
				int er = intInRange( sr + 1, sr + 50 );

				System.out.println( sp + " " + ep + " " + sr + " " + er );
			}
		}
	}

	private static int intInRange( int lo, int hi ) {
		return randy.nextInt( hi - lo + 1 ) + lo;
	}

}
