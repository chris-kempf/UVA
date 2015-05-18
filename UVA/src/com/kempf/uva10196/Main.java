package com.kempf.uva10196;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import java.util.StringTokenizer;

class Main {

	void solve() throws IOException {
		int game = 1;

		while ( true ) {
			char[][] board = new char[ 8 ][];

			for ( int i = 0; i < 8; ++i ) {
				board[i] = Main.readln().toCharArray();
			}

			if ( empty( board ) ) {
				break;
			}

			check( board, game );
			++game;
			Main.readln();
		}
	}

	private void check( char[][] board, int game ) {
		Set<Coord> whiteAttacks = new HashSet<Coord>();
		Set<Coord> blackAttacks = new HashSet<Coord>();
		Coord whiteKing = null;
		Coord blackKing = null;

		for ( int r = 0; r < 8; ++r ) {
			for ( int c = 0; c < 8; ++c ) {
				if ( board[r][c] != '.' ) {
					Coord coord = new Coord( r, c );
					ChessPiece piece = ChessPiece.valueOf( board[r][c] + "" );

					if ( piece == ChessPiece.k ) {
						blackKing = coord;
					} else if ( piece == ChessPiece.K ) {
						whiteKing = coord;
					}

					if ( piece.color == Color.White ) {
						whiteAttacks.addAll( piece.getAttackedCoords( coord, board ) );
					} else {
						blackAttacks.addAll( piece.getAttackedCoords( coord, board ) );
					}
				}
			}
		}

		if ( whiteAttacks.contains( blackKing ) ) {
			System.out.println( String.format( "Game #%d: black king is in check.", game ) );
		} else if ( blackAttacks.contains( whiteKing ) ) {
			System.out.println( String.format( "Game #%d: white king is in check.", game ) );
		} else {
			System.out.println( String.format( "Game #%d: no king is in check.", game ) );
		}
	}

	private boolean empty( char[][] bo ) {
		for ( int i = 0; i < 8; ++i ) {
			for ( int j = 0; j < 8; ++j ) {
				if ( bo[i][j] != '.' ) {
					return false;
				}
			}
		}

		return true;
	}

	private static enum Color {
		White, Black;
	}

	private static class Coord {
		private int r;
		private int c;

		public Coord( int r, int c ) {
			this.r = r;
			this.c = c;
		}

		@Override
		public int hashCode() {
			final int prime = 31;
			int result = 1;
			result = prime * result + c;
			result = prime * result + r;
			return result;
		}

		@Override
		public boolean equals( Object obj ) {
			if ( this == obj ) {
				return true;
			}
			if ( obj == null ) {
				return false;
			}
			if ( getClass() != obj.getClass() ) {
				return false;
			}
			Coord other = (Coord) obj;
			if ( c != other.c ) {
				return false;
			}
			if ( r != other.r ) {
				return false;
			}
			return true;
		}

	}

	private static int[] knightDr = new int[] { 2, 1, -1, -2, -2, -1, 1, 2 };
	private static int[] knightDc = new int[] { 1, 2, 2, 1, -1, -2, -2, -1 };
	private static int[] blackPawnDr = new int[] { 1, 1 };
	private static int[] blackPawnDc = new int[] { -1, 1 };
	private static int[] whitePawnDr = new int[] { -1, -1 };
	private static int[] whitePawnDc = new int[] { -1, 1 };
	private static int[] kingDr = new int[] { -1, -1, -1, 0, 1, 1, 1, 0 };
	private static int[] kingDc = new int[] { -1, 0, 1, 1, 1, 0, -1, -1 };
	private static int[] bishopDr = new int[] { -1, -1, 1, 1 };
	private static int[] bishopDc = new int[] { 1, -1, -1, 1 };

