package com.kempf.algo.data;

import junit.framework.TestCase;

public class TestKempfBitSet extends TestCase {

	public void testCapacity() {
		KempfBitSet bitty = new KempfBitSet( 2 );
		assertEquals( 64, bitty.getCapacity() );
	}

	public void testSetting() {
		KempfBitSet bitty = new KempfBitSet( 2 );
		bitty.setBit( 5 );
		bitty.setBit( 32 );
		assertTrue( bitty.isBitSet( 5 ) );
		assertTrue( bitty.isBitSet( 32 ) );
		assertFalse( bitty.isBitSet( 3 ) );
	}

	public void testClear() {
		KempfBitSet bitty = new KempfBitSet( 2 );
		bitty.setBit( 5 );
		assertTrue( bitty.isBitSet( 5 ) );
		bitty.clear();
		assertFalse( bitty.isBitSet( 5 ) );
	}

	public void testHuge() {
		KempfBitSet bitty = new KempfBitSet( 32000 );
		bitty.setBit( 1024 );
		bitty.setBit( 2047 );
		bitty.setBit( 10000 );
		assertTrue( bitty.isBitSet( 1024 ) );
		assertTrue( bitty.isBitSet( 2047 ) );
		assertTrue( bitty.isBitSet( 10000 ) );
		assertFalse( bitty.isBitSet( 31999 ) );
	}
}
