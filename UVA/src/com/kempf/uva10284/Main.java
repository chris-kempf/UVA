package com.kempf.uva10284;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.HashSet;
import java.util.Set;

class Main {

	void solve() throws IOException {
		String input;

		while ( ( input = Main.readln() ) != null ) {
			ChessBoard board = new ChessBoard( input );
			System.out.println( board.getUnattackedSquareCount() );
		}
	}

	protected static class ChessBoard {
		private ChessPiece[][] board = new ChessPiece[ 8 ][ 8 ];
		private Set<Square> whitePieces = new HashSet<Square>();

		public ChessBoard( String desc ) {
			init( desc );
		}

		public boolean isOccupied( int row, int col ) {
			return board[row][col] != null;
		}

		public boolean isWhite( int row, int col ) {
			return whitePieces.contains( new Square( row, col ) );
		}

		public int getUnattackedSquareCount() {
			Set<Square> open = getOpenSquares();
			Set<Square> attacked = new HashSet<Square>();

			for ( int r = 0; r < 8; ++r ) {
				for ( int c = 0; c < 8; ++c ) {
					if ( isOccupied( r, c ) ) {
						attacked.addAll( board[r][c].getAttackedSquares( r, c, this ) );
					}
				}
			}

			open.removeAll( attacked );
			return open.size();
		}

		private Set<Square> getOpenSquares() {
			Set<Square> open = new HashSet<Square>();

			for ( int r = 0; r < 8; ++r ) {
				for ( int c = 0; c < 8; ++c ) {
					if ( !isOccupied( r, c ) ) {
						open.add( new Square( r, c ) );
					}
				}
			}

			return open;
		}

		private void init( String desc ) {
			String[] rows = desc.split( "/" );

			for ( int row = 0; row < 8; ++row ) {
				int col = 0;

				for ( char c : rows[row].toCharArray() ) {
					if ( Character.isDigit( c ) ) {
						col += ( c - '0' );
					} else {
						board[row][col] = ChessPiece.loadPiece( c );

						if ( Character.isUpperCase( c ) ) {
							whitePieces.add( new Square( row, col ) );
						}

						++col;
					}
				}
			}
		}
	}

	protected static enum ChessPiece {
		Pawn {
			public Set<Square> getAttackedSquares( int row, int col, ChessBoard board ) {
				Set<Square> squares = new HashSet<Square>();

				int rowDel = board.isWhite( row, col ) ? -1 : 1;
				int nr = row + rowDel;
				int nc1 = col - 1;

				if ( isOnBoardAndOpen( nr, nc1, board ) ) {
					squares.add( new Square( nr, nc1 ) );
				}

				int nc2 = col + 1;

				if ( isOnBoardAndOpen( nr, nc2, board ) ) {
					squares.add( new Square( nr, nc2 ) );
				}

				return squares;
			}
		},
		Bishop {
			public Set<Square> getAttackedSquares( int row, int col, ChessBoard board ) {
				Set<Square> squares = new HashSet<Square>();

				for ( int idx = 0; idx < DIAG_DR.length; ++idx ) {
					squares.addAll( onDiagonalUntilBlocked( row, col, board, DIAG_DR[idx], DIAG_DC[idx] ) );
				}

				return squares;
			}
		},
		Rook {
			public Set<Square> getAttackedSquares( int row, int col, ChessBoard board ) {
				Set<Square> squares = new HashSet<Square>();

				squares.addAll( onHorizontalUntilBlocked( row, col, board ) );

				return squares;
			}
		},
		Knight {
			public Set<Square> getAttackedSquares( int row, int col, ChessBoard board ) {
				Set<Square> squares = new HashSet<Square>();

				for ( int idx = 0; idx < KNIGHT_ROW_DELS.length; ++idx ) {
					int r = row + KNIGHT_ROW_DELS[idx];
					int c = col + KNIGHT_COL_DELS[idx];

					if ( isOnBoardAndOpen( r, c, board ) ) {
						squares.add( new Square( r, c ) );
					}
				}

				return squares;
			}
		},
		Queen {
			public Set<Square> getAttackedSquares( int row, int col, ChessBoard board ) {
				Set<Square> squares = new HashSet<Square>();
				squares.addAll( onHorizontalUntilBlocked( row, col, board ) );

				for ( int idx = 0; idx < DIAG_DR.length; ++idx ) {
					squares.addAll( onDiagonalUntilBlocked( row, col, board, DIAG_DR[idx], DIAG_DC[idx] ) );
				}

				return squares;
			}
		},
		King {
			public Set<Square> getAttackedSquares( int row, int col, ChessBoard board ) {
				Set<Square> squares = new HashSet<Square>();

				for ( int sIdx = 0; sIdx < KING_ROW.length; ++sIdx ) {
					int r = row + KING_ROW[sIdx];
					int c = col + KING_COL[sIdx];

					if ( isOnBoardAndOpen( r, c, board ) ) {
						squares.add( new Square( r, c ) );
					}
				}

				return squares;
			}
		};

