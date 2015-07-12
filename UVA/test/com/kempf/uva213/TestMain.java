package com.kempf.uva213;

import junit.framework.TestCase;

import com.kempf.uva213.Main.Cipher;
import com.kempf.uva213.Main.CipherKeyGen;

public class TestMain extends TestCase {

	public void testCipherKeyGen() {
		String[] keys = CipherKeyGen.keys( 1 );
		assertEquals( 1, keys.length );

		keys = CipherKeyGen.keys( 2 );
		assertEquals( 3, keys.length );

		keys = CipherKeyGen.keys( 3 );
		assertEquals( 7, keys.length );
		assertEquals( "000", keys[0] );
		assertEquals( "001", keys[1] );
		assertEquals( "010", keys[2] );
		assertEquals( "110", keys[6] );
	}

	public void testCipher() {
		Cipher c = new Cipher( "ABCDEFG" );
		assertEquals( 'A', c.getPlain( "0" ) );
		assertEquals( 'B', c.getPlain( "00" ) );
		assertEquals( 'C', c.getPlain( "01" ) );
		assertEquals( 'D', c.getPlain( "10" ) );
		assertEquals( 'E', c.getPlain( "000" ) );
		assertEquals( 'F', c.getPlain( "001" ) );
		assertEquals( 'G', c.getPlain( "010" ) );
	}
}
