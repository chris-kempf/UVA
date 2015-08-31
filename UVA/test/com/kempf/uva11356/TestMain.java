package com.kempf.uva11356;

import junit.framework.TestCase;

import com.kempf.uva11356.Main.Date;

public class TestMain extends TestCase {

	public void testLeap() {
		Date date = new Date( "1984-December-30" );
		assertTrue( date.isLeapYear() );
		
		date = new Date( "2000-December-30" );
		assertTrue( date.isLeapYear() );
		
		date = new Date( "1900-December-30" );
		assertFalse( date.isLeapYear() );
	}

}
