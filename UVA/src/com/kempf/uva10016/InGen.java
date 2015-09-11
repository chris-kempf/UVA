package com.kempf.uva10016;

import java.util.Random;

public class InGen {
	private static final int C = 10;

	public static void main( String[] args ) {
		Random randy = new Random( System.currentTimeMillis() );
		System.out.println( C );
		for ( int i = 0; i < C; ++i ) {
			int N = randy.nextInt( 100 ) + 1;
			System.out.println( N );

			for ( int j = 0; j < N; ++j ) {
				for ( int k = 0; k < N; ++k ) {
					System.out.print( randy.nextInt( 65536 ) + 1 );
					if ( k < N - 1 ) {
						System.out.print( ' ' );
					}
				}

				System.out.println();
			}

			int rings = N / 2 + N % 2;
			for ( int m = 0; m < rings; ++m ) {
				int ops = randy.nextInt( rings ) + 1;
				System.out.print( ops );

				for ( int n = 0; n < ops; ++n ) {
					System.out.print( ' ' );
					System.out.print( randy.nextInt( 4 ) + 1 );
				}
				System.out.println();
			}
		}
	}

}
