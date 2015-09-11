package com.kempf.uva11664;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.math.BigInteger;
import java.util.StringTokenizer;

class Main {
	private StringBuilder buffer = new StringBuilder( 16384 );

	void solve() throws IOException {
		InputReader reader = new InputReader( System.in );

		while ( true ) {
			int N = reader.nextInt();
			BigInteger automata = new BigInteger( reader.next() );
			int x = reader.nextInt();
			int y = reader.nextInt();

			if ( N == 0 && automata.equals( BigInteger.ZERO ) && x == 0 && y == 0 ) {
				break;
			}

			simulate( N, automata, x, y );
		}

		System.out.print( buffer );
	}

	private void simulate( int N, BigInteger automata, int x, int y ) {
		Cell[][] board = getBoard( N, automata );
		Location cur = new Location( N - y, x - 1 );
		Location goal = new Location( 0, N - 1 );
		Direction bearing = Direction.North;
		boolean reachedGoal = true;

		while ( !cur.equals( goal ) ) {
			Cell cell = board[cur.row][cur.col];
			board[cur.row][cur.col] = cell.flip();

			if ( cell == Cell.Blue ) {
				bearing = bearing.turnLeft();
			} else {
				bearing = bearing.turnRight();
			}

			Location next = cur.next( bearing );
			if ( !next.onBoard( N ) ) {
				reachedGoal = false;
				break;
			}

			cur = next;
		}

		if ( reachedGoal ) {
			buffer.append( "Yes\n" );
		} else {
			buffer.append( "Kaputt!\n" );
		}
	}

	private Cell[][] getBoard( int N, BigInteger automata ) {
		Cell[][] board = new Cell[ N ][ N ];

		int bitIdx = N * N - 1;
		for ( int r = N - 1; r >= 0; --r ) {
			for ( int c = 0; c < N; ++c ) {
				if ( automata.testBit( bitIdx ) ) {
					board[r][c] = Cell.Red;
				} else {
					board[r][c] = Cell.Blue;
				}

				--bitIdx;
			}
		}

		return board;
	}

	private static class Location {
		private int row;
		private int col;

		public Location( int row, int col ) {
			this.row = row;
			this.col = col;
		}

		public Location next( Direction dir ) {
			return new Location( row + dir.dr, col + dir.dc );
		}

		public boolean onBoard( int N ) {
			return row >= 0 && row < N && col >= 0 && col < N;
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
			Location other = (Location) obj;
			if ( col != other.col )
				return false;
			if ( row != other.row )
				return false;
			return true;
		}

	}

	private static enum Direction {
		North(
				-1,
				0 ) {
			@Override
			public Direction turnRight() {
				return East;
			}

			@Override
			public Direction turnLeft() {
				return West;
			}
		},
		South(
				1,
				0 ) {
			@Override
			public Direction turnRight() {
				return West;
			}

			@Override
			public Direction turnLeft() {
				return East;
			}
		},
		East(
				0,
				1 ) {
			@Override
			public Direction turnRight() {
				return South;
			}

			@Override
			public Direction turnLeft() {
				return North;
			}
		},
		West(
				0,
				-1 ) {
			@Override
			public Direction turnRight() {
				return North;
			}

			@Override
			public Direction turnLeft() {
				return South;
			}
		};

		public abstract Direction turnRight();

		public abstract Direction turnLeft();

		private int dr;
		private int dc;

		private Direction( int dr, int dc ) {
			this.dr = dr;
			this.dc = dc;
		}

	}

	private static enum Cell {
		Blue {

			@Override
			public Cell flip() {
				return Red;
			}

		},
		Red {

			@Override
			public Cell flip() {
				return Blue;
			}

		};

		public abstract Cell flip();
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
