package com.kempf.uva10016;

import junit.framework.TestCase;

public class TestMain extends TestCase {

	public void testRowFlip() {
		int[][] sq = getSq( 5 );
		Main main = new Main();
		int[] top = copy( sq[0] );
		int[] bottom = copy( sq[4] );

		main.flipRows( sq, 0, 5 );
		assertTrue( arrayEq( top, sq[4] ) );
		assertTrue( arrayEq( bottom, sq[0] ) );
	}

	public void testColFlip() {
		int[][] sq = getSq( 5 );
		Main main = new Main();
		int left[] = getCols( 0, sq );
		int[] right = getCols( 4, sq );
		main.flipCols( sq, 0, 5 );

		assertTrue( arrayEq( left, getCols( 4, sq ) ) );
		assertTrue( arrayEq( right, getCols( 0, sq ) ) );
	}

	public void testHalfColFlip() {
		int[][] sq = getSq( 5 );
		Main main = new Main();
		main.flipHalfCols( sq, 0, 5 );

		assertEquals( 15, sq[1][0] );
		assertEquals( 10, sq[2][0] );
		assertEquals( 5, sq[3][0] );

		assertEquals( 19, sq[1][4] );
		assertEquals( 14, sq[2][4] );
		assertEquals( 9, sq[3][4] );
	}

	public void testHalfRowFlip() {
		int[][] sq = getSq( 5 );
		Main main = new Main();
		main.flipHalfRows( sq, 0, 5 );

		assertEquals( 3, sq[0][1] );
		assertEquals( 2, sq[0][2] );
		assertEquals( 1, sq[0][3] );

		assertEquals( 23, sq[4][1] );
		assertEquals( 22, sq[4][2] );
		assertEquals( 21, sq[4][3] );
	}

	public void testUpsideDownFlipOddNa() {
		int[][] sq = getSq( 5 );
		Main main = new Main();
		int[] top = copy( sq[0] );
		int[] bottom = copy( sq[4] );

		main.upsideDown( sq, 0, 5 );

		assertTrue( arrayEq( top, sq[4] ) );
		assertTrue( arrayEq( bottom, sq[0] ) );

		assertEquals( 15, sq[1][0] );
		assertEquals( 10, sq[2][0] );
		assertEquals( 5, sq[3][0] );

		assertEquals( 19, sq[1][4] );
		assertEquals( 14, sq[2][4] );
		assertEquals( 9, sq[3][4] );
	}

	public void testUpsideDownFlipOddNb() {
		int[][] sq = getSq( 5 );
		Main main = new Main();

		main.upsideDown( sq, 1, 5 );

		assertEquals( 16, sq[1][1] );
		assertEquals( 11, sq[2][1] );
		assertEquals( 6, sq[3][1] );

		assertEquals( 18, sq[1][3] );
		assertEquals( 13, sq[2][3] );
		assertEquals( 8, sq[3][3] );

		assertEquals( 17, sq[1][2] );
		assertEquals( 7, sq[3][2] );
	}

	public void testUpsideDownFlipEvenNa() {
		int[][] sq = getSq( 4 );
		Main main = new Main();
		int[] top = copy( sq[0] );
		int[] bottom = copy( sq[3] );

		main.upsideDown( sq, 0, 4 );

		assertTrue( arrayEq( top, sq[3] ) );
		assertTrue( arrayEq( bottom, sq[0] ) );

		assertEquals( 8, sq[1][0] );
		assertEquals( 4, sq[2][0] );

		assertEquals( 11, sq[1][3] );
		assertEquals( 7, sq[2][3] );
	}

	public void testUpsideDownFlipEvenNb() {
		int[][] sq = getSq( 4 );
		Main main = new Main();

		main.upsideDown( sq, 1, 4 );

		assertEquals( 9, sq[1][1] );
		assertEquals( 10, sq[1][2] );

		assertEquals( 5, sq[2][1] );
		assertEquals( 6, sq[2][2] );
	}

	public void testLeftRightFlipOddNa() {
		int[][] sq = getSq( 5 );
		Main main = new Main();
		int left[] = getCols( 0, sq );
		int[] right = getCols( 4, sq );

		main.leftRight( sq, 0, 5 );

		assertTrue( arrayEq( left, getCols( 4, sq ) ) );
		assertTrue( arrayEq( right, getCols( 0, sq ) ) );

		assertEquals( 3, sq[0][1] );
		assertEquals( 2, sq[0][2] );
		assertEquals( 1, sq[0][3] );

		assertEquals( 23, sq[4][1] );
		assertEquals( 22, sq[4][2] );
		assertEquals( 21, sq[4][3] );
	}

