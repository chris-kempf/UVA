package com.kempf.uva11475;

import junit.framework.TestCase;

public class TestMain extends TestCase {

	public void testIsPal() {
		Main main = new Main();

		assertTrue( main.isPal( 2, "xyz".toCharArray() ) );
		assertTrue( main.isPal( 0, "aa".toCharArray() ) );
		assertFalse( main.isPal( 1, "xyz".toCharArray() ) );
		assertTrue( main.isPal( 0, "aaa".toCharArray() ) );
		assertTrue( main.isPal( 1, "aaa".toCharArray() ) );
		assertTrue( main.isPal( 2, "aaa".toCharArray() ) );
	}
}
