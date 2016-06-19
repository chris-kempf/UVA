package com.kempf.uva1502;

import java.util.Random;

public class InGen2 {
	private static final int CASES = 1;
	private static StringBuilder buf = new StringBuilder( 32 );
	private static Random randy = new Random( System.currentTimeMillis() );

	public static void main( String[] args ) {
		System.out.println( CASES );

		for ( int i = 0; i < CASES; ++i ) {
			//			int N = randy.nextInt( 20000 ) + 1;
			int N = 20000;
			System.out.println( N );

			for ( int j = 0; j < N; ++j ) {
				System.out.print( next() );
				System.out.println( randy.nextInt( 201 ) - 100 );
			}
		}
	}

	private static String next() {
		int len = randy.nextInt( 18 ) + 2;
		char c = (char) ( randy.nextInt( 4 ) + 'a' );
		buf.setLength( 0 );
		for ( int i = 0; i < len; ++i ) {
			buf.append( c );
		}

		buf.append( ' ' );
		return buf.toString();
	}

	private static int intInRange( int lo, int hi ) {
		return randy.nextInt( hi - lo ) + lo;
	}

}
