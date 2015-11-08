package com.kempf.uva758;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import java.util.Stack;
import java.util.StringTokenizer;

class Main {
	private static final int R = 10;
	private static final int C = 15;
	private static final Coord.SurroundType TYPE = Coord.SurroundType.HorizontalVertical;

	private Set<Integer> removedCols = new HashSet<Integer>();
	private StringBuilder buffer = new StringBuilder( 16384 );
	private boolean[][] marked = new boolean[ R ][ C ];
	private char[][] grid = new char[ R ][];

	void solve() throws IOException {
		InputReader reader = new InputReader( System.in );
		int cases = reader.nextInt();

		for ( int i = 1; i <= cases; ++i ) {
			for ( int r = 0; r < R; ++r ) {
				grid[r] = reader.next().toCharArray();
			}

			if ( i > 1 ) {
				buffer.append( '\n' );
			}

			buffer.append( "Game " ).append( i ).append( ":\n\n" );
			play();
		}

		System.out.print( buffer );
	}

	private void play() {
		boolean moved = true;
		int balls = 150;
		int score = 0;
		int moveid = 1;

		while ( moved ) {
			moved = false;
			resetMarked();
			SameGameMove nextMove = null;

			for ( int c = 0; c < C; ++c ) {
				for ( int r = R - 1; r >= 0; --r ) {
					if ( grid[r][c] != 0 ) {
						SameGameMove next = move( new Coord( r, c ), false );

						if ( next.balls > 1 ) {
							if ( nextMove == null || next.balls > nextMove.balls ) {
								nextMove = next;
								moved = true;
							}
						}
					}
				}
			}

			if ( moved ) {
				char color = grid[nextMove.coord.r][nextMove.coord.c];
				resetMarked();
				move( nextMove.coord, true );
				int roundScore = ( nextMove.balls - 2 ) * ( nextMove.balls - 2 );
				score += roundScore;
				balls -= nextMove.balls;
				compact();

				int row = adjustRow( nextMove.coord.r );
				int col = nextMove.coord.c + 1;
				buffer.append( "Move " ).append( moveid++ ).append( " at (" ).append( row ).append( ',' ).append( col ).append( "): removed " )
						.append( nextMove.balls ).append( " balls of color " ).append( color ).append( ", got " ).append( roundScore )
						.append( " points.\n" );
			}
		}

		if ( balls == 0 ) {
			score += 1000;
		}

		buffer.append( "Final score: " ).append( score ).append( ", with " ).append( balls ).append( " balls remaining.\n" );
	}

	private int adjustRow( int r ) {
		switch ( r ) {
			case 9 :
				return 1;
			case 8 :
				return 2;
			case 7 :
				return 3;
			case 6 :
				return 4;
			case 5 :
				return 5;
			case 4 :
				return 6;
			case 3 :
				return 7;
			case 2 :
				return 8;
			case 1 :
				return 9;
			default:
				return 10;
		}
	}

	private void compact() {
		compactRows();
		compactCols();
	}

	private void compactCols() {
		findColsToRemove();

		for ( int r = 0; r < R; ++r ) {
			char[] row = new char[ C ];
			int idx = 0;

			for ( int c = 0; c < C; ++c ) {
				if ( !removedCols.contains( c ) ) {
					row[idx++] = grid[r][c];
				}
			}

			for ( int c = 0; c < C; ++c ) {
				grid[r][c] = row[c];
			}
		}
	}

	private void findColsToRemove() {
		removedCols.clear();

		for ( int c = 0; c < C; ++c ) {
			boolean empty = true;

			for ( int r = R - 1; r >= 0; --r ) {
				if ( grid[r][c] != 0 ) {
					empty = false;
					break;
				}
			}

			if ( empty ) {
				removedCols.add( c );
			}
		}
	}

	private void compactRows() {
		for ( int c = 0; c < C; ++c ) {
			char[] col = new char[ 10 ];
			int idx = R - 1;

			for ( int r = R - 1; r >= 0; --r ) {
				if ( grid[r][c] != 0 ) {
					col[idx--] = grid[r][c];
				}
			}

			for ( int r = R - 1; r >= 0; --r ) {
				grid[r][c] = col[r];
			}
		}
	}

	private void resetMarked() {
		for ( int r = 0; r < R; ++r ) {
			Arrays.fill( marked[r], false );
		}
	}

	private SameGameMove move( Coord start, boolean zero ) {
		Stack<Coord> flood = new Stack<Coord>();
		flood.push( start );
		char targ = grid[start.r][start.c];
		int sz = 0;

		while ( !flood.isEmpty() ) {
			Coord next = flood.pop();

			if ( marked[next.r][next.c] ) {
				continue;
			}

			if ( grid[next.r][next.c] == targ ) {
				marked[next.r][next.c] = true;
				++sz;

				if ( zero ) {
					grid[next.r][next.c] = 0;
				}

				flood.addAll( next.surrounds( R, C, TYPE ) );
			}
		}

		return new SameGameMove( start, sz );
	}

	private static class SameGameMove {
		private Coord coord;
		private int balls;

		public SameGameMove( Coord coord, int sz ) {
			this.coord = coord;
			this.balls = sz;
		}

	}

	private static class Coord {
		public static enum SurroundType {
			HorizontalVertical,
			HorizontalVerticalDiagonal;
		}

		private static final int[] drhv = new int[] { -1, 0, 1, 0 };
		private static final int[] dchv = new int[] { 0, -1, 0, 1 };
		private static final int[] drhvd = new int[] { -1, -1, 0, 1, 1, 1, 0, -1 };
		private static final int[] dchvd = new int[] { 0, -1, -1, -1, 0, 1, 1, 1, };
		private int r;
		private int c;

		public Coord( int r, int c ) {
			this.r = r;
			this.c = c;
		}

		public List<Coord> surrounds( int R, int C, SurroundType type ) {
			int[] dr = drhv;
			int dc[] = dchv;

			if ( type == SurroundType.HorizontalVerticalDiagonal ) {
				dr = drhvd;
				dc = dchvd;
			}

			List<Coord> cs = new ArrayList<Coord>();
			for ( int i = 0; i < dr.length; ++i ) {
				int nr = r + dr[i];
				int nc = c + dc[i];

				if ( nr >= 0 && nr < R && nc >= 0 && nc < C ) {
					cs.add( new Coord( nr, nc ) );
				}
			}

			return cs;
		}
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

		public int nextInt() {
			String next = next();

			if ( next == null ) {
				return -1;
			}

			return Integer.parseInt( next );
		}
	}

	static class FastIntInputReader {
		private BufferedReader reader;
		private int idx;
		private String next;
		private int len;

		public FastIntInputReader( InputStream stream ) {
			reader = new BufferedReader( new InputStreamReader( stream ) );
		}

		public void next() throws IOException {
			next = reader.readLine().trim();
			idx = 0;
			len = next.length();
		}

		public int nextInt() throws IOException {
			if ( next == null || idx >= len ) {
				next();
			}

			while ( idx < len && next.charAt( idx ) == ' ' ) {
				++idx;
			}

			int num = 0;
			char ch;
			boolean neg = false;
			while ( idx < len && ( ch = next.charAt( idx ) ) != ' ' ) {
				if ( ch == '-' ) {
					neg = true;
				} else {
					num *= 10;
					num += ch - 48;
				}

				++idx;
			}

			return neg ? -num : num;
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
