package com.kempf.uva11717;

import java.util.Random;

public class InGen {
	private static int CASES = 10;

	public static void main( String[] args ) {
		Random randy = new Random( System.currentTimeMillis() );
		System.out.println( CASES );

		for ( int i = 0; i < CASES; ++i ) {
			int N = randy.nextInt( 250 ) + 100;
			int j = randy.nextInt( 25 ) + 10;
			int k = randy.nextInt( 25 ) + 10;
			System.out.println( N + " " + j + " " + k );

			int time = 0;
			for ( int m = 0; m < N; ++m ) {
				int next = randy.nextInt( j + k );
				time += next;
				System.out.println( time );
			}
		}
	}
}
