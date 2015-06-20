package com.kempf.uva339;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.ArrayList;
import java.util.List;
import java.util.Stack;
import java.util.StringTokenizer;

class Main {
	private static final char FILLED = 'a';

	void solve() throws IOException {
		InputReader reader = new InputReader( System.in );
		int gameNum = 1;

		while ( true ) {
			int rows = reader.nextInt();
			int cols = reader.nextInt();

			if ( rows == 0 || cols == 0 ) {
				break;
			}

			if ( gameNum > 1 ) {
				System.out.println();
			}

			System.out.println( String.format( "Grid %d.", gameNum ) );
			char[][] board = buildBoard( rows, cols, reader );
			play( board, reader, rows, cols );

			if ( won( board, rows, cols ) ) {
				System.out.println( "    Game Won" );
			} else {
				dumpGrid( board, rows, cols );
			}

			++gameNum;
			;
		}
	}

	private void dumpGrid( char[][] board, int rows, int cols ) {
		StringBuilder buffer = new StringBuilder( 1024 );

		for ( int r = rows - 1; r >= 0; --r ) {
			buffer.append( "    " );

			for ( int c = 0; c < cols; ++c ) {
				if ( board[r][c] == FILLED ) {
					buffer.append( ' ' );
				} else {
					buffer.append( board[r][c] );
				}

				if ( c == cols - 1l ) {
					buffer.append( '\n' );
				} else {
					buffer.append( ' ' );
				}
			}
		}

		System.out.print( buffer );
	}

	private Coord getMaxPopulatedCoord( char[][] board, int rows, int cols ) {
		int row = 0;
		int col = 0;

		for ( int r = rows - 1; r >= 0; --r ) {
			for ( int c = 0; c < cols; ++c ) {
				if ( board[r][c] != FILLED ) {
					if ( r > row ) {
						row = r;
					}

					if ( c > col ) {
						col = c;
					}
				}
			}
		}

		return new Coord( row, col );
	}

	private boolean won( char[][] board, int rows, int cols ) {
		for ( int r = 0; r < rows; ++r ) {
			for ( int c = 0; c < cols; ++c ) {
				if ( board[r][c] != FILLED ) {
					return false;
				}
			}
		}

		return true;
	}

	private void play( char[][] board, InputReader reader, int rows, int cols ) {
		Stack<FloodState> floodStack = new Stack<FloodState>();

		while ( true ) {
			int row = reader.nextInt();
			int col = reader.nextInt();

			if ( row == 0 && col == 0 ) {
				compact( board, rows, cols );
				break;
			}

			--row;
			--col;
			if ( row >= rows || col >= cols ) {
				continue;
			}

			FloodState nextMove = new FloodState( row, col, board[row][col] );
			boolean havePlay = havePlay( nextMove, board, rows, cols );
			if ( havePlay ) {
				floodStack.push( nextMove );
			}

			while ( !floodStack.isEmpty() ) {
				FloodState state = floodStack.pop();
				Coord cur = state.coord;
				board[cur.row][cur.col] = FILLED;

				for ( Coord adj : state.coord.traversable() ) {
					if ( adj.onBoard( rows, cols ) && board[adj.row][adj.col] == state.targ ) {
						floodStack.push( new FloodState( adj, state.targ ) );
					}
				}
			}

			if ( havePlay ) {
				compact( board, rows, cols );
			}
		}
	}

	private boolean havePlay( FloodState play, char[][] board, int rows, int cols ) {
		if ( play.targ == FILLED ) {
			return false;
		}

		for ( Coord adj : play.coord.traversable() ) {
			if ( adj.onBoard( rows, cols ) ) {
				if ( board[adj.row][adj.col] == play.targ ) {
					return true;
				}
			}
		}

		return false;
	}

	private void compact( char[][] board, int rows, int cols ) {
		dropRows( board, rows, cols );
		slideColumns( board, rows, cols );
	}

	private void slideColumns( char[][] board, int rows, int cols ) {
		char[] row = new char[ cols ];
		Coord maxPop = getMaxPopulatedCoord( board, rows, cols );

		for ( int c = maxPop.col - 1; c >= 0; --c ) {
			if ( isColEmpty( board, rows, c ) ) {
				for ( int r = 0; r < rows; ++r ) {
					System.arraycopy( board[r], 0, row, 0, cols );
					System.arraycopy( row, c + 1, board[r], c, cols - c - 1 );

					board[r][maxPop.col] = FILLED;
				}
			}
		}
	}

	private boolean isColEmpty( char[][] board, int rows, int c ) {
		for ( int r = 0; r < rows; ++r ) {
			if ( board[r][c] != FILLED ) {
				return false;
			}
		}

		return true;
	}

	private void dropRows( char[][] board, int rows, int cols ) {
		for ( int c = 0; c < cols; ++c ) {
			char[] rowVals = new char[ rows ];

			int els = 0;
			for ( int r = 0; r < rows; ++r ) {
				if ( board[r][c] != FILLED ) {
					rowVals[els++] = board[r][c];
				}
			}

			for ( int r = els; r < rows; ++r ) {
				board[r][c] = FILLED;
			}

			while ( els > 0 ) {
				--els;
				board[els][c] = rowVals[els];
			}
		}
	}

	private char[][] buildBoard( int rows, int cols, InputReader reader ) {
		char[][] boards = new char[ rows ][ cols ];

		for ( int r = 0; r < rows; ++r ) {
			for ( int c = 0; c < cols; ++c ) {
				boards[r][c] = reader.next().charAt( 0 );
			}
		}

		return boards;
	}

	private static class Coord {
		private static int[] dr = new int[] { -1, 0, 1, 0 };
		private static int[] dc = new int[] { 0, -1, 0, 1 };

		private int row;
		private int col;

		public Coord( int row, int col ) {
			this.row = row;
			this.col = col;
		}

		public boolean onBoard( int rows, int cols ) {
			return row >= 0 && row < rows && col >= 0 && col < cols;
		}

		public List<Coord> traversable() {
			List<Coord> adj = new ArrayList<Coord>();

			for ( int i = 0; i < dr.length; ++i ) {
				adj.add( new Coord( row + dr[i], col + dc[i] ) );
			}

			return adj;
		}

	}

	private static class FloodState {
		private Coord coord;
		private char targ;

		public FloodState( int row, int col, char targ ) {
			this( new Coord( row, col ), targ );
		}

		public FloodState( Coord coord, char targ ) {
			this.coord = coord;
			this.targ = targ;
		}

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
