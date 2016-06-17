package com.kempf.uva1215;

import static org.junit.Assert.*;

import org.junit.Test;

import com.kempf.uva1215.Main.Cut;
import com.kempf.uva1215.Main.CutCounter;
import com.kempf.uva1215.Main.CutResults;

public class TestMain {

	@Test
	public void testCount1() {
		CutCounter left = new CutCounter();
		left.mark( 'a' );
		left.mark( 'z' );

		CutCounter right = new CutCounter();
		right.mark( 'a' );
		right.mark( 'z' );

		assertEquals( 0, left.cost( right ) );

		right.mark( 'b' );
		assertEquals( 1, left.cost( right ) );
	}

	@Test
	public void testCount2() {
		CutCounter left = new CutCounter();
		for ( int i = 0; i < 26; ++i ) {
			left.mark( (char) ( i + 'a' ) );
		}

		CutCounter right = new CutCounter();
		right.mark( 'a' );
		right.mark( 'z' );

		assertEquals( 24, left.cost( right ) );
	}

	@Test
	public void testCut1() {
		Cut c = new Cut( "abba", 0, 4 );
		assertEquals( 4, c.len() );

		CutResults res = CutResults.cut( c, 2 );
		assertEquals( 0, res.score() );

		c = new Cut( "aacdea", 0, 6 );
		res = CutResults.cut( c, 2 );
		assertEquals( 3, res.score() );

		res = CutResults.cut( c, 0 );
		assertEquals( 4, res.score() );

		res = CutResults.cut( c, 5 );
		assertEquals( 3, res.score() );
	}

	@Test
	public void testOverlap() {
		Cut c = new Cut( "abbafdffds", 3, 7 );
		assertTrue( c.overlaps( 3 ) );
		assertTrue( c.overlaps( 6 ) );
		assertFalse( c.overlaps( 0 ) );
		assertFalse( c.overlaps( 30 ) );
	}
}
