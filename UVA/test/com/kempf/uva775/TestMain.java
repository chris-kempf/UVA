package com.kempf.uva775;

import junit.framework.TestCase;

import com.kempf.uva775.Main.KempfBitSet;

public class TestMain extends TestCase {

	public void testBitSet() {
		KempfBitSet bittie = new KempfBitSet( 256 );

		bittie.setBit( 12 );
		bittie.setBit( 29 );
		bittie.setBit( 57 );

		assertTrue( bittie.isBitSet( 12 ) );
		assertTrue( bittie.isBitSet( 29 ) );

		bittie.clearBit( 12 );
		assertFalse( bittie.isBitSet( 12 ) );
	}
}
