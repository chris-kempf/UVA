package com.kempf.algo.worldcode.sprint5.C;

import java.util.Random;

public class InGen {
	private static final int CASES = 20;
	private static Random randy = new Random( System.currentTimeMillis() );

	public static void main( String[] args ) {
		int len = 10;

		for ( int i = 0; i < len; ++i ) {
			System.out.print( 'a' );
			//			System.out.print( (char) ( randy.nextInt( 26 ) + 'a' ) );
		}

		System.out.println();
	}

	private static int intInRange( int lo, int hi ) {
		return randy.nextInt( hi - lo + 1 ) + lo;
	}

}
