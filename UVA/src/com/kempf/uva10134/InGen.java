package com.kempf.uva10134;

import java.util.Random;

import com.kempf.uva10134.Main.COD;

public class InGen {
	private static final int CASES = 4;

	public static void main( String[] args ) {
		System.out.println( CASES );
		System.out.println();
		Random randy = new Random( System.currentTimeMillis() );
		COD[] cods = COD.values();

		for ( int i = 0; i < CASES; ++i ) {
			for ( int j = 0; j < 50; ++j ) {
				System.out.println( cods[randy.nextInt( 3 )] );
			}

			System.out.println();
		}
	}
}
