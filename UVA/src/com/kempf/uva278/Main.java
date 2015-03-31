package com.kempf.uva278;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.HashSet;
import java.util.Set;
import java.util.StringTokenizer;

class Main {

	void solve() throws IOException {
		StringTokenizer data;
		int cases = Integer.parseInt( Main.readln() );

		for ( int idx = 0; idx < cases; ++idx ) {
			data = new StringTokenizer( Main.readln() );

			ChessPiece piece = ChessPiece.valueOf( data.nextToken() );
			int rows = Integer.parseInt( data.nextToken() );
			int cols = Integer.parseInt( data.nextToken() );

			int maxPlaced = 0;
			switch ( piece ) {
				case Q :
				case r :
					maxPlaced = Math.min( rows, cols );
					break;
				case k :
					maxPlaced = rows * cols / 2 + rows * cols % 2;
					break;
				case K :
					if ( rows % 2 == 1 ) {
						++rows;
					}
					
					if ( cols % 2 == 1 ) {
						++cols;
					}
					maxPlaced = ( rows / 2 ) * ( cols / 2 );
			}

			System.out.println( maxPlaced );
		}
	}

	private boolean canPlace( Square cur, int rows, int cols, ChessPiece[][] board, ChessPiece piece ) {
		for ( Square square : piece.getAttackedSquares( cur, rows, cols ) ) {
			if ( board[square.row][square.col] != null ) {
				return false;
			}
		}

		return true;
	}

	protected static enum ChessPiece {
		r {
			public Set<Square> getAttackedSquares( Square cur, int rows, int cols ) {
				Set<Square> squares = new HashSet<Square>();

				squares.addAll( getAllSquaresInRow( cur.row, cols ) );
				squares.addAll( getAllSquaresInCol( cur.col, rows ) );

				return squares;
			}
		},
		k {
			public Set<Square> getAttackedSquares( Square cur, int rows, int cols ) {
				Set<Square> squares = new HashSet<Square>();

				for ( int idx = 0; idx < KNIGHT_ROW_DELS.length; ++idx ) {
					int row = cur.row + KNIGHT_ROW_DELS[idx];
					int col = cur.col + KNIGHT_COL_DELS[idx];

					if ( row > 0 && row <= rows && col > 0 && col <= cols ) {
						squares.add( new Square( row, col ) );
					}
				}

				return squares;
			}
		},
		Q {
			public Set<Square> getAttackedSquares( Square cur, int rows, int cols ) {
				Set<Square> squares = new HashSet<Square>();

				squares.addAll( getAllSquaresInRow( cur.row, cols ) );
				squares.addAll( getAllSquaresInCol( cur.col, rows ) );

				for ( int dist = 1; dist < Math.max( rows, cols ); ++dist ) {
					int[] rowSigns = new int[] { 1, 1, -1, -1 };
					int[] colSigns = new int[] { 1, -1, 1, -1 };

					for ( int sIdx = 0; sIdx < rowSigns.length; ++sIdx ) {
						int row = cur.row + rowSigns[sIdx] * dist;
						int col = cur.col + colSigns[sIdx] * dist;

						if ( row > 0 && row <= rows && col > 0 && col <= cols ) {
							squares.add( new Square( row, col ) );
						}
					}
				}

				return squares;
			}
		},
		K {
			public Set<Square> getAttackedSquares( Square cur, int rows, int cols ) {
				Set<Square> squares = new HashSet<Square>();

				int[] rowSigns = new int[] { 1, 1, -1, -1, 0, 0, 1, -1 };
				int[] colSigns = new int[] { 1, -1, 1, -1, 1, -1, 0, 0 };

				for ( int sIdx = 0; sIdx < rowSigns.length; ++sIdx ) {
					int row = cur.row + rowSigns[sIdx];
					int col = cur.col + colSigns[sIdx];

					if ( row > 0 && row <= rows && col > 0 && col <= cols ) {
						squares.add( new Square( row, col ) );
					}
				}

				return squares;
			}
		};

		private static Set<Square> getAllSquaresInCol( int col, int rows ) {
			Set<Square> squares = new HashSet<Square>();

			for ( int row = 1; row <= rows; ++row ) {
				squares.add( new Square( row, col ) );
			}

			return squares;
		}

		private static Set<Square> getAllSquaresInRow( int row, int cols ) {
			Set<Square> squares = new HashSet<Square>();

			for ( int col = 1; col <= cols; ++col ) {
				squares.add( new Square( row, col ) );
			}

			return squares;
		}

		private static final int[] KNIGHT_ROW_DELS = new int[] { -2, -1, 1, 2, 2, 1, -1, -2 };
		private static final int[] KNIGHT_COL_DELS = new int[] { 1, 2, 2, 1, -1, -2, -2, -1 };

		public abstract Set<Square> getAttackedSquares( Square cur, int rows, int cols );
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
