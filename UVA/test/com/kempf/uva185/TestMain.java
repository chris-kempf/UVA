package com.kempf.uva185;

import java.util.Collections;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

import junit.framework.TestCase;

import com.kempf.uva185.Main.Substitution;
import com.kempf.uva185.Main.SubstitutionHelper;
import com.kempf.uva185.Main.SubstitutionManager;

public class TestMain extends TestCase {

	public void testSubstitution() {
		Substitution sub = new Substitution();
		assertEquals( 10, sub.unSubbedNumbers().size() );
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

	public void testSubHelper() {
		SubstitutionHelper helper = new SubstitutionHelper();

		Substitution sub = new Substitution();
		sub.addSub( 'M', 1 );
		Set<Character> leading = new HashSet<Character>();
		Set<Character> romans = new HashSet<Character>();
		List<Substitution> subList = helper.getValidSubs( sub, romans, leading );

		assertEquals( 0, subList.size() );

		romans.add( 'I' );
		romans.add( 'M' );
		subList = helper.getValidSubs( sub, romans, leading );
		assertEquals( 9, subList.size() );

		romans.add( 'V' );
		assertEquals( 72, helper.getValidSubs( sub, romans, leading ).size() );

		leading.add( 'V' );
		leading.add( 'I' );
		System.out.println( helper.getValidSubs( sub, romans, leading ).size() );
	}
}
