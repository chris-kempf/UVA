package com.kempf.uva169;

import junit.framework.TestCase;

import com.kempf.uva169.Main.WordLocation;

public class TestMain extends TestCase {

	public void testOverlap() {
		WordLocation loc1 = new WordLocation( 0, 5 );
		assertTrue( loc1.overlaps( new WordLocation( 2, 7 ) ) );
		assertTrue( loc1.overlaps( new WordLocation( 2, 3 ) ) );
		assertTrue( loc1.overlaps( new WordLocation( 5, 8 ) ) );
		assertFalse( loc1.overlaps( new WordLocation( 6, 8 ) ) );

		WordLocation loc2 = new WordLocation( 12, 18 );
		WordLocation loc3 = new WordLocation( 10, 19 );
		assertTrue( loc2.overlaps( loc3 ) );
		assertTrue( loc3.overlaps( loc2 ) );

		assertFalse( loc1.overlaps( loc2 ) );
		assertFalse( loc1.overlaps( loc3 ) );
	}
}
