package com.kempf.uva10446;

import java.util.Random;


public class InGen {
	private static final int CASES = 20;
	private static Random randy = new Random( System.currentTimeMillis() );

	public static void main( String[] args ) {
		 for ( int i = -4; i <= 60; ++i ) {
//			 for ( int b = )
		 }
	}

	private static int intInRange( int lo, int hi ) {
		return randy.nextInt( hi - lo ) + lo;
	}

}
