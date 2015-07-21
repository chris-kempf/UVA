package com.kempf.uva147;

import java.io.IOException;
import java.util.StringTokenizer;

class MainConcept {
	private static long[] precomputedChange;

	static {
		int maxAmountChanged = 15;

		precomputedChange = new long[ maxAmountChanged + 1 ];
		long[] units = { 2, 3, 5 };

		precomputedChange[0] = 1;
		for ( int i = 0; i < units.length; i++ ) {
			for ( int j = 0; j <= maxAmountChanged - units[i]; j++ ) {
				if ( j + units[i] <= maxAmountChanged ) {
					precomputedChange[(int) ( j + units[i] )] += precomputedChange[j];
				}
			}
		}

	}

	void solve() {
		String input;
		StringTokenizer data;

		while ( ( input = MainConcept.readln( 255 ) ) != null ) {
			data = new StringTokenizer( input );
			float floatAmount = Float.parseFloat( data.nextToken() );
			int amount = (int) ( Math.round( floatAmount * 100 ) );

			if ( amount == 0 ) {
				break;
			}

			System.out.printf( "%6.2f%17d\n", floatAmount, precomputedChange[amount] );
		}
	}

	static String readln( int maxLg ) {
		byte lin[] = new byte[ maxLg ];
		int lg = 0, car = -1;

		try {
			while ( lg < maxLg ) {
				car = System.in.read();
				if ( ( car < 0 ) || ( car == '\n' ) )
					break;
				lin[lg++] += car;
			}
		} catch ( IOException e ) {
			return ( null );
		}

		if ( ( car < 0 ) && ( lg == 0 ) )
			return ( null );
		return ( new String( lin, 0, lg ) );
	}

	public static void main( String args[] ) {
		MainConcept myWork = new MainConcept();
		myWork.solve();
	}

}
