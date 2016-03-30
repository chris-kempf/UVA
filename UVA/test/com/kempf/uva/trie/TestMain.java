package com.kempf.uva.trie;

import static org.junit.Assert.*;

import org.junit.Test;

import com.kempf.uva.trie.Main.Trie;

public class TestMain {

	@Test
	public void testTrie() {
		Trie t = new Trie();
		assertEquals( 3, t.insert( "aaa", 3 ) );
		assertEquals( 6, t.insert( "aaa", 3 ) );
		assertEquals( 9, t.insert( "aaa", 3 ) );
		
		assertEquals( 3, t.insert( "aa", 3 ) );
		assertEquals( 15, t.insert( "aaa", 3 ) );
		
		assertEquals( 3, t.insert( "bbbbbbbbbbbbbbbb", 3 ) );
	}

}
