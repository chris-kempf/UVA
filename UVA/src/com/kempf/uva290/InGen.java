package com.kempf.uva290;

import java.util.Random;

public class InGen {
	private static final char[] nums = "0123456789ABCDEF".toCharArray();

	public static void main( String[] args ) {
		int cases = Integer.parseInt( args[0] );
		Random randy = new Random( System.currentTimeMillis() );

		for ( int i = 0; i < cases; ++i ) {
			int len = randy.nextInt( 10 ) + 1;

			for ( int j = 0; j < len; ++j ) {
				System.out.print( nums[randy.nextInt( 15 )] );
			}

			System.out.println();
		}
	}

}
