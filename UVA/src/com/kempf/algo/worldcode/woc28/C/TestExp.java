package com.kempf.algo.worldcode.woc28.C;

import java.math.BigInteger;

public class TestExp {
	private static final int MOD = 1000000007;
	private static final BigInteger MOD_I = BigInteger.valueOf( MOD );
	private static final BigInteger TWO = BigInteger.valueOf( 2 );

	public static void main( String[] kempf ) {
		//		BigInteger b = new BigInteger( "99999999999999999999999999999999999999999999999999999999999999999999999999999999999999999999999999" );
		//		System.out.println( huge().modPow( BigInteger.valueOf( 2 ), MOD_I ) );
		pair();
	}

	private static void pair() {
		int[] bs = biggies( 200000 );
		System.out.println( "done biggie" );
		int[] is = inties( 200000 );
		System.out.println( "done inty" );

		//		for ( int i = 0; i < bs.length; ++i ) {
		//			System.out.println( bs[i] + "\t" + is[i] );
		//		}
	}

	private static int[] inties( int N ) {
		int[] is = new int[ N ];
		int pow = 1;

		for ( int i = 0; i < is.length; ++i ) {
			is[i] = pow;
			pow *= 2;
			pow %= MOD;
		}

		return is;
	}

	private static int[] biggies( int N ) {
		int[] bs = new int[ N ];
		BigInteger pow = BigInteger.ONE;

		for ( int i = 0; i < bs.length; ++i ) {
			bs[i] = pow.mod( MOD_I ).intValue();
			pow = pow.multiply( TWO );
		}

		return bs;
	}

	private static BigInteger huge() {
		StringBuilder buffer = new StringBuilder( 200000 );

		while ( buffer.length() < 200000 ) {
			buffer.append( "999999999999999999999999999999999999999999999999999999999999999999999999999999999999999999999999999999999999999" );
		}

		return new BigInteger( buffer.toString() );
	}
}
