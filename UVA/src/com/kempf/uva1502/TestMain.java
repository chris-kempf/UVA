package com.kempf.uva1502;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertTrue;

import java.util.ArrayList;
import java.util.List;

import org.junit.Test;

import com.kempf.uva1502.Main.Trie;

public class TestMain {

	@Test
	public void testTrie() {
		Trie t = new Trie();
		List<Integer> ins = new ArrayList<Integer>();
		t.place( "a", 0, ins );
		assertTrue( ins.isEmpty() );

		ins.clear();
		t.place( "a", 1, ins );
		assertEquals( 1, ins.size() );

		ins.clear();
		t.place( "aa", 2, ins );
		assertEquals( 2, ins.size() );

		ins.clear();
		t.place( "b", 3, ins );
		assertEquals( 0, ins.size() );

		ins.clear();
		t.place( "aaaa", 4, ins );
		assertEquals( 3, ins.size() );
		
		ins.clear();
		t.place( "a", 5, ins );
		assertEquals( 2, ins.size() );
	}

}
