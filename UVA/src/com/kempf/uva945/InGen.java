package com.kempf.uva945;

import java.util.ArrayList;
import java.util.List;
import java.util.Random;

public class InGen {
	private static final int CASES = 10;

	public static void main( String[] args ) {
		Random randy = new Random( System.currentTimeMillis() );

		for ( int i = 0; i < CASES; ++i ) {
			int cs = randy.nextInt( 7 ) + 3;
			System.out.println( cs );
			int totalCap = 0;

			for ( int j = 0; j < cs; ++j ) {
				int c = randy.nextInt( 900 ) + 100;
				System.out.println( c );
				totalCap += c;
			}

			System.out.println();
			List<Integer> p = packs( totalCap, randy );
			System.out.println( p.size() );

			for ( int j = 0, lim = p.size(); j < lim; ++j ) {
				System.out.println( p.get( j ) );
			}

			System.out.println();
		}
	}

	private static List<Integer> packs( int totalCap, Random randy ) {
		List<Integer> packs = new ArrayList<Integer>();
		int total = 0;

		while ( total < totalCap ) {
			int next = randy.nextInt( 9 ) + 1;

			if ( next + total > totalCap ) {
				break;
			}

			total += next;
			packs.add( next );
		}

		return packs;
	}
}
