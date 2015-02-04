package com.kempf.algo.perm;

import java.util.ArrayList;
import java.util.List;

import junit.framework.TestCase;

/**
 * @author a140368 
 * born on - Feb 4, 2015
 */

public class JohnsonTrotterPermutationGeneratorTest extends TestCase {

	public void testSingleton() {
		int[] single = new int[] { 0 };
		PermutationGenerator generator = new JohnsonTrotterPermutationGenerator( single );

		assertFalse( generator.hasNextPermutation() );
	}

	public void testTwoElements() {
		int[] two = new int[] { 0, 1 };
		PermutationGenerator generator = new JohnsonTrotterPermutationGenerator( two );

		assertTrue( generator.hasNextPermutation() );

		Permutation expectedPermutation = new Permutation( new int[] { 1, 0 } );
		assertEquals( expectedPermutation, generator.nextPermutation() );
	}

	public void testThreeElements() {
		int[] two = new int[] { 0, 1, 2 };
		PermutationGenerator generator = new JohnsonTrotterPermutationGenerator( two );
		List<Permutation> threePerms = getAllThreePerms();
		int idx = 0;

		while ( generator.hasNextPermutation() ) {
			assertEquals( threePerms.get( idx++ ), generator.nextPermutation() );
		}
	}

	public void testNonStandardStart() {
		PermutationGenerator generator = new JohnsonTrotterPermutationGenerator( new int[] { 2, 1, 0 } );
		
		while ( generator.hasNextPermutation() ) {
			System.out.println( generator.nextPermutation() );
		}
	}

	public void nonTestABunchVisuallyToStandardOut() {
		PermutationGenerator generator = new JohnsonTrotterPermutationGenerator( new int[] { 0, 1, 2, 3, 4, 5 } );

		while ( generator.hasNextPermutation() ) {
			System.out.println( generator.nextPermutation() );
		}
	}

	private List<Permutation> getAllThreePerms() {
		List<Permutation> threePerms = new ArrayList<Permutation>();

		threePerms.add( new Permutation( new int[] { 0, 2, 1 } ) );
		threePerms.add( new Permutation( new int[] { 2, 0, 1 } ) );
		threePerms.add( new Permutation( new int[] { 2, 1, 0 } ) );
		threePerms.add( new Permutation( new int[] { 1, 2, 0 } ) );
		threePerms.add( new Permutation( new int[] { 1, 0, 2 } ) );

		return threePerms;
	}

}
