package com.kempf.uva166;

import java.io.IOException;
import java.util.StringTokenizer;

class Main {
	private static int[] VALUES = new int[] { 5, 10, 20, 50, 100, 200 };

	void solve() {
		String input;
		StringTokenizer data;

		while ( ( input = Main.readln( 255 ) ) != null ) {
			int[] ints = new int[ 6 ];

			data = new StringTokenizer( input );
			for ( int i = 0; i < ints.length; ++i ) {
				ints[i] = Integer.parseInt( data.nextToken() );
			}

			if ( allZeros( ints ) ) {
				break;
			}

			makeChange( ints, (int) Math.round( Double.parseDouble( data.nextToken() ) * 100 ) );

			int coins = 0;
			System.out.println( String.format( "%3d", coins ) );
		}
	}

	private boolean allZeros( int[] is ) {
		for ( int i : is ) {
			if ( i != 0 ) {
				return false;
			}
		}

		return true;
	}

	private int makeChange( int[] available, int target ) {
		int coins = 0;

		for ( int cIdx = VALUES.length - 1; cIdx >= 0; --cIdx ) {
			int curDenom = VALUES[cIdx];

			if ( target >= curDenom && available[cIdx] > 0 ) {
				int needed = target / curDenom;
				int used = available[cIdx] >= needed ? needed : available[cIdx];

				target -= used * curDenom;
				coins += used;
			}
		}

		return coins;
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
