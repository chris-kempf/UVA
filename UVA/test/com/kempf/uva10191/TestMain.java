package com.kempf.uva10191;

import junit.framework.TestCase;

import com.kempf.uva10191.Main.Appt;

public class TestMain extends TestCase {

	public void testNonOverlapping() {
		Appt one = new Appt( 5, 10 );
		Appt two = new Appt( 2, 3 );

		assertFalse( one.overlaps( two ) );

		two = new Appt( 20, 30 );
		assertFalse( one.overlaps( two ) );
	}

	public void testSimpleOverlap() {
		Appt one = new Appt( 5, 10 );
		Appt two = new Appt( 9, 15 );

		assertTrue( one.overlaps( two ) );
		assertTrue( two.overlaps( one ) );
	}

	public void testTotalOverlap() {
		Appt one = new Appt( 10, 50 );
		Appt two = new Appt( 12, 25 );

		assertTrue( one.overlaps( two ) );
		assertTrue( two.overlaps( one ) );
	}

	public void testSelfOverlap() {
		Appt one = new Appt( 10, 50 );

		assertTrue( one.overlaps( one ) );
	}

	public void testCombine() {
		Appt one = new Appt( 10, 50 );
		Appt two = new Appt( 12, 25 );

		Appt combined = one.combine( two );
		assertEquals( 10, combined.getStart() );
		assertEquals( 50, combined.getEnd() );
	}

	public void testOverlappingCombine() {
		Appt one = new Appt( 5, 10 );
		Appt two = new Appt( 9, 15 );
		
		Appt combined = one.combine( two );
		assertEquals( 5, combined.getStart() );
		assertEquals( 15, combined.getEnd() );
	}
	
}
