package com.kempf.algo.worldcode.week26.D;

import static org.junit.Assert.*;

import java.util.List;

import org.junit.Test;

import com.kempf.algo.worldcode.week26.D.Solution.Interval;

public class TestSolution {

	@Test
	public void testCut1() {
		Solution sol = new Solution( 6, new int[] { -7, -5, 0, 4, 5, 12 }, 2, 4 );
		List<Interval> ints = sol.cut();

		assertEquals( 4, ints.size() );
		assertEquals( 2, ints.get( 0 ).len() );
		assertTrue( ints.get( 0 ).canExtendLeft() );
		assertTrue( ints.get( 0 ).canExtendRight() );

		assertEquals( 4, ints.get( 1 ).len() );
		assertTrue( ints.get( 1 ).canExtendLeft() );
		assertFalse( ints.get( 1 ).canExtendRight() );

		assertEquals( 0, ints.get( 2 ).len() );
		assertFalse( ints.get( 2 ).canExtendLeft() );
		assertTrue( ints.get( 2 ).canExtendRight() );
	}

	@Test
	public void testCut2() {
		Solution sol = new Solution( 6, new int[] { -7, -4, 0, 4, 8, 11 }, 2, 4 );
		List<Interval> ints = sol.cut();

		assertEquals( 1, ints.size() );
		assertEquals( 18, ints.get( 0 ).len() );
		assertTrue( ints.get( 0 ).canExtendLeft() );
		assertTrue( ints.get( 0 ).canExtendRight() );
	}

}
