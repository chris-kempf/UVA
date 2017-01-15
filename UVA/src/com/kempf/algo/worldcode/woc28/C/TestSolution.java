package com.kempf.algo.worldcode.woc28.C;

import static org.junit.Assert.assertEquals;

import org.junit.Test;

import com.kempf.algo.worldcode.woc28.C.Solution.DigitManager;
import com.kempf.algo.worldcode.woc28.C.Solution.Rule;
import com.kempf.algo.worldcode.woc28.C.Solution.RuleManager;

public class TestSolution {

	@Test
	public void testSimpleDigitManger() {
		DigitManager man = new DigitManager( "0123456789".toCharArray() );

		assertEquals( 1, man.nextIdx( 1, 0 ) );
		assertEquals( 2, man.nextIdx( 2, 0 ) );
		assertEquals( 2, man.nextIdx( 2, 1 ) );
		assertEquals( 9, man.nextIdx( 9, 1 ) );
		assertEquals( 9, man.nextIdx( 9, 8 ) );
		assertEquals( -1, man.nextIdx( 9, 9 ) );
		assertEquals( -1, man.nextIdx( 0, 0 ) );
	}

	@Test
	public void testMoreComplexDigitManger() {
		DigitManager man = new DigitManager( "800242465".toCharArray() );

		assertEquals( 1, man.nextIdx( 0, 0 ) );
		assertEquals( 2, man.nextIdx( 0, 1 ) );
		assertEquals( 4, man.nextIdx( 4, 3 ) );
		assertEquals( 6, man.nextIdx( 4, 4 ) );
		assertEquals( 8, man.nextIdx( 5, 4 ) );
		assertEquals( 8, man.nextIdx( 5, 7 ) );
		assertEquals( -1, man.nextIdx( 5, 8 ) );
		assertEquals( -1, man.nextIdx( 5, 10 ) );
	}

	@Test
	public void testRuleManager() {
		char[] r = "80024248365".toCharArray();
		DigitManager man = new DigitManager( r );
		RuleManager rules = new RuleManager();
		int best = -1;

		for ( Rule rule : rules.getRules( r[0] ) ) {
			int next = man.bestMatch( rule, 0 );

			if ( next != -1 ) {
				if ( best == -1 || next < best ) {
					best = next;
				}
			}
		}
		assertEquals( 2, best );
		
		best = -1;
		for ( Rule rule : rules.getRules( r[4] ) ) {
			int next = man.bestMatch( rule, 4 );

			if ( next != -1 ) {
				if ( best == -1 || next < best ) {
					best = next;
				}
			}
		}
		assertEquals( 6, best );
		
		best = -1;
		for ( Rule rule : rules.getRules( r[6] ) ) {
			int next = man.bestMatch( rule, 6 );

			if ( next != -1 ) {
				if ( best == -1 || next < best ) {
					best = next;
				}
			}
		}
		assertEquals( 8, best );
	}

}
