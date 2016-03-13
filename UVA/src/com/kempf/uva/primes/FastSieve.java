package com.kempf.uva.primes;

import java.util.Arrays;

public class FastSieve {
	private static int MAXSIEVE = 100000000;
	private static int MAXSIEVEHALF = MAXSIEVE / 2;
	private static int MAXSQRT = 5000; // // sqrt(MAXSIEVE)/2
	private static byte[] ps = new byte[ MAXSIEVE / 16 + 2 ];

	private static boolean isPrime( int n ) {
		return ( ps[( n ) >> 4] & ( 1 << ( ( ( n ) >> 1 ) & 7 ) ) ) > 0; // Works when n is odd
	}

	static {
		ps[0] = (byte) 0xFE;
		Arrays.fill( ps, (byte) 255 );

		for ( int i = 1; i < MAXSQRT; i++ ) {
			if ( ( ps[i >> 3] & ( 1 << ( i & 7 ) ) ) > 0 ) {
				for ( int j = i + i + i + 1; j < MAXSIEVEHALF; j += i + i + 1 ) {
					ps[j >> 3] &= ~( 1 << ( j & 7 ) );
				}
			}
		}
	}

	public static void main( String[] args ) {
		for ( int i = 3; i < 100; i += 2 ) {
			if ( isPrime( i ) ) {
				System.out.println( i );
			}
		}
	}

}
