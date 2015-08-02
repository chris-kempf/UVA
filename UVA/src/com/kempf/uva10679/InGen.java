package com.kempf.uva10679;

import java.util.Random;

public class InGen {

	public static void main( String[] args ) {
		Random random = new Random( System.currentTimeMillis() );
		StringBuilder buffer = new StringBuilder( 100000 );
		System.out.println( 10 );

		for ( int i = 0; i < 10; ++i ) {
			String str = next( 100000, random, buffer );
			System.out.println( str );

			int q = random.nextInt( 100 ) + 100;
			System.out.println( q );
			for ( int j = 0; j < q; ++j ) {
				System.out.println( next( random.nextInt( 500 ) + 1, random, buffer ) );
			}
		}
	}

	private static String next( int len, Random random, StringBuilder buffer ) {
		buffer.setLength( 0 );

		for ( int i = 0; i < len; ++i ) {
			buffer.append( (char) ( random.nextInt( 26 ) + 'a' ) );
		}

		return buffer.toString();
	}
}
