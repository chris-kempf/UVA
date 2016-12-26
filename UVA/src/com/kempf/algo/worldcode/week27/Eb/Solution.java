package com.kempf.algo.worldcode.week27.Eb;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import java.util.StringTokenizer;

public class Solution {
	private StringBuilder buffer = new StringBuilder( 16384 );
	private Piece[][] masterBoard;
	private InputReader reader;
	private int maxMoves;
	private Set<Coord> attacked = new HashSet<Coord>();
	private Set<Coord> attackMoves = new HashSet<Coord>();
	private Set<Long> whiteLosingConfig = new HashSet<Long>();
	private Set<Long> seenBlackConfigs = new HashSet<Long>();
	private Set<Long> winningBlackConfigs = new HashSet<Long>();
	private boolean whiteLost;

	void solve() throws IOException {
		reader = new InputReader( System.in );
		int Q = reader.nextInt();

		for ( int q = 0; q < Q; ++q ) {
			int w = reader.nextInt();
			int b = reader.nextInt();
			maxMoves = Math.min( reader.nextInt(), 5 );

			loadBoard( w, b );

			whiteLosingConfig.clear();
			winningBlackConfigs.clear();
			seenBlackConfigs.clear();

			dfs( new Move( masterBoard, 0, Color.White ) );
			whiteLost = false;
			for ( Long state : whiteLosingConfig ) {
				if ( !winningBlackConfigs.contains( state ) ) {
					whiteLost = true;
					break;
				}
			}

//			if ( whiteLost ) {
//				buffer.append( "NO\n" );
//			} else {
				buffer.append( winningBlackConfigs.size() == seenBlackConfigs.size() ? "YES" : "NO" ).append( '\n' );
//			}
		}

		System.out.print( buffer );
	}

	private void dfs( Move move ) {
		seenBlackConfigs.add( move.getStateId() );

		if ( move.moving == Color.White && attackingColorCanWin( move, Color.White ) ) {
			winningBlackConfigs.add( move.getStateId() );
			return;
		}

		if ( move.moving == Color.Black && attackingColorCanWin( move, Color.Black ) ) {
			whiteLosingConfig.add( move.getStateId() );
			return;
		}

		int nextMoveNum = move.moves + 1;
		if ( nextMoveNum > maxMoves ) {
			return;
		}

		attacked.clear();
		if ( move.moving == Color.White ) {
			getAttacksForColor( move.bo, Color.Black, attacked );
		} else {
			getAttacksForColor( move.bo, Color.White, attacked );
		}

		if ( move.moving == Color.White ) {
			if ( isQueenAttacked( move, move.moving ) ) {
				for ( Move nextMove : getMoves( move, move.getQueen( move.moving ) ) ) {
					dfs( nextMove );
				}
			} else {
				Set<Coord> material = move.getMaterialForColor( move.moving );
				List<Coord> attacked = getAttackedPieces( material );

				if ( attacked.isEmpty() ) {
					for ( Coord piece : material ) {
						for ( Move nextMove : getMoves( move, piece ) ) {
							dfs( nextMove );
						}
					}
				} else {
					for ( Coord piece : attacked ) {
						for ( Move nextMove : getMoves( move, piece ) ) {
							dfs( nextMove );
						}
					}
				}
			}
		} else {
			for ( Coord piece : move.getMaterialForColor( move.moving ) ) {
				for ( Move nextMove : getMoves( move, piece ) ) {
					if ( nextMove.whiteLost() ) {
						whiteLosingConfig.add( move.getStateId() );
					}

					dfs( nextMove );
				}
			}
		}
	}

	private boolean isQueenAttacked( Move move, Color color ) {
		Coord queen = move.getQueen( color );
		return attacked.contains( queen );
	}

	private List<Coord> getAttackedPieces( Set<Coord> cs ) {
		List<Coord> attacked = new ArrayList<Coord>();

		for ( Coord c : cs ) {
			if ( attacked.contains( c ) ) {
				attacked.add( c );
			}
		}

		return attacked;
	}

