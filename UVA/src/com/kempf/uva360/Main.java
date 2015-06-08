package com.kempf.uva360;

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
		InputReader reader = new InputReader( System.in );
		StringTokenizer wallToke = null;

		while ( true ) {
			int rows = reader.nextInt();
			int cols = reader.nextInt();

			if ( rows == 0 && cols == 0 ) {
				break;
			}

			Maze maze = new Maze( rows, cols );
			RoomCoord entrance = new RoomCoord( reader );
			RoomCoord exit = new RoomCoord( reader );

			String roomDesc;
			while ( true ) {
				roomDesc = reader.readln().trim();

				if ( "0".equals( roomDesc ) ) {
					break;
				}

				wallToke = new StringTokenizer( roomDesc );
				int roomId = Integer.parseInt( wallToke.nextToken() );
				while ( wallToke.hasMoreTokens() ) {
					maze.addPassage( roomId, wallToke.nextToken() );
				}
			}

			solveMaze( maze, entrance, exit );
		}
	}

	private void solveMaze( Maze maze, RoomCoord enter, RoomCoord exit ) {
		WallNumber[] walls = WallNumber.values();
		int wallIdx = enter.wall.ordinal();
		++wallIdx;
		Room cur = maze.getRoom( enter.room );
		List<Integer> roomsTraveled = new ArrayList<Integer>();
		roomsTraveled.add( cur.id );
		boolean noSolution = false;

		while ( true ) {
			while ( !cur.hasPassage( walls[wallIdx % 6] ) ) {
				++wallIdx;
			}

			WallNumber wall = walls[wallIdx % 6];
			RoomCoord curCoord = new RoomCoord( cur.id, wall );
			if ( curCoord.equals( enter ) ) {
				noSolution = true;
				break;
			}

			if ( curCoord.equals( exit ) ) {
				break;
			}

		}

	}

	private static class Maze {
		private int rows;
		private int cols;
		private Room[] rooms;
		private int numRooms;

		public Maze( int rows, int cols ) {
			this.rows = rows;
			this.cols = cols;

			init();
		}

		public Room getRoom( int roomId ) {
			return rooms[roomId];
		}

		public RoomCoord getRoomOnWallForRoom( int roomId, WallNumber wall ) {
            
			return null;
		}

		public void addPassage( int roomId, String wall ) {
			rooms[roomId].addPassage( WallNumber.fromStr( wall ) );
		}

		private void init() {
			int numUpperRows = rows / 2 + rows % 2;
			int numLowerRows = rows / 2;
			int numLeftCols = cols / 2 + cols % 2;
			int numRightCols = cols / 2;

			numRooms = numUpperRows * numLeftCols + numLowerRows * numRightCols;
			rooms = new Room[ numRooms + 1 ];

			for ( int i = 1; i < numRooms; ++i ) {
				rooms[i] = new Room( i );
			}
		}
	}

	private static class Room {
		private int id;
		private Set<WallNumber> passages = new HashSet<WallNumber>();

		public Room( int id ) {
			this.id = id;
		}

		public void addPassage( WallNumber wall ) {
			passages.add( wall );
		}

		public boolean hasPassage( WallNumber wall ) {
			return passages.contains( wall );
		}
	}

	private static class RoomCoord {
		private int room;
		private WallNumber wall;

		public RoomCoord( InputReader reader ) {
			room = reader.nextInt();
			wall = WallNumber.fromStr( reader.next() );
		}

		public RoomCoord( int room, WallNumber wall ) {
			this.room = room;
			this.wall = wall;
		}

		@Override
		public int hashCode() {
			final int prime = 31;
			int result = 1;
			result = prime * result + room;
			result = prime * result + ( ( wall == null ) ? 0 : wall.hashCode() );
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
			RoomCoord other = (RoomCoord) obj;
			if ( room != other.room )
				return false;
			if ( wall != other.wall )
				return false;
			return true;
		}

	}

	private static enum WallNumber {
		Top(
				1 ),
		TopRight(
				2 ),
		BottomRight(
				3 ),
		Bottom(
				4 ),
		BottomLeft(
				5 ),
		TopLeft(
				6 );

		public static WallNumber fromStr( String wall ) {
			return WallNumber.values()[wall.charAt( 0 ) - '1'];
		}

		private int num;

		private WallNumber( int num ) {
			this.num = num;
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
