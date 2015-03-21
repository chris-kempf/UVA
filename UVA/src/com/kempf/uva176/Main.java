package com.kempf.uva176;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Stack;
import java.util.StringTokenizer;

class Main {

	void solve() throws IOException {
		processAddresses( loadObstacles() );
	}

	private void processAddresses( ObstacleManager manager ) throws IOException {
		String addresses;
		StringTokenizer data;

		while ( ( addresses = readNextNonEmptyLine() ) != null ) {
			if ( addresses.startsWith( "#" ) ) {
				break;
			}

			data = new StringTokenizer( addresses );
			Address start = new Address( new RoadName( data.nextToken() ), Integer.parseInt( data.nextToken() ) );
			Address end = new Address( new RoadName( data.nextToken() ), Integer.parseInt( data.nextToken() ) );
			move( start, end, manager );
		}
	}

	private void move( Address start, Address end, ObstacleManager manager ) {
		int[][] bestDistsToIntersection = new int[ 50 ][ 50 ];
		Stack<Move> moves = new Stack<Move>();
	}

	private int blockedAt( Direction heading, RoadName road, ObstacleManager manager ) {
		return -1;
	}

	private Direction getDirection( Address start ) {
		if ( start.onAve() ) {
			if ( start.address % 2 == 1 ) {
				return Direction.South;
			} else {
				return Direction.North;
			}
		} else {
			if ( start.address % 2 == 1 ) {
				return Direction.West;
			} else {
				return Direction.East;
			}
		}
	}

	private ObstacleManager loadObstacles() throws IOException {
		ObstacleManager manager = new ObstacleManager();
		String obstacle = null;
		StringTokenizer data;

		while ( ( obstacle = readNextNonEmptyLine() ) != null ) {
			if ( obstacle.startsWith( "#" ) ) {
				break;
			}

			data = new StringTokenizer( obstacle );

			String road = data.nextToken();
			Obstacle obs = new Obstacle( Integer.parseInt( data.nextToken() ), Integer.parseInt( data.nextToken() ) );
			manager.addObstacle( new RoadName( road ), obs );
		}

		return manager;
	}

	private static class Move {
		private Direction heading;
		private Intersection intersection;
		private int dist;
	}

	private static class Intersection {
		private final RoadName street;
		private final RoadName ave;

		public Intersection( RoadName street, RoadName ave ) {
			this.street = street;
			this.ave = ave;
		}

		@Override
		public int hashCode() {
			final int prime = 31;
			int result = 1;
			result = prime * result + ( ( ave == null ) ? 0 : ave.hashCode() );
			result = prime * result + ( ( street == null ) ? 0 : street.hashCode() );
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
			Intersection other = (Intersection) obj;
			if ( ave == null ) {
				if ( other.ave != null )
					return false;
			} else if ( !ave.equals( other.ave ) )
				return false;
			if ( street == null ) {
				if ( other.street != null )
					return false;
			} else if ( !street.equals( other.street ) )
				return false;
			return true;
		}

	}

	private static class ObstacleManager {
		private Map<RoadName, List<Obstacle>> keyToObstacles = new HashMap<RoadName, List<Obstacle>>();

		public Obstacle getObstacle( RoadName road, int address, Direction heading ) {

			return Obstacle.NO_OBSTACLE;
		}

		public void addObstacle( RoadName key, Obstacle obstacle ) {
			List<Obstacle> obstacleList = keyToObstacles.get( key );

			if ( obstacleList == null ) {
				obstacleList = new ArrayList<Obstacle>();
				keyToObstacles.put( key, obstacleList );
			}

			obstacleList.add( obstacle );
		}
	}

	private static class Obstacle {
		public static final Obstacle NO_OBSTACLE = new Obstacle( -1, -1 );

		private int startAddress;
		private int endAddress;

		public Obstacle( int startAddress, int endAddress ) {
			this.startAddress = startAddress;
			this.endAddress = endAddress;
		}

	}

	private static class Address {
		private final RoadName road;
		private final int address;

		public Address( RoadName road, int address ) {
			this.road = road;
			this.address = address;
		}

		public boolean onStreet() {
			return road.roadType == RoadType.Street;
		}

		public boolean onAve() {
			return road.roadType == RoadType.Avenue;
		}

	}

	private static class RoadName {
		private RoadType roadType;
		private int roadNum;

		public RoadName( String desc ) {
			this.roadType = desc.startsWith( "A" ) ? RoadType.Avenue : RoadType.Street;
			this.roadNum = Integer.parseInt( desc.substring( 1 ) );
		}

		@Override
		public int hashCode() {
			final int prime = 31;
			int result = 1;
			result = prime * result + roadNum;
			result = prime * result + ( ( roadType == null ) ? 0 : roadType.hashCode() );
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
			RoadName other = (RoadName) obj;
			if ( roadNum != other.roadNum )
				return false;
			if ( roadType != other.roadType )
				return false;
			return true;
		}

	}

	private static enum RoadType {
		Street, Avenue
	}

	private static enum SideOfOddAddresses {
		Right, Left
	}

	private static enum Direction {
		North( SideOfOddAddresses.Left ), South( SideOfOddAddresses.Right ), East( SideOfOddAddresses.Left ), West( SideOfOddAddresses.Right );

		private SideOfOddAddresses oddSide;

		private Direction( SideOfOddAddresses oddSide ) {
			this.oddSide = oddSide;
		}
	}

	private String readNextNonEmptyLine() throws IOException {
		String input = Main.readln();

		while ( input.trim().isEmpty() ) {
			input = Main.readln();
		}

		return input;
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