	private List<Move> getMoves( Move move, Coord coord ) {
		Piece[][] bo = move.bo;
		Set<Coord> coords = new HashSet<Coord>();
		List<Move> moves = new ArrayList<Move>();
		int r = coord.r;
		int c = coord.c;

		bo[r][c].move( bo, coord, coords );
		Piece home = bo[r][c];
		bo[r][c] = null;

		for ( Coord next : coords ) {
			if ( !attacked.contains( next ) ) {
				Piece moved = bo[next.r][next.c];
				bo[next.r][coord.c] = home;

				moves.add( new Move( bo, move.moves + 1, move.moving.other() ) );
				bo[coord.r][coord.c] = moved;
			}
		}

		bo[r][c] = home;
		return moves;
	}

	private boolean attackingColorCanWin( Move move, Color attacker ) {
		attackMoves.clear();
		getAttacksForColor( move.bo, attacker, attackMoves );
		Coord queen = move.getQueen( attacker.other() );

		return queen == null || attackMoves.contains( queen );
	}

	private void getAttacksForColor( Piece[][] bo, Color color, Set<Coord> coords ) {
		for ( int r = 0; r < 4; ++r ) {
			for ( int c = 0; c < 4; ++c ) {
				if ( bo[r][c] != null && bo[r][c].getColor() == color ) {
					bo[r][c].move( bo, Coord.coord( r, c ), coords );
				}
			}
		}
	}

	private void loadBoard( int w, int b ) {
		masterBoard = new Piece[ 4 ][ 4 ];
		load( w, false );
		load( b, true );
	}

	private void load( int pieces, boolean black ) {
		for ( int i = 0; i < pieces; ++i ) {
			String piece = reader.next();
			Piece p = Piece.parse( piece.charAt( 0 ), black );
			int col = reader.next().charAt( 0 ) - 'A';
			int row = reader.nextInt() - 1;

			masterBoard[row][col] = p;
		}
	}

	private static class Move {
		private static final int[] ps = new int[] { 2, 3, 5, 7, 11, 13, 17, 19, 23, 29, 31, 37, 41, 43, 47, 53, 59, 61, 67, 71, 73, 79, 83, 89, 97 };

		private Piece[][] bo;
		private int moves;
		private Color moving;

		public Move( Piece[][] bo, int moves, Color moving ) {
			this.bo = copy( bo );
			this.moves = moves;
			this.moving = moving;
		}

		public long getStateId() {
			long id = 0;
			long mult = 1;
			for ( int r = 0; r < 4; ++r ) {
				for ( int c = 0; c < 4; ++c ) {
					if ( bo[r][c] != null && bo[r][c].getColor() == Color.Black ) {
						id += ps[bo[r][c].ordinal() - 4] * ps[4 + r * 4 + c] * mult;
						mult *= 1000;
					}
				}
			}

			return id;
		}

		public Set<Coord> getMaterialForColor( Color color ) {
			Set<Coord> material = new HashSet<Coord>();

			for ( int r = 0; r < 4; ++r ) {
				for ( int c = 0; c < 4; ++c ) {
					if ( bo[r][c] != null && bo[r][c].getColor() == color ) {
						material.add( Coord.coord( r, c ) );
					}
				}
			}

			return material;
		}

		public Coord getQueen( Color color ) {
			Piece queen = color == Color.Black ? Piece.BQ : Piece.WQ;

			for ( int r = 0; r < 4; ++r ) {
				for ( int c = 0; c < 4; ++c ) {
					if ( bo[r][c] == queen ) {
						return Coord.coord( r, c );
					}
				}
			}

			return null;
		}

		public boolean whiteLost() {
			for ( int r = 0; r < 4; ++r ) {
				for ( int c = 0; c < 4; ++c ) {
					if ( bo[r][c] == Piece.WQ ) {
						return false;
					}
				}
			}

			return true;
		}

