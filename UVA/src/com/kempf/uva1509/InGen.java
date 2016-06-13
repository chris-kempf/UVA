package com.kempf.uva1509;

import java.util.Random;

public class InGen {
	private static final String alphabet = "abcdefghijklmnopqrstuvwxyzABCDEFGHIJKLMNOPQRSTUVWXYZ0123456789@/-=^|[](){}<>";
	private static final int alphLen = alphabet.length();
	private static final int CASES = 1000;
	private static Random randy = new Random( System.currentTimeMillis() );

	public static void main( String[] args ) {
		System.out.println( CASES );

		for ( int i = 0; i < CASES; ++i ) {
			int k = intInRange( 1, 3 );
			System.out.println( k );
			int elen = intInRange( 1, 15 );
			estr( elen );
			str( intInRange( 1, elen * k ) );
		}
	}

	private static void estr( int len ) {
		for ( int i = 0; i < len; ++i ) {
			System.out.print( (char) ( randy.nextInt( 26 ) + 'a' ) );
		}

		System.out.println();
	}

	private static void str( int len ) {
		for ( int i = 0; i < len; ++i ) {
			System.out.print( alphabet.charAt( randy.nextInt( alphLen ) ) );
		}

		System.out.println();
	}

	private static int intInRange( int lo, int hi ) {
		return randy.nextInt( hi - lo + 1 ) + lo;
	}

}
