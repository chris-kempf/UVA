package com.kempf.algo.perm;

import java.util.List;

import junit.framework.TestCase;

/**
 * @author anacharsis 
 * born on - Feb 5, 2015
 */

public class TestStringPermutationGeneratorDijkstra extends TestCase {

	public void testSingle() {
		StringPermutationGeneratorDijkstra generator = new StringPermutationGeneratorDijkstra();
		assertEquals( 1, generator.getPermutations( "a" ).size() );
		assertEquals( 2, generator.getPermutations( "ab" ).size() );
		assertEquals( 1, generator.getPermutations( "aa" ).size() );
		assertEquals( 1, generator.getPermutations( "aaaaaaaaaaaaaaa" ).size() );

		assertEquals( 6, generator.getPermutations( "abc" ).size() );
		assertEquals( 24, generator.getPermutations( "abcd" ).size() );
		assertEquals( 120, generator.getPermutations( "abcde" ).size() );
	}

	public void testForPascalSort() {
		StringPermutationGeneratorDijkstra generator = new StringPermutationGeneratorDijkstra();

		List<String> perms = generator.getPermutations( "abcd" );

		for ( String perm : perms ) {
			System.out.println( perm );
		}
	}

}
