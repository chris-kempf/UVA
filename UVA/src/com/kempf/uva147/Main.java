package com.kempf.uva147;

import java.io.IOException;
import java.util.StringTokenizer;

class Main {
	private static long[] precomputedChange;

	static {
		int maxAmountChanged = 30000;

		precomputedChange = new long[ maxAmountChanged + 1 ];
		long[] units = { 5, 10, 20, 50, 100, 200, 500, 1000, 2000, 5000, 10000 };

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

		while ( ( input = Main.readln( 255 ) ) != null ) {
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
		Main myWork = new Main();
		myWork.solve();
	}

}