	public void testLeftRightFlipOddNb() {
		int[][] sq = getSq( 5 );
		Main main = new Main();

		main.leftRight( sq, 1, 5 );

		assertEquals( 1, sq[0][1] );
		assertEquals( 8, sq[1][1] );
		assertEquals( 13, sq[2][1] );
		assertEquals( 18, sq[3][1] );

		assertEquals( 6, sq[1][3] );
		assertEquals( 11, sq[2][3] );
		assertEquals( 16, sq[3][3] );

		assertEquals( 9, sq[1][4] );
		assertEquals( 14, sq[2][4] );
		assertEquals( 19, sq[3][4] );
	}

	public void testLeftRightFlipEvenNa() {
		int[][] sq = getSq( 4 );
		Main main = new Main();
		int left[] = getCols( 0, sq );
		int[] right = getCols( 3, sq );

		main.leftRight( sq, 0, 4 );

		assertTrue( arrayEq( left, getCols( 3, sq ) ) );
		assertTrue( arrayEq( right, getCols( 0, sq ) ) );

		assertEquals( 2, sq[0][1] );
		assertEquals( 1, sq[0][2] );

		assertEquals( 14, sq[3][1] );
		assertEquals( 13, sq[3][2] );
	}

	public void testLeftRightFlipEvenNb() {
		int[][] sq = getSq( 6 );
		Main main = new Main();

		main.leftRight( sq, 1, 6 );

		assertEquals( 10, sq[1][1] );
		assertEquals( 16, sq[2][1] );
		assertEquals( 22, sq[3][1] );
		assertEquals( 28, sq[4][1] );
	}

	public void testMainDiagFlip() {
		int[][] sq = getSq( 5 );
		Main main = new Main();

		main.mainDiag( sq, 0, 5 );

		assertEquals( 0, sq[0][0] );
		assertEquals( 5, sq[0][1] );
		assertEquals( 10, sq[0][2] );
		assertEquals( 15, sq[0][3] );
		assertEquals( 20, sq[0][4] );

		assertEquals( 1, sq[1][0] );
		assertEquals( 2, sq[2][0] );
		assertEquals( 3, sq[3][0] );
		assertEquals( 4, sq[4][0] );

		assertEquals( 9, sq[4][1] );
		assertEquals( 14, sq[4][2] );
		assertEquals( 19, sq[4][3] );
		assertEquals( 24, sq[4][4] );

		assertEquals( 21, sq[1][4] );
		assertEquals( 22, sq[2][4] );
		assertEquals( 23, sq[3][4] );
	}

	public void testInverseDiagFlip() {
		int[][] sq = getSq( 4 );
		Main main = new Main();

		main.inverseDiag( sq, 0, 4 );
		assertEquals( 15, sq[0][0] );
		assertEquals( 11, sq[0][1] );
		assertEquals( 7, sq[0][2] );
		assertEquals( 3, sq[0][3] );

		assertEquals( 2, sq[1][3] );
		assertEquals( 1, sq[2][3] );
		assertEquals( 0, sq[3][3] );

		assertEquals( 14, sq[1][0] );
		assertEquals( 13, sq[2][0] );
		assertEquals( 12, sq[3][0] );

		assertEquals( 8, sq[3][1] );
		assertEquals( 4, sq[3][2] );
	}

	private int[] getCols( int col, int[][] sq ) {
		int[] vals = new int[ sq.length ];

		for ( int r = 0; r < sq.length; ++r ) {
			vals[r] = sq[r][col];
		}
		return vals;
	}

	private int[] copy( int[] a ) {
		int[] copy = new int[ a.length ];
		System.arraycopy( a, 0, copy, 0, a.length );
		return copy;
	}

	private boolean arrayEq( int[] a, int[] b ) {
		if ( a.length != b.length ) {
			return false;
		}

		for ( int i = 0; i < a.length; ++i ) {
			if ( a[i] != b[i] ) {
				return false;
			}
		}

		return true;
	}

	private int[][] getSq( int N ) {
		int[][] sq = new int[ N ][ N ];

		for ( int i = 0; i < N * N; ++i ) {
			sq[i / N][i % N] = i;
		}

		return sq;
	}
}
