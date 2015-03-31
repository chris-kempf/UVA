package com.kempf.uva278;

import java.util.Set;

import junit.framework.TestCase;

import com.kempf.uva278.Main.ChessPiece;
import com.kempf.uva278.Main.Square;

public class TestMain extends TestCase {

	public void testKnightMoves() {
		Square square = new Square( 5, 5 );
		Set<Square> squares = ChessPiece.k.getAttackedSquares( square, 10, 10 );
		assertEquals( 8, squares.size() );

		square = new Square( 1, 1 );
		squares = ChessPiece.k.getAttackedSquares( square, 10, 10 );
		assertEquals( 2, squares.size() );
		
		square = new Square( 2, 2 );
		squares = ChessPiece.k.getAttackedSquares( square, 10, 10 );
		assertEquals( 4, squares.size() );
	}

	public void testKingMoves() {
		Square square = new Square( 5, 5 );
		Set<Square> squares = ChessPiece.K.getAttackedSquares( square, 10, 10 );
		assertEquals( 8, squares.size() );
		
		square = new Square( 1, 1 );
		squares = ChessPiece.K.getAttackedSquares( square, 10, 10 );
		assertEquals( 3, squares.size() );
		
		square = new Square( 2, 1 );
		squares = ChessPiece.K.getAttackedSquares( square, 10, 10 );
		assertEquals( 5, squares.size() );
	}
	
	public void testQueenMoves() {
		Square square = new Square( 3, 3 );
		Set<Square> squares = ChessPiece.Q.getAttackedSquares( square, 5, 5 );
		assertEquals( 17, squares.size() );	
	}
}