	private static enum ChessPiece {
		p( Color.Black ) {

			@Override
			public List<Coord> getAttackedCoords( Coord coord, char[][] board ) {
				return getMovesForDeltas( blackPawnDr, blackPawnDc, coord );
			}

		},
		P( Color.White ) {

			@Override
			public List<Coord> getAttackedCoords( Coord coord, char[][] board ) {
				return getMovesForDeltas( whitePawnDr, whitePawnDc, coord );
			}

		},
		n( Color.Black ) {

			@Override
			public List<Coord> getAttackedCoords( Coord coord, char[][] board ) {
				return getMovesForDeltas( knightDr, knightDc, coord );
			}

		},
		N( Color.White ) {

			@Override
			public List<Coord> getAttackedCoords( Coord coord, char[][] board ) {
				return getMovesForDeltas( knightDr, knightDc, coord );
			}

		},
		k( Color.Black ) {

			@Override
			public List<Coord> getAttackedCoords( Coord coord, char[][] board ) {
				return getMovesForDeltas( kingDr, kingDc, coord );
			}

		},
		K( Color.White ) {

			@Override
			public List<Coord> getAttackedCoords( Coord coord, char[][] board ) {
				return getMovesForDeltas( kingDr, kingDc, coord );
			}

		},
		q( Color.Black ) {

			@Override
			public List<Coord> getAttackedCoords( Coord coord, char[][] board ) {
				List<Coord> attacked = new ArrayList<Coord>();

				attacked.addAll( getDiagonalAttacks( coord, board ) );
				attacked.addAll( getHorizontalAttacks( coord, board ) );

				return attacked;
			}

		},
		Q( Color.White ) {

			@Override
			public List<Coord> getAttackedCoords( Coord coord, char[][] board ) {
				List<Coord> attacked = new ArrayList<Coord>();

				attacked.addAll( getDiagonalAttacks( coord, board ) );
				attacked.addAll( getHorizontalAttacks( coord, board ) );

				return attacked;
			}

		},
		b( Color.Black ) {

			@Override
			public List<Coord> getAttackedCoords( Coord coord, char[][] board ) {
				return getDiagonalAttacks( coord, board );
			}

		},
		B( Color.White ) {

			@Override
			public List<Coord> getAttackedCoords( Coord coord, char[][] board ) {
				return getDiagonalAttacks( coord, board );
			}

		},
		r( Color.Black ) {

			@Override
			public List<Coord> getAttackedCoords( Coord coord, char[][] board ) {
				return getHorizontalAttacks( coord, board );
			}

		},
		R( Color.White ) {

			@Override
			public List<Coord> getAttackedCoords( Coord coord, char[][] board ) {
				return getHorizontalAttacks( coord, board );
			}

		};

		private static boolean onBoard( Coord coord ) {
			return coord.r >= 0 && coord.r < 8 && coord.c >= 0 && coord.c < 8;
		}

		private static List<Coord> getMovesForDeltas( int[] dr, int[] dc, Coord coord ) {
			List<Coord> attacked = new ArrayList<Coord>();

			for ( int i = 0; i < dr.length; ++i ) {
				Coord next = new Coord( coord.r + dr[i], coord.c + dc[i] );

				if ( onBoard( next ) ) {
					attacked.add( next );
				}
			}

			return attacked;
		}

		private static List<Coord> getHorizontalAttacks( Coord coord, char[][] board ) {
			List<Coord> attacked = new ArrayList<Coord>();

			for ( int r = coord.r + 1; r < 8; ++r ) {
				attacked.add( new Coord( r, coord.c ) );

				if ( board[r][coord.c] != '.' ) {
					break;
				}
			}

			for ( int r = coord.r - 1; r >= 0; --r ) {
				attacked.add( new Coord( r, coord.c ) );

				if ( board[r][coord.c] != '.' ) {
					break;
				}
			}

			for ( int c = coord.c + 1; c < 8; ++c ) {
				attacked.add( new Coord( coord.r, c ) );

				if ( board[coord.r][c] != '.' ) {
					break;
				}
			}

			for ( int c = coord.c - 1; c >= 0; --c ) {
				attacked.add( new Coord( coord.r, c ) );
				
				if ( board[coord.r][c] != '.' ) {
					break;
				}
			}

			return attacked;
		}

		private static List<Coord> getDiagonalAttacks( Coord coord, char[][] board ) {
			List<Coord> attacked = new ArrayList<Coord>();

			for ( int i = 0; i < bishopDr.length; ++i ) {
				for ( int dist = 1; dist < 8; ++dist ) {
					int nr = coord.r + dist * bishopDr[i];
					int nc = coord.c + dist * bishopDc[i];

					Coord next = new Coord( nr, nc );
					if ( onBoard( next ) ) {
						attacked.add( next );
					} else {
						break;
					}

					if ( board[nr][nc] != '.' ) {
						break;
					}
				}
			}

			return attacked;
		}

		public abstract List<Coord> getAttackedCoords( Coord coord, char[][] board );

		private Color color;

		private ChessPiece( Color color ) {
			this.color = color;
		}
	}

	private static BufferedReader br = new BufferedReader( new InputStreamReader( System.in ), 65536 );

	static String readln() throws IOException {
		return br.readLine();
	}

	static class InputReader {
		private BufferedReader reader;
		private StringTokenizer tokenizer;

		public InputReader( InputStream stream ) {
			reader = new BufferedReader( new InputStreamReader( stream ) );
			tokenizer = null;
		}

		public String next() {
			while ( tokenizer == null || !tokenizer.hasMoreTokens() ) {
				try {
					tokenizer = new StringTokenizer( reader.readLine() );
				} catch ( Throwable e ) {
					return null;
				}

			}

			return tokenizer.nextToken();
		}

		public int nextInt() {
			String next = next();

			if ( next == null ) {
				return -1;
			}

			return Integer.parseInt( next );
		}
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
