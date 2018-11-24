package com.kempf.uva.graph2;

import static org.junit.Assert.assertFalse;
import static org.junit.Assert.assertTrue;

import org.junit.Test;

import com.kempf.uva.graph2.Main.DirectedGraph;
import com.kempf.uva.graph2.Main.KempfBitSet;

/**
 * @author anacharsis
 * @since Nov 24, 2015
 */

public class TestMain {

	@Test
	public void testCopyCtor() {
		KempfBitSet bitty = new KempfBitSet( 64 );
		bitty.setBit( 4 );
		assertTrue( bitty.isBitSet( 4 ) );

		KempfBitSet copy = new KempfBitSet( bitty );
		assertTrue( copy.isBitSet( 4 ) );
	}

	@Test
	public void testUnsetBit() {
		KempfBitSet bitty = new KempfBitSet( 64 );
		bitty.setBit( 4 );
		assertTrue( bitty.isBitSet( 4 ) );

		bitty.setBit( 8 );
		bitty.setBit( 12 );
		bitty.setBit( 33 );

		bitty.clearBit( 4 );
		assertFalse( bitty.isBitSet( 4 ) );
		assertTrue( bitty.isBitSet( 8 ) );
		assertTrue( bitty.isBitSet( 12 ) );
		assertTrue( bitty.isBitSet( 33 ) );
	}

	@Test
	public void testOr() {
		KempfBitSet bitty = loadBits( 256, 32, 196 );
		KempfBitSet smitty = loadBits( 256, 0, 30 );
		KempfBitSet nitty = KempfBitSet.or( bitty, smitty );

		for ( int i = 0; i <= 196; ++i ) {
			if ( i == 31 ) {
				assertFalse( nitty.isBitSet( i ) );
			} else {
				assertTrue( nitty.isBitSet( i ) );
			}
		}
	}

	@Test
	public void testAnd() {
		KempfBitSet bitty = loadBits( 256, 32, 196 );
		KempfBitSet smitty = loadBits( 256, 0, 32 );
		KempfBitSet nitty = KempfBitSet.and( bitty, smitty );

		assertTrue( nitty.isBitSet( 32 ) );
		for ( int i = 33; i < 200; ++i ) {
			assertFalse( nitty.isBitSet( i ) );
		}
	}

	@Test
	public void testGR() {
		DirectedGraph G = new DirectedGraph( 3 );
		G.addEdge( 0, 1 );
		G.addEdge( 0, 2 );
		G.addEdge( 2, 0 );

		DirectedGraph GR = DirectedGraph.GR( G );
		assertTrue( GR.haveEdge( 1, 0 ) );
		assertTrue( GR.haveEdge( 2, 0 ) );
		assertTrue( GR.haveEdge( 0, 2 ) );

		assertFalse( GR.haveEdge( 0, 1 ) );
	}

	protected KempfBitSet loadBits( int sz, int startBitSet, int endBitSet ) {
		KempfBitSet bitty = new KempfBitSet( sz );

		for ( int i = startBitSet; i <= endBitSet; ++i ) {
			bitty.setBit( i );
		}

		return bitty;
	}

}
