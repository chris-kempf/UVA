package com.kempf.uva538;

import java.util.Random;

public class InGen {

	private static String[] names = new String[] { "A", "B", "C", "D", "E", "F", "G", "H", "I", "J", "K", "L", "M", "N", "O", "P", "Q", "R", "S",
			"T", "U", "V", "W", "X" };

	public static void main( String[] args ) {
		Random randy = new Random( System.currentTimeMillis() );
		int trav = randy.nextInt( 11 ) + 10;
		int trans = randy.nextInt( 500 ) + 500;

		System.out.println( trav + " " + trans );
		for ( int i = 0; i < trav; ++i ) {
			System.out.println( names[i] );
		}

		for ( int i = 0; i < trans; ++i ) {
			System.out.println( names[randy.nextInt( trav )] + " " + names[randy.nextInt( trav )] + " " + randy.nextInt( 10000 ) );
		}
	}

}
