package com.kempf.uva;

public class Tester {

	public static void main( String[] args ) {
		String input = "D 3 4";
		//		input = "B 4 6";
		if ( input.matches( "^[D|B]\\s+\\d+\\s+\\d+" ) ) {
			System.out.println( "matched" );
		}

		String[] split = "fhg/jfl".split( "/" );
		System.out.println( split.length );
	}
}