		private Piece[][] copy( Piece[][] bo ) {
			Piece[][] copy = new Piece[ 4 ][ 4 ];

			for ( int r = 0; r < 4; ++r ) {
				System.arraycopy( bo[r], 0, copy[r], 0, 4 );
			}

			return copy;
		}

	}

	protected static class Coord {
		protected static Coord[][] cs;

		static {
			cs = new Coord[ 4 ][ 4 ];

			for ( int r = 0; r < 4; ++r ) {
				for ( int c = 0; c < 4; ++c ) {
					cs[r][c] = new Coord( r, c );
				}
			}
		}

		public static Coord coord( int r, int c ) {
			return cs[r][c];
		}

		private int r;
		private int c;

		public Coord( int r, int c ) {
			this.r = r;
			this.c = c;
		}

		@Override
		public String toString() {
			return "Coord [r=" + r + ", c=" + c + "]";
		}

	}

	protected static enum Piece {
		WP {
			@Override
			public void move( Piece[][] bo, Coord toMove, Set<Coord> moves ) {
				movePawn( -1, bo, toMove, moves, Color.Black );
			}

			@Override
			public Color getColor() {
				return Color.White;
			}
		},
		WQ {
			@Override
			public void move( Piece[][] bo, Coord toMove, Set<Coord> moves ) {
				moveDiagonal( bo, toMove, moves, Color.White );
				moveHorizontal( bo, toMove, moves, Color.White );
			}

			@Override
			public Color getColor() {
				return Color.White;
			}
		},
		WN {
			@Override
			public void move( Piece[][] bo, Coord toMove, Set<Coord> moves ) {
				moveKnight( bo, toMove, moves, Color.White );
			}

			@Override
			public Color getColor() {
				return Color.White;
			}
		},
		WB {
			@Override
			public void move( Piece[][] bo, Coord toMove, Set<Coord> moves ) {
				moveDiagonal( bo, toMove, moves, Color.White );
			}

			@Override
			public Color getColor() {
				return Color.White;
			}
		},
		WR {
			@Override
			public void move( Piece[][] bo, Coord toMove, Set<Coord> moves ) {
				moveHorizontal( bo, toMove, moves, Color.White );
			}

			@Override
			public Color getColor() {
				return Color.White;
			}
		},
		BP {
			@Override
			public void move( Piece[][] bo, Coord toMove, Set<Coord> moves ) {
				movePawn( 1, bo, toMove, moves, Color.White );
			}

			@Override
			public Color getColor() {
				return Color.Black;
			}
		},
		BQ {
			@Override
			public void move( Piece[][] bo, Coord toMove, Set<Coord> moves ) {
				moveDiagonal( bo, toMove, moves, Color.Black );
				moveHorizontal( bo, toMove, moves, Color.Black );
			}

			@Override
			public Color getColor() {
				return Color.Black;
			}
		},
		BN {
			@Override
			public void move( Piece[][] bo, Coord toMove, Set<Coord> moves ) {
				moveKnight( bo, toMove, moves, Color.Black );
			}

			@Override
			public Color getColor() {
				return Color.Black;
			}
		},
		BB {
			@Override
			public void move( Piece[][] bo, Coord toMove, Set<Coord> moves ) {
				moveDiagonal( bo, toMove, moves, Color.Black );
			}

			@Override
			public Color getColor() {
				return Color.Black;
			}
		},
		BR {
			@Override
			public void move( Piece[][] bo, Coord toMove, Set<Coord> moves ) {
				moveHorizontal( bo, toMove, moves, Color.Black );
			}

			@Override
			public Color getColor() {
				return Color.Black;
			}
		};

