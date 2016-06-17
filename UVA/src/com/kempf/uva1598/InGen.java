package com.kempf.uva1598;

import java.util.ArrayList;
import java.util.List;
import java.util.Random;

public class InGen {
	private static final int CASES = 20;
	private static Random randy = new Random( System.currentTimeMillis() );

	public static void main( String[] args ) {
		for ( int i = 0; i < CASES; ++i ) {
			List<Integer> ord = new ArrayList<Integer>();

			int trans = intInRange( 5, 10000 );
			System.out.println( trans );

			for ( int t = 0; t < trans; ++t ) {
				int type = intInRange( 1, 13 );
				if ( type < 4 && ord.size() > 1 ) {
					int orderid = randy.nextInt( ord.size() );
					System.out.println( "CANCEL " + ord.get( orderid ) );
				} else if ( type >= 4 && type <= 8 ) {
					System.out.println( "BUY " + intInRange( 3, 300 ) + " " + intInRange( 2, 200 ) );
					ord.add( t + 1 );
				} else {
					System.out.println( "SELL " + intInRange( 3, 300 ) + " " + intInRange( 150, 500 ) );
					ord.add( t + 1 );
				}
			}
		}
	}

	private static int intInRange( int lo, int hi ) {
		return randy.nextInt( hi - lo + 1 ) + lo;
	}

}
