package com.kempf.uva10430;

import java.math.BigInteger;
import java.util.Scanner;

public class Main {

	public static void main( String args[] ) {
		System.out.println( "Dear GOD, Pardon Me" );
		BigInteger T;
		BigInteger N;
		
		boolean printedOne = false;
		Scanner input = new Scanner( System.in );

		while ( input.hasNextBigInteger() ) {
			T = input.nextBigInteger();
			N = input.nextBigInteger();

			if ( printedOne ) {
				System.out.println();
			}

			BigInteger x = BigInteger.ONE;
			BigInteger k = T;
			for ( int i = 1; i < N.intValue(); i++ ) {
				x = x.add( k );
				k = k.multiply( T );
			}

			System.out.println( "X = " + x.toString() );
			System.out.println( "K = " + k.toString() );
			printedOne = true;
		}
	}

}
