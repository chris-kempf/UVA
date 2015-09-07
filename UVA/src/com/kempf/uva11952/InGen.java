package com.kempf.uva11952;

import java.util.Random;

public class InGen {
	private static final int CASES = 10000;
	private static final int MAX_RES = 20;

	public static void main( String[] args ) {
		Random random = new Random( System.currentTimeMillis() );
		System.out.println( CASES );

		for ( int i = 0; i < CASES; ++i ) {
			int a = random.nextInt( MAX_RES );
			int b = random.nextInt( MAX_RES );
			int c = random.nextInt( MAX_RES );

			System.out.println( "" + a + " + " + b + " = " + c );
		}
	}

}
