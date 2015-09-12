package com.kempf.uva1230;

import java.util.Random;

public class InGen {

	//You can assume that 1 < x ,  n < 215 = 32768 , and  0 < y < 231 = 2147483648 . 
	public static void main( String[] args ) {
		Random randy = new Random( System.currentTimeMillis() );

		System.out.println( 100 );
		for ( int i = 0; i < 100; ++i ) {
			System.out.print( randy.nextInt( 32767 ) + 1 );
			System.out.print( " " );
			System.out.print( (long) ( randy.nextInt( 2147483647 - 1000000000 ) + 999999999 ) );
			System.out.print( " " );
			System.out.println( randy.nextInt( 32767 ) + 1 );
		}
	}

}
