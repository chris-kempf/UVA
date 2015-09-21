package com.kempf.uva10961;

import java.util.Random;

import com.kempf.uva10961.Main.Location;

public class InGen {
	private static final int CASES = 20;
	private static Random randy = new Random( System.currentTimeMillis() );

	public static void main( String[] args ) {
		System.out.println( CASES );
		System.out.println();

		for ( int i = 0; i < CASES; ++i ) {
			Location lepStart = new Location( intInRange( 1, 10 ), intInRange( 1, 10 ) );
			System.out.println( lepStart.row + " " + lepStart.col );
			Location geoStart = new Location( intInRange( 1, 10 ), intInRange( 1, 10 ) );
			System.out.println( geoStart.row + " " + geoStart.col );

			int geoMoves = intInRange( 1, 20 );
			System.out.println( geoMoves );
			for ( int j = 0; j < geoMoves; ++j ) {
				boolean shiftRow = randy.nextBoolean();
				
				if ( shiftRow ) {
					geoStart = new Location( intInRange( 1, 10 ), geoStart.col );
				} else {
					geoStart = new Location( geoStart.row, intInRange( 1, 10 ) );
				}

				System.out.println( geoStart.row + " " + geoStart.col );
			}

			int lepMoves = intInRange( 1, 20 );
			System.out.println( lepMoves );
			for ( int j = 0; j < lepMoves; ++j ) {
				boolean shiftRow = randy.nextBoolean();

				if ( shiftRow ) {
					lepStart = new Location( intInRange( 1, 10 ), lepStart.col );
				} else {
					lepStart = new Location( lepStart.row, intInRange( 1, 10 ) );
				}

				System.out.println( lepStart.row + " " + lepStart.col );
			}

			System.out.println();
		}
	}

	private static int intInRange( int lo, int hi ) {
		return randy.nextInt( hi - lo ) + lo;
	}

}
