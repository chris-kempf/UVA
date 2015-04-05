package com.kempf.uva10855;

import junit.framework.TestCase;

public class TestMain extends TestCase {

	public void testRotation3() {
		char[][] grid = getGrid( 3 );
		Main main = new Main();

		char[][] rot = main.rotate90( grid );
		assertEquals( "GDA", new String( rot[0] ) );
		assertEquals( "HEB", new String( rot[1] ) );
		assertEquals( "IFC", new String( rot[2] ) );
	}

	public void testRotation4() {
		char[][] grid = getGrid( 4 );
		Main main = new Main();

		char[][] rot = main.rotate90( grid );
		assertEquals( "MIEA", new String( rot[0] ) );
		assertEquals( "NJFB", new String( rot[1] ) );
		assertEquals( "OKGC", new String( rot[2] ) );
		assertEquals( "PLHD", new String( rot[3] ) );
	}
	
	private char[][] getGrid( int N ) {
		char[][] grid = new char[ N ][ N ];
		int charCount = N * N;

		for ( int i = 0; i < charCount; ++i ) {
			char c = (char) ( 'A' + ( i % 26 ) );
			grid[i / N][i % N] = c;
		}

		return grid;
	}
}
