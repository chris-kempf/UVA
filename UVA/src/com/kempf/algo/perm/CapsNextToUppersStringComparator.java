package com.kempf.algo.perm;

import java.util.Comparator;

public class CapsNextToUppersStringComparator implements Comparator<String> {

	private static int[] letterVals = new int[ 128 ];

	static {
		String alphabet = "abcdefghijklmnopqrstuvwxyz";
		for ( int i = 0; i < alphabet.length(); ++i ) {
			char lower = alphabet.charAt( i );
			char upper = Character.toUpperCase( lower );

			letterVals[upper] = 2 * i;
			letterVals[lower] = 2 * i + 1;
		}
	}

	@Override
	public int compare( String one, String two ) {
		char[] oneChar = one.toCharArray();
		char[] twoChar = two.toCharArray();

		for ( int i = 0; i < oneChar.length; ++i ) {
			int dif = letterVals[oneChar[i]] - letterVals[twoChar[i]];

			if ( dif != 0 ) {
				return dif;
			}
		}

		return 0;
	}

}