		public static ChessPiece loadPiece( char c ) {
			switch ( c ) {
				case 'P' :
				case 'p' :
					return Pawn;

				case 'Q' :
				case 'q' :
					return Queen;

				case 'k' :
				case 'K' :
					return King;

				case 'r' :
				case 'R' :
					return Rook;

				case 'b' :
				case 'B' :
					return Bishop;

				case 'n' :
				case 'N' :
					return Knight;
				default:
					return null;
			}
		}

		private static boolean isOnBoardAndOpen( int row, int col, ChessBoard board ) {
			return row >= 0 && row < 8 && col >= 0 && col < 8 && !board.isOccupied( row, col );
		}

		private static Set<Square> onDiagonalUntilBlocked( int row, int col, ChessBoard board, int dr, int dc ) {
			Set<Square> squares = new HashSet<Square>();

			for ( int dist = 1; dist < 8; ++dist ) {
				int r = row + dist * dr;
				int c = col + dist * dc;

				if ( isOnBoardAndOpen( r, c, board ) ) {
					squares.add( new Square( r, c ) );
				} else {
					break;
				}
			}

			return squares;
		}

		private static Set<Square> onHorizontalUntilBlocked( int row, int col, ChessBoard board ) {
			Set<Square> squares = new HashSet<Square>();

			for ( int hIdx = 0; hIdx < HORIZ.length; ++hIdx ) {
				for ( int del = 1; del < 8; ++del ) {
					if ( hIdx >= 2 ) {
						int r = row + del * HORIZ[hIdx];

						if ( isOnBoardAndOpen( r, col, board ) ) {
							squares.add( new Square( r, col ) );
						} else {
							break;
						}
					} else {
						int c = col + del * HORIZ[hIdx];

						if ( isOnBoardAndOpen( row, c, board ) ) {
							squares.add( new Square( row, c ) );
						} else {
							break;
						}
					}

					squares.add( new Square( row, col ) );
				}
			}

			return squares;
		}

		private static final int[] KING_ROW = new int[] { 1, 1, -1, -1, 0, 0, 1, -1 };
		private static final int[] KING_COL = new int[] { 1, -1, 1, -1, 1, -1, 0, 0 };
		private static final int[] HORIZ = new int[] { -1, 1, -1, 1 };
		private static final int[] DIAG_DR = new int[] { -1, 1, 1, -1 };
		private static final int[] DIAG_DC = new int[] { -1, -1, 1, 1 };
		private static final int[] KNIGHT_ROW_DELS = new int[] { -2, -1, 1, 2, 2, 1, -1, -2 };
		private static final int[] KNIGHT_COL_DELS = new int[] { 1, 2, 2, 1, -1, -2, -2, -1 };

		public abstract Set<Square> getAttackedSquares( int row, int col, ChessBoard board );
	}

	protected static class Square {
		private int row;
		private int col;

		public Square( int row, int col ) {
			this.row = row;
			this.col = col;
		}

		@Override
		public int hashCode() {
			final int prime = 31;
			int result = 1;
			result = prime * result + col;
			result = prime * result + row;
			return result;
		}

		@Override
		public boolean equals( Object obj ) {
			if ( this == obj )
				return true;
			if ( obj == null )
				return false;
			if ( getClass() != obj.getClass() )
				return false;
			Square other = (Square) obj;
			if ( col != other.col )
				return false;
			if ( row != other.row )
				return false;
			return true;
		}

	}

	private static BufferedReader br = new BufferedReader( new InputStreamReader( System.in ), 65536 );

	static String readln() throws IOException {
		return br.readLine();
	}

	public static void main( String args[] ) {
		Main solver = new Main();

		try {
			solver.solve();
		} catch ( Throwable t ) {
			t.printStackTrace();
		}
	}

}
