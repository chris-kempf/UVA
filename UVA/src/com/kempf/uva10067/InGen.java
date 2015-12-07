package com.kempf.uva10067;

import java.util.Random;

public class InGen {
	private static final int CASES = 25;
	private static Random randy = new Random( System.currentTimeMillis() );

	public static void main( String[] args ) {
		System.out.println( CASES );

		for ( int i = 0; i < CASES; ++i ) {
			if ( i > 0 ) {
				System.out.println();
			}
			
			int s = randy.nextInt( 10000 );
			print( s );
			int t = randy.nextInt( 10000 );
			print( t );

			int Q = randy.nextInt( 1000 );
			System.out.println( Q );
			for ( int q = 0; q < Q; ++q ) {
				print( randy.nextInt( 10000 ) );
			}
		}
	}

	private static void print( int N ) {
		char[] n = new char[ 4 ];
		char[] Ns = String.valueOf( N ).toCharArray();
		int idx = Ns.length - 1;

		for ( int i = 3; i >= 0; --i ) {
			char next = idx >= 0 ? Ns[idx] : '0';
			n[i] = next;
			--idx;
		}

		for ( int i = 0; i < 4; ++i ) {
			System.out.print( n[i] );
			if ( i < 3 ) {
				System.out.print( ' ' );
			}
		}

		System.out.println();
	}

	private static int intInRange( int lo, int hi ) {
		return randy.nextInt( hi - lo ) + lo;
	}

}
