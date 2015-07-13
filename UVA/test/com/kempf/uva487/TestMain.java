package com.kempf.uva487;

import java.util.Arrays;

import junit.framework.TestCase;

import com.kempf.uva487.Main.LengthThenAsciibetical;

public class TestMain extends TestCase {

	public void testComp() {
		String[] words = new String[] { "abcd", "bcde", "abc", "bcd", "cde" };
		Arrays.sort( words, new LengthThenAsciibetical() );
		assertEquals( "abc", words[0] );
		assertEquals( "abcd", words[3] );
		assertEquals( "bcde", words[4] );
	}
}
