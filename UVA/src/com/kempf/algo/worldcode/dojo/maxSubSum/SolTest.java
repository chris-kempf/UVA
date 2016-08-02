package com.kempf.algo.worldcode.dojo.maxSubSum;

public class SolTest {

	public static void main( String[] args ) {
		for ( int i = 0; i < 100; ++i ) {
			cts( i );
		}
	}

	private static void cts( int els ) {
		int[] cts = new int[ els ];

		for ( int len = 1; len <= els; ++len ) {
			for ( int i = 0; i <= els - len; ++i ) {
				for ( int j = 0; j < len; ++j ) {
					++cts[i + j];
				}
			}
		}

		print( cts );
	}

	private static void print( int[] cts ) {
		for ( int i = 0; i < cts.length; ++i ) {
			System.out.print( cts[i] + " " );
		}

		System.out.println();
	}

}
