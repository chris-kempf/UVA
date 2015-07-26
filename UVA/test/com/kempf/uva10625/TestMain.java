package com.kempf.uva10625;

import junit.framework.TestCase;

import com.kempf.uva10625.Main.ExpansionSet;

public class TestMain extends TestCase {

	public void testExpansionSet() {
		ExpansionSet exp = new ExpansionSet( 'f', "fawk" );
		assertEquals( 3, exp.getExps().size() );

		exp = new ExpansionSet( 'f', "ffawk" );
		assertEquals( 4, exp.getExps().size() );
	}

}
