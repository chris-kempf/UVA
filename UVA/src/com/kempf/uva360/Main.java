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
		RoomCoord cur = enter;
		List<Integer> roomsTraveled = new ArrayList<Integer>();
		roomsTraveled.add( cur.room );
		boolean noSolution = false;

		while ( true ) {
			RoomCoord prev = cur;
			cur = maze.move( cur );

			if ( cur.room == 0 ) {
				if ( prev.room == enter.room ) {
					cur = enter;
				} else {
					cur = exit;
				}
			} else {
				roomsTraveled.add( cur.room );
			}

			if ( cur.equals( enter ) ) {
				noSolution = true;
				break;
			}

			if ( cur.equals( exit ) ) {
				break;
			}
		}

		printResults( roomsTraveled, noSolution );
	}

	private void printResults( List<Integer> roomsTraveled, boolean noSolution ) {
		StringBuilder buffer = new StringBuilder( 4096 );

		for ( int i = 0, limit = roomsTraveled.size(); i < limit; ++i ) {
			if ( i > 0 && i % 20 == 0 ) {
				buffer.append( '\n' );
			}

			buffer.append( roomsTraveled.get( i ) );

			if ( i < limit - 1 && ( i + 1 ) % 20 != 0 ) {
				buffer.append( ' ' );
			}
		}

		System.out.println( buffer );
		if ( noSolution ) {
			System.out.println( "NO SOLUTION" );
		} else {
			System.out.println( "SOLUTION FOUND" );
		}
	}

	protected static class Maze {
		private int rows;
		private int cols;
		private Room[] rooms;
		private int numRooms;
		private int numUpperRows;
		private int numLowerRows;
		private int numLeftCols;
		private int numRightCols;

		public Maze( int cols, int rows ) {
			this.rows = rows;
			this.cols = cols;

			init();
		}

		public Room getRoom( int roomId ) {
			return rooms[roomId - 1];
		}

		public RoomCoord move( RoomCoord cur ) {
			Room currentRoom = getRoom( cur.room );
			Wall[] walls = Wall.values();

			int wallIdx = cur.wall.ordinal() + 5;
			while ( !currentRoom.hasPassage( walls[wallIdx % 6] ) ) {
				--wallIdx;
			}

			Wall wall = Wall.values()[wallIdx % 6];
			return new RoomCoord( currentRoom.getAdjacentRoomId( wall ), Wall.opposite( wall ) );
		}

		public void addPassage( int roomId, String wall ) {
			getRoom( roomId ).addPassage( Wall.fromStr( wall ) );
		}

		private void init() {
			numUpperRows = rows / 2 + rows % 2;
			numLowerRows = rows / 2;
			numLeftCols = cols / 2 + cols % 2;
			numRightCols = cols / 2;

			numRooms = numUpperRows * numLeftCols + numLowerRows * numRightCols;
			rooms = new Room[ numRooms ];

			for ( int i = 0; i < numRooms; ++i ) {
				rooms[i] = new Room( i + 1 );
				initAdjacentRooms( rooms[i], i + 1 );
			}
		}

		private void initAdjacentRooms( Room room, int roomId ) {
			int row = ( roomId - 1 ) % rows;
			int[] roomDeltas = null;

			if ( row < numUpperRows ) {
				roomDeltas = new int[] { -rows, -numUpperRows, numUpperRows, rows, numUpperRows - 1, -( numUpperRows + 1 ) };
			} else {
				roomDeltas = new int[] { -rows, -( numUpperRows - 1 ), numUpperRows + 1, rows, numUpperRows, -numUpperRows };
			}

			for ( Wall wall : Wall.values() ) {
				int ord = wall.ordinal();

				int adjRoom = roomId + roomDeltas[ord];
				if ( adjRoom >= 0 && adjRoom < rooms.length ) {
					room.adjacentRoomIdByWall[ord] = adjRoom;
				}
			}
		}
	}

	protected static class Room {
		private int id;
		private Set<Wall> passages = new HashSet<Wall>();
		private int[] adjacentRoomIdByWall = new int[ 6 ];

		public Room( int id ) {
			this.id = id;
		}

		public int getAdjacentRoomId( Wall wall ) {
			return adjacentRoomIdByWall[wall.ordinal()];
		}

		public void addPassage( Wall wall ) {
			passages.add( wall );
		}

		public boolean hasPassage( Wall wall ) {
			return passages.contains( wall );
		}
	}

	protected static class RoomCoord {
		private int room;
		private Wall wall;

		public RoomCoord( InputReader reader ) {
			room = reader.nextInt();
			wall = Wall.fromStr( reader.next() );
		}

		public RoomCoord( int room, Wall wall ) {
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

	protected static enum Wall {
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

		public static Wall opposite( Wall wall ) {
			switch ( wall ) {
				case Top :
					return Bottom;
				case TopRight :
					return BottomLeft;
				case BottomRight :
					return TopLeft;
				case Bottom :
					return Top;
				case BottomLeft :
					return TopRight;
				case TopLeft :
					return BottomRight;
				default:
					return null;
			}
		}

		public static Wall fromStr( String wall ) {
			return Wall.values()[wall.charAt( 0 ) - '1'];
		}

		private int num;

		private Wall( int num ) {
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
