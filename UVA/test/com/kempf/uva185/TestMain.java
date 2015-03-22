package com.kempf.uva185;

import junit.framework.TestCase;

import com.kempf.uva185.Main.Substitution;
import com.kempf.uva185.Main.SubstitutionManager;

public class TestMain extends TestCase {

	public void testSubstitution() {
		Substitution sub = new Substitution();
		assertEquals( 10, sub.unSubbed().size() );
		assertEquals( 0, sub.getSub( (char) 0 ) );

		sub.addSub( 'I', 2 );
		assertEquals( 2, sub.getSub( 'I' ) );
	}

	public void testSubManager() {
		SubstitutionManager manager = new SubstitutionManager( "XX", "XX", "MXC" );
		Substitution sub = new Substitution();
		sub.addSub( 'M', 1 );
		sub.addSub( 'X', 9 );
		sub.addSub( 'C', 8 );

		assertTrue( manager.validForSub( sub ) );
	}

	public void testSubManagerTwo() {
		SubstitutionManager manager = new SubstitutionManager( "X", "X", "X" );
		Substitution sub = new Substitution();
		sub.addSub( 'X', 1 );
		
		assertFalse( manager.validForSub( sub ) );
	}

}
