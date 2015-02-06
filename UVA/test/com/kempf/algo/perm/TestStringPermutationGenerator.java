package com.kempf.algo.perm;

import java.util.List;

import junit.framework.TestCase;

/**
 * @author a140368 
 * born on - Feb 5, 2015
 */

public class TestStringPermutationGenerator extends TestCase {

	public void testSingle() {
		StringPermutationGenerator generator = new StringPermutationGenerator();
		assertEquals( 1, generator.getPermutations( "a" ).size() );
		assertEquals( 2, generator.getPermutations( "ab" ).size() );
		assertEquals( 1, generator.getPermutations( "aa" ).size() );
		assertEquals( 1, generator.getPermutations( "aaaaaaaaaaaaaaa" ).size() );

		assertEquals( 6, generator.getPermutations( "abc" ).size() );
		assertEquals( 24, generator.getPermutations( "abcd" ).size() );
		assertEquals( 120, generator.getPermutations( "abcde" ).size() );
	}

	public void testMoreComplicated() {
		StringPermutationGenerator generator = new StringPermutationGenerator();
		List<String> perms = generator.getPermutations( "AAbb" );

		for ( String perm : perms ) {
			System.out.println( perm );
		}
		assertEquals( 6, generator.getPermutations( "AAbb" ).size() );
	}

}
