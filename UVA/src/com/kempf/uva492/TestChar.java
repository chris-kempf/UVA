package com.kempf.uva492;

public class TestChar {

	public static void main( String[] args ) {
		int letters = 0;

		for ( int i = 0; i < 250; ++i ) {
			if ( Character.isAlphabetic( (char) i ) ) {
				char c = (char) i;
				System.out.println( c );
				++letters;
			}
		}

		System.out.println( letters );
	}
}
