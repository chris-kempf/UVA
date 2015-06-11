package com.kempf.uva10703;

import junit.framework.TestCase;

import com.kempf.uva10703.Main.Square;

public class TestMain extends TestCase {

	public void testCoords() {
		Square sq = new Square( 4, 7, 7, 10 );
		assertEquals( 4, sq.getLeftX() );
		assertEquals( 7, sq.getRightX() );
		assertEquals( 7, sq.getLowerY() );
		assertEquals( 10, sq.getUpperY() );
	}

	public void testOverlap1() {
		Square sq1 = new Square( 4, 7, 14, 10 );
		Square sq2 = new Square( 8, 12, 19, 4 );
		assertTrue( sq1.overlaps( sq2 ) );
		assertTrue( sq2.overlaps( sq1 ) );
	}

	public void testOverlapArea1() {
		Square sq1 = new Square( 4, 7, 14, 10 );
		Square sq2 = new Square( 8, 12, 19, 4 );
		System.out.println( sq1.intersectionArea( sq2 ) );
		assertEquals( 36, sq1.intersectionArea( sq2 ) );
	}

	public void testOverlap2() {
		Square sq1 = new Square( 4, 7, 14, 10 );
		Square sq2 = new Square( 80, 120, 190, 40 );
		assertFalse( sq1.overlaps( sq2 ) );
		assertFalse( sq2.overlaps( sq1 ) );
	}

	public void testOverlapArea2() {
		Square sq1 = new Square( 4, 7, 14, 10 );
		Square sq2 = new Square( 80, 120, 190, 40 );
		assertEquals( 0, sq1.intersectionArea( sq2 ) );
	}

	public void testOverlap3() {
		Square sq1 = new Square( 2, 2, 3, 3 );
		Square sq2 = new Square( 1, 1, 5, 5 );
		assertTrue( sq1.overlaps( sq2 ) );
		assertTrue( sq2.overlaps( sq1 ) );
	}

	public void testOverlapArea3() {
		Square sq1 = new Square( 2, 2, 3, 3 );
		Square sq2 = new Square( 1, 1, 5, 5 );
		assertEquals( 1, sq1.intersectionArea( sq2 ) );
	}

	public void testOverlap4() {
		Square sq1 = new Square( 2, 5, 6, 4 );
		Square sq2 = new Square( 1, 1, 5, 5 );
		assertTrue( sq1.overlaps( sq2 ) );
		assertTrue( sq2.overlaps( sq1 ) );
	}

	public void testOverlap5() {
		Square sq1 = new Square( 2, 5, 6, 4 );
		Square sq2 = new Square( 1, 1, 5, 5 );
		assertTrue( sq1.overlaps( sq2 ) );
		assertTrue( sq2.overlaps( sq1 ) );
	}

	public void testOverlap6() {
		Square sq1 = new Square( 5, 5, 6, 8 );
		Square sq2 = new Square( 1, 1, 5, 5 );
		assertFalse( sq1.overlaps( sq2 ) );
		assertFalse( sq2.overlaps( sq1 ) );
	}
}
