package com.kempf.uva10687;

import java.util.HashSet;
import java.util.Random;
import java.util.Set;

import com.kempf.uva10687.Main.Point;

public class InGen {
	private static final int CASES = 150;
	private static Random randy = new Random( System.currentTimeMillis() );

	public static void main( String[] args ) {
		for ( int i = 0; i < CASES; ++i ) {
			int N = intInRange( 1, 100 );
			System.out.println( N );

			Set<Point> points = new HashSet<Point>( N );
			for ( int n = 0; n < N; ++n ) {
				Point next = new Point( intInRange( -20, 20 ), intInRange( -20, 20 ), 0 );

				if ( points.contains( next ) ) {
					--n;
				} else {
					System.out.print( next.x + " " + next.y + " " );
					points.add( next );
				}
			}

			System.out.println();
		}

		System.out.println( 0 );
	}

	private static int intInRange( int lo, int hi ) {
		return randy.nextInt( hi - lo ) + lo;
	}

}
