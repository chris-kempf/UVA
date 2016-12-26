package com.kempf.algo.worldcode.week27.E;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;
import java.util.StringTokenizer;

public class Solution {
	private StringBuilder buffer = new StringBuilder( 16384 );
	private InputReader reader;
	private Piece[] ps = new Piece[ 1 ];
	private Map<Key, Color> seen = new HashMap<Key, Color>();
	private Set<Key> all = new HashSet<Key>();

	void solve() throws IOException {
		reader = new InputReader( System.in );
		int Q = reader.nextInt();

		for ( int q = 0; q < Q; ++q ) {
			int w = reader.nextInt();
			int b = reader.nextInt();
			int m = reader.nextInt();

			Piece[][] board = loadBoard( w, b );
			Key k = Key.fromBoard( board, m );

			Color ans = seen.get( k );
			if ( ans == null ) {
				all.clear();
				ans = move( Color.White, board, m );

				for ( Key key : all ) {
					seen.put( key, ans );
				}
			}

			buffer.append( ans == Color.White ? "YES" : "NO" ).append( '\n' );
		}

		System.out.print( buffer );
	}

	private Color move( Color moving, Piece[][] board, int movesLeft ) {
		all.add( Key.fromBoard( board, movesLeft ) );
		if ( movesLeft == 0 ) {
			return Color.Black;
		}

		Set<Coord> moves = new HashSet<Coord>();
		for ( Coord coord : getMaterialForColor( moving, board ) ) {
			Piece cur = board[coord.r][coord.c];
			moves.clear();
			cur.move( board, coord, moves );

			for ( Coord move : moves ) {
				Piece attacked = board[move.r][move.c];

				if ( isEnemyQueen( attacked, moving ) ) {
					return moving;
				} else {
					if ( cur == Piece.WP || cur == Piece.BP && mustPromote( move, cur ) ) {
						for ( Piece p : getPiecesToMove( move, cur ) ) {
							Piece[][] next = copy( board );
							next[coord.r][coord.c] = null;
							next[move.r][move.c] = p;

							Color winnerFromHere = move( moving.other(), next, movesLeft - 1 );
							if ( winnerFromHere == moving ) {
								return moving;
							}
						}
					} else {
						Piece[][] next = copy( board );
						next[coord.r][coord.c] = null;
						next[move.r][move.c] = cur;

						Color winnerFromHere = move( moving.other(), next, movesLeft - 1 );
						if ( winnerFromHere == moving ) {
							return moving;
						}
					}
				}
			}
		}

		return moving.other();
	}

	private Piece[] getPiecesToMove( Coord coord, Piece p ) {
		if ( mustPromote( coord, p ) ) {
			return Piece.promotions( p.getColor() );
		}

		ps[0] = p;
		return ps;
	}

	private boolean mustPromote( Coord move, Piece p ) {
		return p == Piece.WP && move.r == 0 || p == Piece.BP && move.r == 3;
	}

	private boolean isEnemyQueen( Piece p, Color moving ) {
		if ( moving == Color.White ) {
			return p == Piece.BQ;
		}

		return p == Piece.WQ;
	}

	private Piece[][] copy( Piece[][] bo ) {
		Piece[][] copy = new Piece[ 4 ][ 4 ];

		for ( int r = 0; r < 4; ++r ) {
			System.arraycopy( bo[r], 0, copy[r], 0, 4 );
		}

		return copy;
	}

	public Set<Coord> getMaterialForColor( Color color, Piece[][] board ) {
		Set<Coord> material = new HashSet<Coord>();

		for ( int r = 0; r < 4; ++r ) {
			for ( int c = 0; c < 4; ++c ) {
				if ( board[r][c] != null && board[r][c].getColor() == color ) {
					material.add( Coord.coord( r, c ) );
				}
			}
		}

		return material;
	}

	private Piece[][] loadBoard( int w, int b ) {
		Piece[][] board = new Piece[ 4 ][ 4 ];

		loadPieceForColor( w, false, board );
		loadPieceForColor( b, true, board );

		return board;
	}

	private void loadPieceForColor( int pieces, boolean black, Piece[][] board ) {
		for ( int i = 0; i < pieces; ++i ) {
			String piece = reader.next();
			Piece p = Piece.parse( piece.charAt( 0 ), black );
			int col = reader.next().charAt( 0 ) - 'A';
			int row = adjustRow( reader.nextInt() );

			board[row][col] = p;
		}
	}

	private int adjustRow( int r ) {
		switch ( r ) {
			case 1 :
				return 3;
			case 2 :
				return 2;
			case 3 :
				return 1;
			case 4 :
				return 0;
		}

		return -1;
	}

	protected static class Key {

