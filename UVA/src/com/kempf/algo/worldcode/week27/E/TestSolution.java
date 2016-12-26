package com.kempf.algo.worldcode.week27.E;

import static org.junit.Assert.*;

import java.util.HashSet;
import java.util.Set;

import org.junit.Test;

import com.kempf.algo.worldcode.week27.E.Solution.Coord;
import com.kempf.algo.worldcode.week27.E.Solution.Key;
import com.kempf.algo.worldcode.week27.E.Solution.Piece;

public class TestSolution {

	@Test
	public void testKey() {
		Piece[][] b1 = new Piece[ 4 ][ 4 ];
		b1[0][0] = Piece.BN;
		b1[1][1] = Piece.BQ;
		b1[2][0] = Piece.BP;
		b1[3][3] = Piece.BN;
		b1[3][0] = Piece.BR;

		Key k1 = Key.fromBoard( b1, 1 );
		Key k2 = Key.fromBoard( b1, 1 );
		assertEquals( k1, k2 );

		b1[2][0] = Piece.WQ;
		k2 = Key.fromBoard( b1, 1 );
		assertNotSame( k1, k2 );
	}

	@Test
	public void testKey2() {
		Piece[][] b1 = new Piece[ 4 ][ 4 ];
		b1[0][0] = Piece.BN;
		b1[1][1] = Piece.BQ;
		b1[2][0] = Piece.BP;
		b1[3][3] = Piece.BN;
		b1[3][0] = Piece.BR;
		b1[3][3] = Piece.BR;
		b1[0][2] = Piece.WR;

		Key k = Key.fromBoard( b1, 1 );
		System.out.println( k.white + " : " + k.black );
	}

	@Test
	public void testPawnParse() {
		Piece wp = Piece.parse( 'P', false );
		assertEquals( wp, Piece.WP );

		Piece bp = Piece.parse( 'P', true );
		assertEquals( bp, Piece.BP );
	}

	@Test
	public void testWhitePawnAttck() {
		Piece[][] bo = new Piece[ 4 ][ 4 ];
		bo[1][0] = Piece.WP;
		Set<Coord> wm = new HashSet<Coord>();
		Piece.WP.move( bo, Coord.coord( 1, 0 ), wm );
		assertTrue( wm.size() == 1 );

		bo[0][0] = Piece.BP;
		wm.clear();
		Piece.WP.move( bo, Coord.coord( 1, 0 ), wm );
		assertTrue( wm.isEmpty() );

		bo[0][0] = null;
		bo[0][1] = Piece.BB;
		wm.clear();
		Piece.WP.move( bo, Coord.coord( 1, 0 ), wm );
		assertTrue( wm.size() == 2 );

		bo[0][2] = Piece.BR;
		bo[1][0] = null;
		bo[0][1] = null;
		bo[1][1] = Piece.WP;
		wm.clear();
		Piece.WP.move( bo, Coord.coord( 1, 1 ), wm );
		assertTrue( wm.size() == 2 );
		assertTrue( wm.contains( Coord.coord( 0, 2 ) ) );
		assertTrue( wm.contains( Coord.coord( 0, 1 ) ) );
	}

}
