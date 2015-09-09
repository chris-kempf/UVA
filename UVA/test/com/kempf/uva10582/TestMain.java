package com.kempf.uva10582;

import java.util.HashSet;
import java.util.Set;

import junit.framework.TestCase;

import com.kempf.uva10582.Main.LabrynthPiece;
import com.kempf.uva10582.Main.LabrynthSol;

public class TestMain extends TestCase {

	public void testPieceConnections() {
		LabrynthPiece llc = LabrynthPiece.LowerLeftCorner;
		LabrynthPiece urc = LabrynthPiece.UpperRightCorner;
		assertTrue( LabrynthPiece.connectsAbove( llc, urc ) );

		LabrynthPiece urc1 = LabrynthPiece.UpperRightCorner;
		LabrynthPiece urc2 = LabrynthPiece.UpperRightCorner;
		assertFalse( LabrynthPiece.connectsAbove( urc1, urc2 ) );

		LabrynthPiece ulc = LabrynthPiece.UpperLeftCorner;
		assertFalse( LabrynthPiece.connectsAbove( urc, ulc ) );
		assertTrue( LabrynthPiece.connectsAbove( LabrynthPiece.LowerRightCorner, LabrynthPiece.UpperRightCorner ) );
		assertFalse( LabrynthPiece.connectsAbove( LabrynthPiece.UpperLeftCorner, LabrynthPiece.UpperRightCorner ) );
		
		assertFalse( LabrynthPiece.connectsWithLeft( LabrynthPiece.HorBar, LabrynthPiece.UpperRightCorner ) );
	}

	public void testSimpleSol() {
		LabrynthPiece[][] ans = new LabrynthPiece[ 1 ][ 1 ];
		ans[0][0] = LabrynthPiece.HorBar;
		LabrynthSol sol = new LabrynthSol( ans );

		assertEquals( sol, new LabrynthSol( ans ) );
	}

	public void testBiggerSol() {
		LabrynthPiece[][] ans = new LabrynthPiece[ 2 ][ 2 ];
		ans[0][0] = LabrynthPiece.HorBar;
		ans[1][0] = LabrynthPiece.Empty;
		ans[1][1] = LabrynthPiece.VertBar;
		LabrynthSol sol = new LabrynthSol( ans );

		assertEquals( sol, new LabrynthSol( ans ) );
	}

	public void testSetSol() {
		LabrynthPiece[][] ans = new LabrynthPiece[ 2 ][ 2 ];
		ans[0][0] = LabrynthPiece.HorBar;
		ans[1][0] = LabrynthPiece.Empty;
		ans[1][1] = LabrynthPiece.VertBar;

		Set<LabrynthSol> sols = new HashSet<LabrynthSol>();
		sols.add( new LabrynthSol( ans ) );
		sols.add( new LabrynthSol( ans ) );
		sols.add( new LabrynthSol( ans ) );
		sols.add( new LabrynthSol( ans ) );

		LabrynthPiece[][] ans2 = new LabrynthPiece[ 2 ][ 2 ];
		ans2[0][0] = LabrynthPiece.Empty;
		ans2[1][0] = LabrynthPiece.HorBar;
		ans2[1][1] = LabrynthPiece.VertBar;
		sols.add( new LabrynthSol( ans2 ) );

		assertEquals( 2, sols.size() );
	}

}
