package com.kempf.uva100;

import java.io.IOException;
import java.util.StringTokenizer;

class Main {

	void solve() {
		String input;

		while ( ( input = Main.readln( 255 ) ) != null ) {
			StringTokenizer idata = new StringTokenizer( input );
			int i = Integer.parseInt( idata.nextToken() );
			int j = Integer.parseInt( idata.nextToken() );

			if ( i > j ) {
				System.out.println( i + " " + j + " " + solve( j, i ) );
			} else {
				System.out.println( i + " " + j + " " + solve( i, j ) );
			}
		}
	}

	int solve( int i, int j ) {
		int maxCycle = 1;

		for ( int k = i; k <= j; ++k ) {
			int cycle = cycleLength( k );

			if ( cycle > maxCycle ) {
				maxCycle = cycle;
			}
		}

		return maxCycle;
	}

	int cycleLength( int n ) {
		int len = 1;

		while ( n != 1 ) {
			if ( n % 2 != 0 ) {
				n = 3 * n + 1;
			} else {
				n /= 2;
			}

			++len;
		}

		return len;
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
			return ( null ); // eof
		return ( new String( lin, 0, lg ) );
	}

	public static void main( String args[] ) {
		Main myWork = new Main();
		myWork.solve();
	}

}
