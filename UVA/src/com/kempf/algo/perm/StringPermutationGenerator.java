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
		String initialPermutation = getStartingString( stringToPermute );
		perms.add( initialPermutation );

		StringPermuationHelper permHelper = new StringPermuationHelper( initialPermutation );
		JohnsonTrotterPermutationGenerator generator = new JohnsonTrotterPermutationGenerator( permHelper.getInitialPermIndexArray() );
		while ( generator.hasNextPermutation() ) {
			perms.add( permHelper.getPermutation( generator.nextPermutation() ) );
		}

		return perms;
	}

	private String getStartingString( String stringToPermute ) {
		char[] cs = stringToPermute.toCharArray();
		Arrays.sort( cs );
		return new String( cs );
	}

	private static class StringPermuationHelper {
		private Map<Integer, Character> idxToChar = new HashMap<Integer, Character>();
		private Map<Character, Integer> charToIdx = new HashMap<Character, Integer>();
		private String startString;

		public StringPermuationHelper( String startString ) {
			this.startString = startString;

			init();
		}

		public int[] getInitialPermIndexArray() {
			int[] idx = new int[ startString.length() ];

			for ( int i = 0; i < idx.length; ++i ) {
				idx[i] = charToIdx.get( startString.charAt( i ) );
			}

			return idx;
		}

		public String getPermutation( Permutation permutation ) {
			StringBuilder buffer = new StringBuilder( 32 );

			for ( int idx : permutation.getPermIndices() ) {
				buffer.append( idxToChar.get( idx ) );
			}

			return buffer.toString();
		}

		private void init() {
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
