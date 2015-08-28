package com.kempf.uva335;

import junit.framework.TestCase;

public class TestMain extends TestCase {

	public void testNameMatch() {
		String add = "dsd.dsd.sd";
		String match = "dsadsd.dsd.sd";
		System.out.println( match.endsWith( add ) );
	}

}
