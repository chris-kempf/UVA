package com.kempf.uva594;

import junit.framework.TestCase;

/**
 * @author anacharsis 
 * born on - Jun 11, 2015
 */

public class TestMain extends TestCase {

	public void testRep() {
		Main main = new Main();

		char[] rep = main.get32bitRep( 56 );
		assertEquals( '1', rep[28] );
		assertEquals( '1', rep[27] );
		assertEquals( '1', rep[26] );
		assertEquals( '0', rep[29] );
	}

	public void testAdd1() {
		Main main = new Main();
		char[] rep = main.get32bitRep( 0 );
		char[] add = main.addOne( rep );
		assertEquals( '1', add[31] );

		for ( int i = 30; i >= 0; --i ) {
			assertEquals( '0', add[i] );
		}
	}

	public void testAdd2() {
		Main main = new Main();
		char[] rep = main.get32bitRep( 15 );
		char[] add = main.addOne( rep );
		assertEquals( '1', add[27] );

		for ( int i = 31; i >= 0; --i ) {
			if ( i != 27 ) {
				assertEquals( '0', add[i] );
			}
		}
	}

	public void testFlip() {
		Main main = new Main();
		char[] rep = new char[ 32 ];
		for ( int i = 0; i < rep.length; ++i ) {
			if ( i % 2 == 0 ) {
				rep[i] = '1';
			}
		}

		char[] flipped = main.flip( rep );
		for ( int i = 1; i < rep.length; i += 2 ) {
			assertEquals( '1', flipped[i] );
		}
	}

	public void testTwosComp() {
		Main main = new Main();
		char[] rep = main.get32bitRep( -1 );
		for ( int i = 0; i < rep.length; ++i ) {
			assertEquals( '1', rep[i] );
		}
	}
}
