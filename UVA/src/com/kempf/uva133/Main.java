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
		int mIdx = n - 1;
		int kIdx = 0;
		Set<Integer> processed = new HashSet<Integer>();
		StringBuilder buffer = new StringBuilder( 256 );

		while ( processed.size() != n ) {
			kIdx = count( dole, kIdx, COUNTER, k );
			mIdx = count( dole, mIdx, CLOCK, m );

			int kCasualty = dole[kIdx];
			int mCasualty = dole[mIdx];
			dole[kIdx] = UNSET;
			dole[mIdx] = UNSET;

			processed.add( kCasualty );
			processed.add( mCasualty );

			if ( kIdx != mIdx ) {
				buffer.append( String.format( "%3d%3d", kCasualty, mCasualty ) );
			} else {
				buffer.append( String.format( "%3d", kCasualty ) );
			}

			if ( processed.size() != n ) {
				buffer.append( ',' );
			}
		}

		System.out.println( buffer.toString() );
	}

	private int count( int[] queue, int idx, int delta, int numToCount ) {
		int seen = 0;

		while ( seen < numToCount ) {
			if ( queue[idx] != UNSET ) {
				++seen;
			}

			idx += delta;

			if ( idx == -1 ) {
				idx = queue.length - 1;
			}

			if ( idx == queue.length ) {
				idx = 0;
			}
		}

		idx -= delta;

		if ( idx == -1 ) {
			idx = queue.length - 1;
		}

		if ( idx == queue.length ) {
			idx = 0;
		}

		return idx;
	}

	private int[] loadQueue( int n ) {
		int[] dole = new int[ n ];

		for ( int i = 0; i < n; ++i ) {
			dole[i] = i + 1;
		}

		return dole;
	}

	protected int[] readInts( int num ) {
		int[] ints = new int[ num ];
		String input = null;

		do {
			input = Main.readln( 4096 );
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
