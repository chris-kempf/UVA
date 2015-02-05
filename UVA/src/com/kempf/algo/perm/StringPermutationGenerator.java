package com.kempf.algo.perm;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * @author a140368 
 * born on - Feb 5, 2015
 */

public class StringPermutationGenerator {

	public List<String> getPermutations( String stringToPermute ) {
		List<String> perms = new ArrayList<String>();
		perms.add( getStartingString( stringToPermute ) );

		return perms;
	}

	private String getStartingString( String stringToPermute ) {
		char[] cs = stringToPermute.toCharArray();
		Arrays.sort( cs );
		return new String( cs );
	}

	private static class PositionAndCharMaps {
		private Map<Integer, Character> idxToChar = new HashMap<Integer, Character>();
		private Map<Character, Integer> charToIdx = new HashMap<Character, Integer>();

		public PositionAndCharMaps( String startString ) {
			init( startString );
		}

		private void init( String startString ) {
			int nextIdx = 0;

			for ( char c : startString.toCharArray() ) {
				Integer idx = charToIdx.get( c );

				if ( idx == null ) {
					idx = nextIdx;
					++nextIdx;
					charToIdx.put( c, idx );
					idxToChar.put( idx, c );
				}
			}
		}
	}

}
