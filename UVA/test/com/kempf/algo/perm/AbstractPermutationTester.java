package com.kempf.algo.perm;

import java.util.ArrayList;
import java.util.List;

import junit.framework.TestCase;

import org.junit.Test;

public abstract class AbstractPermutationTester extends TestCase {

	protected abstract PermutationGenerator getGenerator( int[] indices );

	public void testSingleton() {
		int[] single = new int[] { 0 };
		PermutationGenerator generator = getGenerator( single );

		assertFalse( generator.hasNextPermutation() );
	}

	@Test
	public void testTwoElements() {
		int[] two = new int[] { 0, 1 };
		PermutationGenerator generator = getGenerator( two );

		assertTrue( generator.hasNextPermutation() );

		Permutation expectedPermutation = new Permutation( new int[] { 1, 0 } );
		assertEquals( expectedPermutation, generator.nextPermutation() );
	}

	@Test
	public void testThreeElements() {
		int[] two = new int[] { 0, 1, 2 };
		PermutationGenerator generator = getGenerator( two );
		List<Permutation> threePerms = getAllThreePerms();
		int idx = 0;

		while ( generator.hasNextPermutation() ) {
			Permutation expected = threePerms.get( idx++ );
			Permutation actual = generator.nextPermutation();
			assertEquals( expected, actual );
		}
	}

	@Test
//	public void testNonStandardStart() {
//		PermutationGenerator generator = getGenerator( new int[] { 0, 1, 2, 3 } );
//
//		while ( generator.hasNextPermutation() ) {
//			System.out.println( generator.nextPermutation() );
//		}
//	}

//	public void testABunchVisuallyToStandardOut() {
//		PermutationGenerator generator = getGenerator( new int[] { 0, 0, 0, 1 } );
//
//		while ( generator.hasNextPermutation() ) {
//			System.out.println( generator.nextPermutation() );
//		}
//	}

	public void testDoubles() {
		PermutationGenerator generator = getGenerator( new int[] { 0, 0, 1, 1 } );
		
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
