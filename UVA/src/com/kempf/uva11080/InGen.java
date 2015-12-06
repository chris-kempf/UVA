package com.kempf.uva11080;

import java.util.Random;

public class InGen {
	private static final int CASES = 5;
	private static Random randy = new Random( System.currentTimeMillis() );

	public static void main( String[] args ) {
		System.out.println( CASES );

		for ( int i = 0; i < CASES; ++i ) {
			int V = intInRange( 4, 50 );
			int maxE = V * ( V - 1 ) / 8;

			if ( maxE == 0 ) {
				maxE = 1;
			}
			
			int E = intInRange( 1, maxE );

			System.out.println( V + " " + E );
			for ( int e = 0; e < E; ++e ) {
				System.out.println( randy.nextInt( V ) + " " + randy.nextInt( V ) );
			}
		}
	}

	private static int intInRange( int lo, int hi ) {
		return randy.nextInt( hi - lo ) + lo;
	}

}
