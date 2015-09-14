package com.kempf.uva10205;

import java.util.HashSet;
import java.util.Random;
import java.util.Set;

public class InGen {

	public static void main( String[] args ) {
		Random randy = new Random( System.currentTimeMillis() );
		System.out.println( 20 );

		for ( int i = 0; i < 20; ++i ) {
			int swaps = randy.nextInt( 50 ) + 5;

			System.out.println( swaps );
			for ( int j = 0; j < swaps; ++j ) {
				printShuffle( randy );
			}

			int shuffles = randy.nextInt( 50 ) + 10;
			for ( int k = 0; k < shuffles; ++k ) {
				System.out.println( randy.nextInt( swaps ) + 1 );
			}

			System.out.println();
		}
	}

	private static void printShuffle( Random random ) {
		Set<Integer> used = new HashSet<Integer>();

		for ( int i = 0; i < 52; ++i ) {
			int next = random.nextInt( 52 ) + 1;

			if ( used.contains( next ) ) {
				--i;
			} else {
				used.add( next );
				System.out.print( next + " " );
			}
		}

		System.out.println();
	}
}