		public static Key fromBoard( Piece[][] board, int move ) {
			long white = 0;
			long black = 0;

			for ( int r = 0; r < 4; ++r ) {
				for ( int c = 0; c < 4; ++c ) {
					white <<= 4;
					black <<= 4;
					long maskB = 0;
					long maskW = 0;

					Piece p = board[r][c];
					if ( p != null ) {
						if ( p.getColor() == Color.White ) {
							maskW = p.getMask();
						} else {
							maskB = p.getMask();
						}
					}

					white |= maskW;
					black |= maskB;
				}
			}

			return new Key( white, black, move );
		}

		protected long white;
		protected long black;
		protected int move;

		public Key( long white, long black, int move ) {
			this.white = white;
			this.black = black;
			this.move = move;
		}

		@Override
		public int hashCode() {
			final int prime = 31;
			int result = 1;
			result = prime * result + (int) ( black ^ ( black >>> 32 ) );
			result = prime * result + move;
			result = prime * result + (int) ( white ^ ( white >>> 32 ) );
			return result;
		}

		@Override
		public boolean equals( Object obj ) {
			Key other = (Key) obj;
			if ( black != other.black )
				return false;
			if ( move != other.move )
				return false;
			if ( white != other.white )
				return false;
			return true;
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
		WP( 1 ) {
			@Override
			public void move( Piece[][] bo, Coord toMove, Set<Coord> moves ) {
				movePawn( -1, bo, toMove, moves, Color.Black );
			}

			@Override
			public Color getColor() {
				return Color.White;
			}
		},
		WQ( 2 ) {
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
		WN( 3 ) {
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
		WR( 5 ) {
			@Override
			public void move( Piece[][] bo, Coord toMove, Set<Coord> moves ) {
				moveHorizontal( bo, toMove, moves, Color.White );
			}

			@Override
			public Color getColor() {
				return Color.White;
			}
		},
		BP( 1 ) {
			@Override
			public void move( Piece[][] bo, Coord toMove, Set<Coord> moves ) {
				movePawn( 1, bo, toMove, moves, Color.White );
			}

			@Override
			public Color getColor() {
				return Color.Black;
			}
		},
		BQ( 2 ) {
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
		BN( 3 ) {
			@Override
			public void move( Piece[][] bo, Coord toMove, Set<Coord> moves ) {
				moveKnight( bo, toMove, moves, Color.Black );
			}

			@Override
			public Color getColor() {
				return Color.Black;
			}
		},
		BB( 4 ) {
			@Override
			public void move( Piece[][] bo, Coord toMove, Set<Coord> moves ) {
				moveDiagonal( bo, toMove, moves, Color.Black );
			}

			@Override
			public Color getColor() {
				return Color.Black;
			}
		},
		BR( 5 ) {
			@Override
			public void move( Piece[][] bo, Coord toMove, Set<Coord> moves ) {
				moveHorizontal( bo, toMove, moves, Color.Black );
			}

			@Override
			public Color getColor() {
				return Color.Black;
			}
		};

		public byte getMask() {
			return mask;
		}

		public static Piece[] promotions( Color color ) {
			if ( color == Color.White ) {
				return whitePs;
			} else {
				return blackPs;
			}
		}

		private static void movePawn( int delta, Piece[][] bo, Coord toMove, Set<Coord> moves, Color attackingColor ) {
			Coord straight = new Coord( toMove.r + delta, toMove.c );

			if ( straight.r >= 0 && straight.r < 4 && bo[straight.r][straight.c] == null ) {
				moves.add( Coord.coord( straight.r, straight.c ) );
			}

			Coord diag1 = new Coord( toMove.r + delta, toMove.c + 1 );
			if ( diag1.r >= 0 && diag1.r < 4 && diag1.c < 4 && bo[diag1.r][diag1.c] != null && bo[diag1.r][diag1.c].getColor() == attackingColor ) {
				moves.add( Coord.coord( diag1.r, diag1.c ) );
			}

			Coord diag2 = new Coord( toMove.r + delta, toMove.c - 1 );
			if ( diag2.r >= 0 && diag2.r < 4 && diag2.c >= 0 && bo[diag2.r][diag2.c] != null && bo[diag2.r][diag2.c].getColor() == attackingColor ) {
				moves.add( Coord.coord( diag2.r, diag2.c ) );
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
				case 'P' :
					if ( black ) {
						return BP;
					} else {
						return WP;
					}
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

		private static final Piece[] whitePs = new Piece[] { Piece.WB, Piece.WR, Piece.WN };
		private static final Piece[] blackPs = new Piece[] { Piece.BB, Piece.BR, Piece.BN };

		private static final int[] diagdr = new int[] { -1, 1, 1, -1 };
		private static final int[] diagdc = new int[] { -1, -1, 1, 1 };

		private static final int[] hordr = new int[] { 0, 1, 0, -1 };
		private static final int[] hordc = new int[] { -1, 0, 1, 0 };

		private static final int[] kdr = new int[] { -2, -1, 1, 2, 2, 1, -1, -2 };
		private static final int[] kdc = new int[] { -1, -2, -2, -1, 1, 2, 2, 1 };

		private byte mask;

		private Piece( int mask ) {
			this.mask = (byte) mask;
		}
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
