package com.kempf.algo.data;

import junit.framework.TestCase;

public class TestResizingArray extends TestCase {

	public void testStringArray() {
		ResizingArray<String> sar = new ResizingArray<String>();
		assertEquals( 0, sar.size() );
		sar.add( "add1" );
		sar.add( "add2" );
		assertEquals( 2, sar.size() );
		assertEquals( "add2", sar.get( 1 ) );
	}

	public void testInteger() {
		ResizingArray<Integer> sar = new ResizingArray<Integer>( 8 );
		for ( int i = 0; i < 128; ++i ) {
			sar.add( i );
		}

		for ( int i = 0; i < 128; ++i ) {
			assertEquals( 0, i - sar.get( i ) );
		}
	}

}
