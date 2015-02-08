package com.kempf.algo.perm;

import java.util.Collections;
import java.util.List;

import junit.framework.TestCase;

public class TestCapsNextToUppersStringComparator extends TestCase {

	public void test() {
		StringPermutationGeneratorDijkstra generator = new StringPermutationGeneratorDijkstra();
		List<String> perms = generator.getPermutations( "AaBb" );
		Collections.sort( perms, new CapsNextToUppersStringComparator() );

		for ( String s : perms ) {
			System.out.println( s );
		}
	}

}
