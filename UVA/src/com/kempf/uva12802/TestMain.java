package com.kempf.uva12802;

import static org.junit.Assert.*;

import org.junit.Test;

public class TestMain {

	@Test
	public void testPP() {
		Main m = new Main();
		
		assertTrue( m.isPalPrime( 3 ) );
		assertTrue( m.isPalPrime( 5 ) );
		assertTrue( m.isPalPrime( 7 ) );
		assertTrue( m.isPalPrime( 11 ) );
		
		assertFalse( m.isPalPrime( 17 ) );
		assertFalse( m.isPalPrime( 13 ) );
	}

}
