package com.kempf.uva1505;

import java.util.Random;

public class InGen {
	private static final int CASES = 20;
	private static StringBuilder buf = new StringBuilder( 32 );
	private static Random randy = new Random( System.currentTimeMillis() );

	public static void main( String[] args ) {
//		System.out.println( CASES );

		for ( int i = 0; i < CASES; ++i ) {
			int N = randy.nextInt( 7 ) + 2;
			System.out.println( N );

			for ( int j = 0; j < N; ++j ) {
				for ( int k = 0; k < N; ++k ) {
					System.out.print( randy.nextInt( 6 ) + " " );
				}

				System.out.println();
			}
		}

		System.out.println( 0 );
	}

	private static String next() {
		int len = randy.nextInt( 200 ) + 2;

		buf.setLength( 0 );
		for ( int i = 0; i < len; ++i ) {
			buf.append( (char) ( randy.nextInt( 4 ) + 'a' ) );
		}

		buf.append( ' ' );
		return buf.toString();
	}

	private static int intInRange( int lo, int hi ) {
		return randy.nextInt( hi - lo ) + lo;
	}

}
