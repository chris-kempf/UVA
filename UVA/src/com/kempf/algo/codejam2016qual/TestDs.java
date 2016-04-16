package com.kempf.algo.codejam2016qual;

import static org.junit.Assert.*;

import org.junit.Test;

public class TestDs {

	//	toTheLeftOnLevel( int idx, int level, int len, int comp ) {
	@Test
	public void testLevelEven() {
		Ds d = new Ds();

		assertEquals( 16, d.toTheLeftOnLevel( 1, 0, 4, 3 ) );
		assertEquals( 32, d.toTheLeftOnLevel( 2, 0, 4, 3 ) );
		assertEquals( 48, d.toTheLeftOnLevel( 3, 0, 4, 3 ) );
	}
	
	@Test
	public void test323() {
		Ds d = new Ds();
		System.out.println( Long.MAX_VALUE );

		assertEquals( 3, d.toTheLeftOnLevel( 1, 0, 3, 2 ) );
	}
	
	@Test
	public void testLevelOdd() {
		Ds d = new Ds();

		assertEquals( 3, d.toTheLeftOnLevel( 1, 2, 3, 4 ) );
		assertEquals( 9, d.toTheLeftOnLevel( 1, 1, 3, 4 ) );
		assertEquals( 27, d.toTheLeftOnLevel( 1, 0, 3, 4 ) );
		assertEquals( 32, d.toTheLeftOnLevel( 2, 0, 4, 3 ) );
	}
}
