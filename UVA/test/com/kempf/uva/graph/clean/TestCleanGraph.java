package com.kempf.uva.graph.clean;

import static org.junit.Assert.assertEquals;

import org.junit.Test;

import com.kempf.uva.graph.clean.Main.Bag;

public class TestCleanGraph {

	@Test
	public void testBag() {
		Bag<Integer> b1 = new Bag<Integer>();
		b1.add( 1 );
		b1.add( 3 );
		b1.add( 5 );

	    assertEquals( 3, b1.size() );
	    
	    int sum = 0;
		for ( int b : b1 ) {
             sum += b;
		}
		
		assertEquals( 9, sum );
	}

}
