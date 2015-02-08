package com.kempf.algo.perm;

import java.util.List;

public class TestStringPermutationGeneratorEvens {
	
	public void testForPascalSort() {
		StringPermutationGeneratorEvens generator = new StringPermutationGeneratorEvens();

		List<String> perms = generator.getPermutations( "abcd" );

		for ( String perm : perms ) {
			System.out.println( perm );
		}
	}
}
