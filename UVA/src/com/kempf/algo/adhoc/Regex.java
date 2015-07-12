package com.kempf.algo.adhoc;

public class Regex {

	public static void main( String[] args ) {
		String bReg = "^[01]*$";

		System.out.println( "01011101010".matches( bReg ) );
		System.out.println( "11110000f".matches( bReg ) );
	}
}
