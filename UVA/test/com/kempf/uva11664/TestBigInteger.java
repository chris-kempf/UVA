package com.kempf.uva11664;

import java.math.BigInteger;

import junit.framework.TestCase;

public class TestBigInteger extends TestCase {

	public void testBitSet() {
		BigInteger inty = BigInteger.valueOf( 4 );
		assertFalse( inty.testBit( 0 ) );
		assertFalse( inty.testBit( 1 ) );
		assertTrue( inty.testBit( 2 ) );
		assertFalse( inty.testBit( 3 ) );
	}

}
