package com.kempf.uva1215;

import java.util.HashSet;
import java.util.Random;
import java.util.Set;

public class InGen {
	private static final int CASES = 20;
	private static Random randy = new Random( System.currentTimeMillis() );
	private static StringBuilder buffer = new StringBuilder( 5000 );

	public static void main( String[] args ) {
		System.out.println( CASES );
		Set<Integer> ks = new HashSet<Integer>();

		for ( int i = 0; i < CASES; ++i ) {
			ks.clear();
			int len = intInRange( 100, 10000 );
			int k = intInRange( 1, len >= 1000 ? 1000 : len );
			System.out.println( k );

			for ( int j = 0; j < k; ++j ) {
				int nextK = randy.nextInt( len );
				if ( ks.contains( nextK ) ) {
					--j;
				} else {
					if ( j > 0 ) {
						System.out.print( ' ' );
					}
					System.out.print( nextK );
					ks.add( nextK );
				}
			}

			System.out.println();
			System.out.println( nextStr( len ) );
		}
	}

	private static String nextStr( int len ) {
		buffer.setLength( 0 );

		for ( int i = 0; i < len; ++i ) {
			buffer.append( (char) ( randy.nextInt( 26 ) + 'a' ) );
		}

		return buffer.toString();
	}

	private static int intInRange( int lo, int hi ) {
		return randy.nextInt( hi - lo + 1 ) + lo;
	}

}
