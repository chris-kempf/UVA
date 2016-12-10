package com.kempf.uva.sieve;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class Sieve {
	private static final int L1D_CACHE_SIZE = 32768;

	public int countPrimes( int limit ) {
		return countPrimes( limit, L1D_CACHE_SIZE );
	}

	public int countPrimes( int limit, int cacheSize ) {
		int maxFactor = (int) Math.ceil( Math.sqrt( limit ) );
		int segmentSize = Math.max( maxFactor, cacheSize );
		byte[] smallPrimes = new byte[ maxFactor + 1 ];
		Arrays.fill( smallPrimes, (byte) 1 );

		for ( int i = 2; i * i <= maxFactor; ++i ) {
			if ( smallPrimes[i] == 1 ) {
				for ( int j = i + i; j <= maxFactor; j += i ) {
					smallPrimes[j] = 0;
				}
			}
		}

		byte[] sieve = new byte[ segmentSize ];
		List<Integer> primes = new ArrayList<Integer>();
		List<Integer> next = new ArrayList<Integer>();

		int s = 3;
		int n = 3;
		for ( int lo = 0; lo <= limit; lo += segmentSize ) {
			Arrays.fill( sieve, (byte) 1 );
			int hi = Math.min( lo + segmentSize - 1, limit );

		}

		return 0;
	}

	private int getL1dCacheSize() {
		return L1D_CACHE_SIZE;
	}

	public static void main( String[] args ) {
		if ( args.length == 0 ) {
			long s = System.nanoTime();
			System.out.println( new Sieve().countPrimes( 1000000000 ) );

			System.out.println( System.nanoTime() - s );
		} else {
			System.out.println( new Sieve().countPrimes( Integer.parseInt( args[0] ) ) );
		}
	}

}
