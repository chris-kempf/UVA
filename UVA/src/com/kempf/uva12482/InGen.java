package com.kempf.uva12482;

import java.util.Random;

public class InGen {

	private static Random randy = new Random( System.currentTimeMillis() );
	private static final String[] ws = new String[] { "a", "quick", "brown", "fox", "jumped", "over", "sleeping", "dog", "cat", "bug", "fry",
			"brian", "be", "to", "too", "moo", "the", "an", "man", "clan", "slam", "xenophobe" };

	private static final int CASES = 20;

	public static void main( String[] args ) {
		int posWords = ws.length;

		for ( int i = 0; i < CASES; ++i ) {
			int words = intInRange( 2, 1001 );
			int wpl = intInRange( 1, 31 );
			int cpl = intInRange( 9, 71 );

			System.out.println( words + " " + wpl + " " + cpl );
			for ( int j = 0; j < words; ++j ) {
				if ( j > 0 ) {
					System.out.print( ' ' );
				}
				System.out.print( ws[randy.nextInt( posWords )] );
			}

			System.out.println();
		}
	}

	private static int intInRange( int lo, int hi ) {
		return randy.nextInt( hi - lo ) + lo;
	}

}
