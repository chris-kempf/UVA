package com.kempf.algo.worldcode.week24.C;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.HashSet;
import java.util.LinkedList;
import java.util.Queue;
import java.util.Set;
import java.util.StringTokenizer;

public class Solution2 {
	private StringBuilder buffer = new StringBuilder( 16384 );
	private Piece[][] masterBoard;
	private InputReader reader;
	private int maxMoves;
	private Set<Coord> offlimits = new HashSet<Coord>();
	private Set<Coord> whiteAttack = new HashSet<Coord>();

	void solve() throws IOException {
		reader = new InputReader( System.in );
		int Q = reader.nextInt();

		for ( int q = 0; q < Q; ++q ) {
			int w = reader.nextInt();
			int b = reader.nextInt();
			maxMoves = Math.min( reader.nextInt(), 5 );

			loadBoard( w, b );
			buffer.append( bfs() ? "YES" : "NO" ).append( '\n' );
		}

		System.out.print( buffer );
	}

	private boolean bfs() {
		Queue<Move> q = new LinkedList<Move>();
		q.add( new Move( masterBoard, 0, Color.White ) );

		while ( !q.isEmpty() ) {
			Move next = q.remove();

			if ( next.over() ) {
				continue;
			}

			if ( !next.valid() ) {
				return false;
			}

			if ( next.moves == maxMoves ) {
				return false;
			}

			processMove( next, q );
		}

		return true;
	}

	private void processMove( Move move, Queue<Move> q ) {
		if ( whiteCanWin( move ) ) {
			return;
		}

		int nextMoveNum = move.moves + 1;
		Color nextMoveColor = move.moving.other();
		Piece[][] bo = move.bo;
		Set<Coord> moves = new HashSet<Coord>();
		offlimits.clear();
		if ( move.moving == Color.White ) {
			getAttacksForColor( bo, Color.Black, offlimits );
		}

		for ( int r = 0; r < 4; ++r ) {
			for ( int c = 0; c < 4; ++c ) {
				if ( bo[r][c] != null && bo[r][c].getColor() == move.moving ) {
					moves.clear();
					bo[r][c].move( bo, Coord.coord( r, c ), moves );
					Piece home = bo[r][c];
					bo[r][c] = null;

					for ( Coord coord : moves ) {
						if ( !offlimits.contains( coord ) ) {
							Piece moved = bo[coord.r][coord.c];
							bo[coord.r][coord.c] = home;

							q.add( new Move( bo, nextMoveNum, nextMoveColor ) );
							bo[coord.r][coord.c] = moved;
						}
					}

					bo[r][c] = home;
				}
			}
		}
	}

	private boolean whiteCanWin( Move move ) {
		whiteAttack.clear();
		getAttacksForColor( move.bo, Color.White, whiteAttack );
		Coord queen = move.getBlackQueen();

		return queen == null || whiteAttack.contains( queen );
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
		private Piece[][] bo;
		private int moves;
		private Color moving;

		public Move( Piece[][] bo, int moves, Color moving ) {
			this.bo = copy( bo );
			this.moves = moves;
			this.moving = moving;
		}

		public Set<Coord> getBlack() {
			Set<Coord> black = new HashSet<Coord>();

			for ( int r = 0; r < 4; ++r ) {
				for ( int c = 0; c < 4; ++c ) {
					if ( bo[r][c].getColor() == Color.Black ) {
						black.add( Coord.coord( r, c ) );
					}
				}
			}

			return black;
		}

		public Coord getBlackQueen() {
			for ( int r = 0; r < 4; ++r ) {
				for ( int c = 0; c < 4; ++c ) {
					if ( bo[r][c] == Piece.BQ ) {
						return Coord.coord( r, c );
					}
				}
			}

			return null;
		}

		public boolean over() {
			return getBlackQueen() == null;
		}

		public boolean valid() {
			for ( int r = 0; r < 4; ++r ) {
				for ( int c = 0; c < 4; ++c ) {
					if ( bo[r][c] == Piece.WQ ) {
						return true;
					}
				}
			}

			return false;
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
		WQ( 1 ) {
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
		WN( 2 ) {
			@Override
			public void move( Piece[][] bo, Coord toMove, Set<Coord> moves ) {
				moveKnight( bo, toMove, moves, Color.White );
			}

			@Override
			public Color getColor() {
				return Color.White;
			}
		},
		WB( 4 ) {
			@Override
			public void move( Piece[][] bo, Coord toMove, Set<Coord> moves ) {
				moveDiagonal( bo, toMove, moves, Color.White );
			}

			@Override
			public Color getColor() {
				return Color.White;
			}
		},
		WR( 8 ) {
			@Override
			public void move( Piece[][] bo, Coord toMove, Set<Coord> moves ) {
				moveHorizontal( bo, toMove, moves, Color.White );
			}

			@Override
			public Color getColor() {
				return Color.White;
			}
		},
		BQ( 16 ) {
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
		BN( 32 ) {
			@Override
			public void move( Piece[][] bo, Coord toMove, Set<Coord> moves ) {
				moveKnight( bo, toMove, moves, Color.Black );
			}

			@Override
			public Color getColor() {
				return Color.Black;
			}
		},
		BB( 64 ) {
			@Override
			public void move( Piece[][] bo, Coord toMove, Set<Coord> moves ) {
				moveDiagonal( bo, toMove, moves, Color.Black );
			}

			@Override
			public Color getColor() {
				return Color.Black;
			}
		},
		BR( 128 ) {
			@Override
			public void move( Piece[][] bo, Coord toMove, Set<Coord> moves ) {
				moveHorizontal( bo, toMove, moves, Color.Black );
			}

			@Override
			public Color getColor() {
				return Color.Black;
			}
		};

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

		private int id;

		private Piece( int id ) {
			this.id = id;
		}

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
		new Solution2().solve();
	}

}
