package com.kempf.uva556;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.StringTokenizer;

class Main {
	private StringBuilder buffer = new StringBuilder( 16384 );

	void solve() throws IOException {
		String input;
		StringTokenizer data;

		while ( ( input = Main.readln() ) != null ) {
			data = new StringTokenizer( input );

			int rows = Integer.parseInt( data.nextToken() );
			int cols = Integer.parseInt( data.nextToken() );

			if ( rows == 0 && cols == 0 ) {
				break;
			}

			char[][] maze = new char[ rows ][];
			for ( int r = 0; r < rows; ++r ) {
				maze[r] = Main.readln().trim().toCharArray();
			}

			runMaze( maze, rows, cols );
		}

		System.out.print( buffer );
	}

	private void runMaze( char[][] maze, int rows, int cols ) {
		int[][] travs = new int[ rows ][ cols ];
		Coord start = new Coord( rows - 1, 0 );
		Coord loc = new Coord( start );
		travs[start.r][start.c] = 1;
		Bearing bearing = Bearing.East;

		while ( true ) {
			if ( !rightHandOnWall( maze, rows, cols, loc, bearing ) ) {
				bearing = bearing.right();
			}

			while ( true ) {
				Coord nextLoc = loc.next( bearing );

				if ( blocked( maze, rows, cols, nextLoc ) ) {
					bearing = bearing.left();
				} else {
					loc = nextLoc;
					break;
				}
			}

			if ( loc.equals( start ) ) {
				break;
			}

			++travs[loc.r][loc.c];
		}

		printMoves( maze, travs, rows, cols );
	}

	private void printMoves( char[][] maze, int[][] travs, int rows, int cols ) {
		int[] counts = new int[ 5 ];

		for ( int r = 0; r < rows; ++r ) {
			for ( int c = 0; c < cols; ++c ) {
				if ( maze[r][c] != '1' ) {
					++counts[travs[r][c]];
				}
			}
		}

		buffer.append( String.format( "%3d%3d%3d%3d%3d\n", counts[0], counts[1], counts[2], counts[3], counts[4] ) );
	}

	private boolean rightHandOnWall( char[][] maze, int rows, int cols, Coord loc, Bearing bearing ) {
		return !unblocked( maze, rows, cols, loc.onRight( bearing ) );
	}

	private boolean blocked( char[][] maze, int rows, int cols, Coord move ) {
		return !unblocked( maze, rows, cols, move );
	}

	private boolean unblocked( char[][] maze, int rows, int cols, Coord move ) {
		if ( move.r < 0 || move.r >= rows || move.c < 0 || move.c >= cols ) {
			return false;
		}

		return maze[move.r][move.c] != '1';
	}

	private static class Coord {
		private int r;
		private int c;

		public Coord( Coord src ) {
			this( src.r, src.c );
		}

		public Coord( int r, int c ) {
			this.r = r;
			this.c = c;
		}

		public Coord onRight( Bearing bearing ) {
			switch ( bearing ) {
				case North :
					return new Coord( r + Bearing.East.getDr(), c + Bearing.East.getDc() );
				case East :
					return new Coord( r + Bearing.South.getDr(), c + Bearing.South.getDc() );
				case South :
					return new Coord( r + Bearing.West.getDr(), c + Bearing.West.getDc() );
				default:
					return new Coord( r + Bearing.North.getDr(), c + Bearing.North.getDc() );
			}
		}

		public Coord next( Bearing bearing ) {
			return new Coord( r + bearing.getDr(), c + bearing.getDc() );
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

	private static enum Bearing {
		North(
				-1,
				0 ) {
			@Override
			public Bearing left() {
				return West;
			}

			@Override
			public Bearing right() {
				return East;
			}
		},
		East(
				0,
				1 ) {
			@Override
			public Bearing left() {
				return North;
			}

			@Override
			public Bearing right() {
				return South;
			}
		},
		South(
				1,
				0 ) {
			@Override
			public Bearing left() {
				return East;
			}

			@Override
			public Bearing right() {
				return West;
			}
		},
		West(
				0,
				-1 ) {
			@Override
			public Bearing left() {
				return South;
			}

			@Override
			public Bearing right() {
				return North;
			}
		};

		public int getDr() {
			return dr;
		}

		public int getDc() {
			return dc;
		}

		private int dr;
		private int dc;

		private Bearing( int dr, int dc ) {
			this.dr = dr;
			this.dc = dc;
		}

		public abstract Bearing left();

		public abstract Bearing right();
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
