package com.kempf.uva10947;

import java.util.Random;

public class InGen {
	private static final int CASES = 20;
	private static Random randy = new Random( System.currentTimeMillis() );

	public static void main( String[] args ) {
		for ( int i = 0; i < CASES; ++i ) {
			int K = intInRange( 2, 10 );
			int M = intInRange( 2, 10 );

			System.out.println( K + " " + M );
			island();
			island();

			int N = intInRange( 10, 100 );
			System.out.println( N );
			for ( int n = 0; n < N; ++n ) {
				island();
			}
		}
	}

	private static void island() {
		System.out.println( intInRange( 0, 1000 ) + " " + intInRange( 0, 1000 ) + " " + intInRange( 1, 200 ) );
	}

	private static int intInRange( int lo, int hi ) {
		return randy.nextInt( hi - lo ) + lo;
	}

}