		private static void movePawn( int delta, Piece[][] bo, Coord toMove, Set<Coord> moves, Color attackingColor ) {
			Coord straight = new Coord( toMove.r + delta, toMove.c );

			if ( straight.r >= 0 && straight.r < 4 && bo[straight.r][straight.c] == null ) {
				moves.add( straight );
			}

			Coord diag1 = new Coord( toMove.r - 1, toMove.c + 1 );
			if ( diag1.r >= 0 && diag1.r < 4 && diag1.c < 4 && bo[diag1.r][diag1.c] != null && bo[diag1.r][diag1.c].getColor() == attackingColor ) {
				moves.add( diag1 );
			}

			Coord diag2 = new Coord( toMove.r - 1, toMove.c - 1 );
			if ( diag2.r >= 0 && diag2.r < 4 && diag2.c >= 0 && bo[diag2.r][diag2.c] != null && bo[diag2.r][diag2.c].getColor() == attackingColor ) {
				moves.add( diag2 );
			}
		}

		private static void moveDiagonal( Piece[][] bo, Coord toMove, Set<Coord> moves, Color movingColor ) {
			move( bo, toMove, moves, movingColor, diagdr, diagdc );
		}

		private static void moveHorizontal( Piece[][] bo, Coord toMove, Set<Coord> moves, Color movingColor ) {
			move( bo, toMove, moves, movingColor, hordr, hordc );
		}

		private static void moveKnight( Piece[][] bo, Coord toMove, Set<Coord> moves, Color movingColor ) {
			move( bo, toMove, moves, movingColor, kdr, kdc );
		}

		private static void move( Piece[][] bo, Coord toMove, Set<Coord> moves, Color movingColor, int[] dr, int[] dc ) {
			for ( int del = 0; del < dr.length; ++del ) {
				for ( int dist = 1; dist < 4; ++dist ) {
					int nr = toMove.r + dist * dr[del];
					int nc = toMove.c + dist * dc[del];

					if ( nr >= 0 && nr < 4 && nc >= 0 && nc < 4 ) {
						if ( bo[nr][nc] != null ) {
							if ( bo[nr][nc].getColor() != movingColor ) {
								moves.add( Coord.coord( nr, nc ) );
								break;
							} else {
								break;
							}
						} else {
							moves.add( Coord.coord( nr, nc ) );
						}
					} else {
						break;
					}
				}
			}
		}

		public static Piece parse( char p, boolean black ) {
			switch ( p ) {
				case 'Q' :
					if ( black )
						return BQ;
					else
						return WQ;
				case 'N' :
					if ( black )
						return BN;
					else
						return WN;
				case 'B' :
					if ( black )
						return BB;
					else
						return WB;
				case 'R' :
					if ( black )
						return BR;
					else
						return WR;
			}

			return null;
		}

		public abstract void move( Piece[][] bo, Coord toMove, Set<Coord> moves );

		public abstract Color getColor();

		private static final int[] diagdr = new int[] { -1, 1, 1, -1 };
		private static final int[] diagdc = new int[] { -1, -1, 1, 1 };

		private static final int[] hordr = new int[] { 0, 1, 0, -1 };
		private static final int[] hordc = new int[] { -1, 0, 1, 0 };

		private static final int[] kdr = new int[] { -2, -1, 1, 2, 2, 1, -1, -2 };
		private static final int[] kdc = new int[] { -1, -2, -2, -1, 1, 2, 2, 1 };
	}

	private static enum Color {
		White {
			@Override
			public Color other() {
				return Black;
			}
		},
		Black {
			@Override
			public Color other() {
				return White;
			}
		};

		public abstract Color other();
	}

	static class InputReader {
		private BufferedReader reader;
		private StringTokenizer tokenizer;

		public InputReader( InputStream stream ) {
			reader = new BufferedReader( new InputStreamReader( stream ) );
			tokenizer = null;
		}

		public String readln() throws IOException {
			return reader.readLine();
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

		public double nextDouble() {
			String next = next();

			if ( next == null ) {
				return -1;
			}

			return Double.parseDouble( next );
		}

		public long nextLong() {
			String next = next();

			if ( next == null ) {
				return -1;
			}

			return Long.parseLong( next );
		}

		public int nextInt() {
			String next = next();

			if ( next == null ) {
				return -1;
			}

			return Integer.parseInt( next );
		}
	}

	public static void main( String args[] ) throws IOException {
		new Solution().solve();
	}

}
