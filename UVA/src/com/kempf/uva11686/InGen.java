package com.kempf.uva11686;

import java.util.Random;

public class InGen {
	private static final int CASES = 50;
	private static Random randy = new Random( System.currentTimeMillis() );

	public static void main( String[] args ) {
		for ( int i = 0; i < CASES; ++i ) {
			int V = intInRange( 10, 20 );
			int E = intInRange( V / 5, V * 3 );
			System.out.println( V + " " + E );

			for ( int j = 0; j < E; ++j ) {
				int v1 = intInRange( 1, V );
				int v2 = intInRange( 1, V );

				if ( v1 != v2 ) {
					System.out.println( v1 + " " + v2 );
				} else {
					--j;
				}
			}
		}
	}

	private static int intInRange( int lo, int hi ) {
		return randy.nextInt( hi - lo ) + lo;
	}

}
