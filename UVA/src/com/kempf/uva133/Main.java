package com.kempf.uva133;

import java.io.IOException;
import java.util.HashSet;
import java.util.Set;
import java.util.StringTokenizer;

class Main {
	private static final int UNSET = -1;
	private static final int COUNTER = 1;
	private static final int CLOCK = -1;

	void solve() {
		while ( true ) {
			int[] nkm = readInts( 3 );

			if ( nkm[0] == 0 && nkm[1] == 0 && nkm[2] == 0 ) {
				break;
			}

			countOff( nkm[0], nkm[1], nkm[2] );
		}
	}

	private void countOff( int n, int k, int m ) {
		int[] dole = loadQueue( n );
		long mIdx = m * n + ( n - 1 );
		long kIdx = 0;
		Set<Integer> processed = new HashSet<Integer>();

		while ( processed.size() != n ) {
			kIdx = count( dole, kIdx, COUNTER, k );
			mIdx = count( dole, mIdx, CLOCK, m );

			int adjK = getAdjustedIdx( kIdx, n );
			int adjM = getAdjustedIdx( mIdx, n );

			int kCasualty = dole[adjK];
			int mCasualty = dole[adjM];
			dole[adjK] = UNSET;
			dole[adjM] = UNSET;

			processed.add( kCasualty );
			processed.add( mCasualty );

			if ( adjK != adjM ) {
				System.out.printf( "%3d %3d", kCasualty, mCasualty );
			} else {
				System.out.printf( "%3d", kCasualty );
			}

			if ( processed.size() != n ) {
				System.out.print( ',' );
			}
		}

		System.out.println( "" );
	}

	private long count( int[] queue, long idx, int delta, int numToCount ) {
		int seen = 0;

		while ( seen < numToCount ) {
			if ( queue[getAdjustedIdx( idx, queue.length )] != UNSET ) {
				++seen;
			}

			idx += delta;
		}

		idx -= delta;
		return idx;
	}

	private int getAdjustedIdx( long raw, int n ) {
		return (int) ( Math.abs( raw ) % n );
	}

	private int[] loadQueue( int n ) {
		int[] dole = new int[ n ];

		for ( int i = 0; i < n; ++i ) {
			dole[i] = i + 1;
		}

		return dole;
	}

	private int[] loadQueue2( int n ) {
		int[] dole = new int[ n ];

		for ( int i = 0; i < n; ++i ) {
			dole[i] = n - i;
		}

		return dole;
	}

	protected int[] readInts( int num ) {
		int[] ints = new int[ num ];
		String input = null;
		
		do {
			input = Main.readln( 1024 );
		} while ( input == null || input.trim().isEmpty() );
		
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
