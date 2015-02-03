package com.kempf.uva;

import java.io.IOException;
import java.util.StringTokenizer;

class Main {

	void solve() {
		String input;
		StringTokenizer data;

		while ( ( input = Main.readln( 255 ) ) != null ) {
			data = new StringTokenizer( input );

		}
	}

	protected int[] readInts( int num ) {
		int[] ints = new int[ num ];

		String input = Main.readln( 1024 );
		StringTokenizer data = new StringTokenizer( input );
		for ( int i = 0; i < ints.length; ++i ) {
			ints[i] = Integer.parseInt( data.nextToken() );
		}
		
		return ints;
	}

	protected int readInt() {
		String input = Main.readln( 32 );
		StringTokenizer data = new StringTokenizer( input );
		return Integer.parseInt( data.nextToken() );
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
