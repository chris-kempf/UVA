package com.kempf.uva556;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.StringTokenizer;

class Main {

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
	}

	private void runMaze( char[][] maze, int rows, int cols ) {
		int[][] travs = new int[ rows ][ cols ];
		Coord start = new Coord( rows - 1, 0 );
		Coord cur = new Coord( start );
		travs[start.r][start.c] = 1;
		Dir dir = Dir.East;

		do {

		} while ( !start.equals( cur ) );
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

	private static enum Dir {
		East( 0, 1 ), North( -1, 0 ), West( 0, -1 ), South( 1, 0 );

		public static Dir turn( Dir from ) {
			switch ( from ) {
				case East :
					return North;
				case North :
					return West;
				case West :
					return South;
				case South :
					return East;
			}

			return from;
		}

		private int dr;
		private int dx;

		private Dir( int dr, int dx ) {
			this.dr = dr;
			this.dx = dx;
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
