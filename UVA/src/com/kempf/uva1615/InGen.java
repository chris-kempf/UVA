package com.kempf.uva1615;

import java.util.Random;

public class InGen {
	private static final int CASES = 200;
	private static Random randy = new Random( System.currentTimeMillis() );

	public static void main( String[] args ) {
		for ( int i = 0; i < CASES; ++i ) {
			int L = intInRange( 50, 250 );
			int D = intInRange( 15, 50 );
			int P = intInRange( 5, 25 );

			System.out.println( L );
			System.out.println( D );
			System.out.println( P );

			for ( int p = 0; p < P; ++p ) {
				int x = intInRange( 0, L );
				int y = intInRange( 0, D );
				System.out.println( x + " " + y );
			}
		}
	}

	private static int intInRange( int lo, int hi ) {
		return randy.nextInt( hi - lo + 1 ) + lo;
	}

}
