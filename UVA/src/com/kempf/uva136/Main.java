package com.kempf.uva136;

import java.io.IOException;
import java.util.SortedSet;
import java.util.TreeSet;

class Main {

	void solve() {
		int n = 1500;
		SortedSet<Long> next = new TreeSet<Long>();
		next.add( (long) 1 );

		long ugly = 1;
		for ( int i = 0; i < n; ++i ) {
			ugly = next.first();

			next.add( ugly * 2 );
			next.add( ugly * 3 );
			next.add( ugly * 5 );
			next.remove( ugly );
		}

		System.out.println( "The 1500'th ugly number is " + ugly + "." );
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
