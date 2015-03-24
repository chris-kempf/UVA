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
			Address start = new Address( RoadName.fromDesc( data.nextToken() ), Integer.parseInt( data.nextToken() ) );
			Address end = new Address( RoadName.fromDesc( data.nextToken() ), Integer.parseInt( data.nextToken() ) );
			System.out.println( getDistBetweenAddresses( start, end, manager ) );
		}
	}

	private int getDistBetweenAddresses( Address start, Address end, ObstacleManager manager ) {
		int[][] bestDistsToIntersection = getDistGrid();
		Stack<Move> moves = new Stack<Move>();
		moves.add( getFirstMove( start, manager ) );
		int shortestDistToTarget = Integer.MAX_VALUE;

		while ( !moves.isEmpty() ) {
			Move move = moves.pop();
			Intersection intersection = move.getLocation().getIntersection();
			int distFromIntersectionToEnd = end.distanceToIntersection( intersection );
			if ( distFromIntersectionToEnd != Address.NO_SIMPLE_PATH && distFromIntersectionToEnd <= 100 ) {
				int curDist = move.dist + distFromIntersectionToEnd / 2;

				if ( curDist < shortestDistToTarget ) {
					shortestDistToTarget = curDist;
				}

				continue;
			}

			int streetNumber = intersection.getStreet().getRoadNum();
			int aveNumber = intersection.getAve().getRoadNum();

			if ( move.getDist() < bestDistsToIntersection[streetNumber][aveNumber] ) {
				bestDistsToIntersection[streetNumber][aveNumber] = move.getDist();

				for ( Direction direction : Direction.values() ) {
					Intersection nextIntersection = Intersection.nextInDirection( intersection, direction );

					if ( nextIntersection.isValid() ) {
						if ( manager.canReachIntersectionFromIntersection( intersection, nextIntersection ) ) {
							int distToNext = move.getDist() + 50;

							if ( distToNext < bestDistsToIntersection[nextIntersection.getStreet().getRoadNum()][nextIntersection.getAve()
									.getRoadNum()] ) {
								moves.add( new Move( new Location( nextIntersection ), move.getDist() + 50 ) );
							}
						} else {
							
						}
					}
				}
			}
		}

		return shortestDistToTarget;
	}

	private Move getFirstMove( Address start, ObstacleManager manager ) {
		Direction initialDirection = getInitialDirection( start );
		Intersection intersection = start.getIntersectionForHeading( initialDirection );

		if ( manager.canReachIntersectionFromAddress( intersection, start ) ) {
			return new Move( new Location( intersection ), start.distanceToIntersection( initialDirection ) );
		} else {
			initialDirection = Direction.getOpposite( initialDirection );

			return new Move( new Location( start.getIntersectionForHeading( initialDirection ) ), 50 );
		}
	}

	private int[][] getDistGrid() {
		int[][] bestDistsToIntersection = new int[ 50 ][ 50 ];

		for ( int i = 0; i < 50; ++i ) {
			for ( int j = 0; j < 50; ++j ) {
				bestDistsToIntersection[i][j] = Integer.MAX_VALUE;
			}
		}

		return bestDistsToIntersection;
	}

	private Direction getInitialDirection( Address start ) {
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

		while ( ( obstacle = readNextNonEmptyLine() ) != null ) {
			if ( obstacle.startsWith( "#" ) ) {
				break;
			}

			manager.addObstacle( obstacle );
		}

		return manager;
	}

	protected static class Move {
		private Location location;
		private int dist;

		public Move( Location location, int dist ) {
			this.location = location;
			this.dist = dist;
		}

		public Location getLocation() {
			return location;
		}

		public int getDist() {
			return dist;
		}

	}

	protected static class Intersection {
		public static final Intersection OFF_GRID = new Intersection( RoadName.INVALID_ROAD, null );

		private final RoadName street;
		private final RoadName ave;

		public static Intersection nextInDirection( Intersection current, Direction heading ) {
			return getIntersection( RoadName.next( current.getStreet(), heading ), RoadName.next( current.getAve(), heading ) );
		}

		private static Intersection getIntersection( RoadName nextStreet, RoadName nextAve ) {
			if ( nextStreet.isValid() && nextAve.isValid() ) {
				return new Intersection( nextStreet, nextAve );
			}

			return OFF_GRID;
		}

		public Intersection( String street, String ave ) {
			this.street = RoadName.fromDesc( street );
			this.ave = RoadName.fromDesc( ave );
		}

		public Intersection( RoadName street, RoadName ave ) {
			this.street = street;
			this.ave = ave;
		}

		public boolean onStreet( Intersection other ) {
			return this.street.equals( other.getStreet() );
		}

		public boolean onAve( Intersection other ) {
			return this.ave.equals( other.getAve() );
		}

		public RoadName getStreet() {
			return street;
		}

		public RoadName getAve() {
			return ave;
		}

		public boolean isValid() {
			return !this.equals( OFF_GRID );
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

	protected static class ObstacleManager {
		public static final int OFF_GRID_WEST = -1;
		public static final int OFF_GRID_EAST = 5000;

		private Map<RoadName, List<Obstacle>> keyToObstacles = new HashMap<RoadName, List<Obstacle>>();

		public boolean canReachIntersectionFromIntersection( Intersection current, Intersection target ) {
			if ( current.onStreet( target ) ) {
				int targetAddress = target.getAve().getRoadNum() * 100;
				int currentAddress = current.getAve().getRoadNum() * 100;

				for ( Obstacle obs : getObstacles( current.getStreet() ) ) {
					if ( obs.addressBlocked( targetAddress ) || obs.addressBlocked( currentAddress ) ) {
						return false;
					}
				}
			} else {
				int targetAddress = target.getStreet().getRoadNum() * 100;
				int currentAddress = target.getStreet().getRoadNum() * 100;

				for ( Obstacle obs : getObstacles( current.getAve() ) ) {
					if ( obs.addressBlocked( targetAddress ) || obs.addressBlocked( currentAddress ) ) {
						return false;
					}
				}
			}

			return true;
		}

		public boolean canReachAddressFromIntersection( Intersection intersection, Address address ) {
			if ( address.onStreet() ) {
				int currentAddress = intersection.getAve().getRoadNum() * 100;

				for ( Obstacle obs : getObstacles( intersection.getStreet() ) ) {
					if ( obs.addressBlocked( address.getAddress() ) || obs.addressBlocked( currentAddress ) ) {
						return false;
					}
				}
			} else {
				int currentAddress = intersection.getStreet().getRoadNum() * 100;

				for ( Obstacle obs : getObstacles( intersection.getAve() ) ) {
					if ( obs.addressBlocked( address.getAddress() ) || obs.addressBlocked( currentAddress ) ) {
						return false;
					}
				}
			}

			return true;
		}

		public boolean canReachIntersectionFromAddress( Intersection intersection, Address address ) {
			return canReachAddressFromIntersection( intersection, address );
		}

		public List<Obstacle> getObstacles( RoadName key ) {
			List<Obstacle> obstacleList = keyToObstacles.get( key );

			if ( obstacleList == null ) {
				obstacleList = new ArrayList<Obstacle>();
				keyToObstacles.put( key, obstacleList );
			}

			return obstacleList;
		}

		public void addObstacle( String obstacle ) {
			StringTokenizer data = new StringTokenizer( obstacle );

			String road = data.nextToken();
			Obstacle obs = new Obstacle( Integer.parseInt( data.nextToken() ), Integer.parseInt( data.nextToken() ) );
			addObstacle( RoadName.fromDesc( road ), obs );
		}

		public void addObstacle( RoadName key, Obstacle obstacle ) {
			getObstacles( key ).add( obstacle );
		}
	}

	protected static class Obstacle {
		public static final Obstacle NO_OBSTACLE = new Obstacle( -1, -1 );
		public static final int UNBLOCKED = -1;

		private int startAddress;
		private int endAddress;

		public Obstacle( int startAddress, int endAddress ) {
			if ( startAddress < endAddress ) {
				this.startAddress = startAddress;
				this.endAddress = endAddress;
			} else {
				this.startAddress = endAddress;
				this.endAddress = startAddress;
			}
		}

		public int getStartAddress() {
			return startAddress;
		}

		public int getEndAddress() {
			return endAddress;
		}

		public boolean addressBlocked( int address ) {
			return address >= startAddress && address <= endAddress;
		}

		public int getBlockPointFromAddress( int address ) {
			if ( address <= startAddress ) {
				return startAddress;
			}

			if ( address >= endAddress ) {
				return endAddress;
			}

			return UNBLOCKED;
		}
	}

	protected static class Location {
		private Address address;
		private Intersection intersection;

		public Location( Address address ) {
			this.address = address;
		}

		public Location( Intersection intersection ) {
			this.intersection = intersection;
		}

		public boolean atAddress() {
			return address != null;
		}

		public boolean atIntersection() {
			return intersection != null;
		}

		public Address getAddress() {
			return address;
		}

		public Intersection getIntersection() {
			return intersection;
		}

	}

	protected static class Address {
		public static final int NO_SIMPLE_PATH = -1;

		private final RoadName road;
		private final int address;

		public Address( RoadName road, int address ) {
			this.road = road;
			this.address = address;
		}

		public int distanceToIntersection( Intersection intersection ) {
			if ( onStreet() ) {
				int avenue = intersection.getAve().getRoadNum();
				
				if ( road.equals( intersection.getStreet() ) ) {
					return Math.abs( address - intersection.getAve().getRoadNum() * 100 );
				}
			} else {
				if ( road.equals( intersection.getAve() ) ) {
					return Math.abs( address - intersection.getStreet().getRoadNum() * 100 );
				}
			}

			return NO_SIMPLE_PATH;
		}

		
		public int distanceToIntersection( Direction heading ) {
			if ( onStreet() ) {
				if ( heading == Direction.East ) {
					return address % 100 / 2;
				} else {
					return ( 100 - ( address % 100 ) ) / 2;
				}
			} else {
				if ( heading == Direction.North ) {
					return address % 100 / 2;
				} else {
					return ( 100 - ( address % 100 ) ) / 2;
				}
			}
		}

		public Intersection getIntersectionForHeading( Direction heading ) {
			if ( onStreet() ) {
				if ( heading == Direction.East ) {
					return new Intersection( road, RoadName.fromArgs( RoadType.Avenue, address / 100 + 1 ) );
				} else {
					return new Intersection( road, RoadName.fromArgs( RoadType.Avenue, address / 100 ) );
				}
			} else {
				if ( heading == Direction.North ) {
					return new Intersection( RoadName.fromArgs( RoadType.Avenue, address / 100 ), road );
				} else {
					new Intersection( RoadName.fromArgs( RoadType.Avenue, address / 100 + 1 ), road );
				}
			}

			return null;
		}

		public boolean onStreet() {
			return road.roadType == RoadType.Street;
		}

		public boolean onAve() {
			return road.roadType == RoadType.Avenue;
		}

		public RoadName getRoad() {
			return road;
		}

		public int getAddress() {
			return address;
		}

	}

	protected static class RoadName {
		private static final RoadName INVALID_ROAD = new RoadName( null, -1 );

		private static RoadName[] streets;
		private static RoadName[] aves;

		static {
			streets = new RoadName[ 50 ];
			aves = new RoadName[ 50 ];

			for ( int roadNumber = 0; roadNumber < 50; ++roadNumber ) {
				streets[roadNumber] = new RoadName( RoadType.Street, roadNumber );
				aves[roadNumber] = new RoadName( RoadType.Avenue, roadNumber );
			}
		}

		private final RoadType roadType;
		private final int roadNum;

		public static RoadName fromArgs( RoadType type, int roadNum ) {
			if ( roadNum > 49 || roadNum < 0 ) {
				return INVALID_ROAD;
			}

			if ( type == RoadType.Avenue ) {
				return aves[roadNum];
			}

			return streets[roadNum];
		}

		public static RoadName fromDesc( String desc ) {
			int roadNum = Integer.parseInt( desc.substring( 1 ) );

			if ( desc.startsWith( "A" ) ) {
				return fromArgs( RoadType.Avenue, roadNum );
			}

			if ( desc.startsWith( "S" ) ) {
				return fromArgs( RoadType.Street, roadNum );
			}

			return INVALID_ROAD;
		}

		public static RoadName next( RoadName current, Direction heading ) {
			if ( current.roadType == RoadType.Street && ( heading == Direction.East || heading == Direction.West ) ) {
				return current;
			}

			if ( current.roadType == RoadType.Avenue && ( heading == Direction.North || heading == Direction.South ) ) {
				return current;
			}

			switch ( heading ) {
				case North :
					return fromArgs( RoadType.Street, current.getRoadNum() - 1 );
				case South :
					return fromArgs( RoadType.Street, current.getRoadNum() + 1 );
				case East :
					return fromArgs( RoadType.Avenue, current.getRoadNum() - 1 );
				case West :
					return fromArgs( RoadType.Avenue, current.getRoadNum() + 1 );
			}

			return current;
		}

		public RoadName( RoadType roadType, int roadNum ) {
			this.roadType = roadType;
			this.roadNum = roadNum;
		}

		public boolean isValid() {
			return !this.equals( INVALID_ROAD );
		}

		public RoadType getRoadType() {
			return roadType;
		}

		public int getRoadNum() {
			return roadNum;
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

	protected static enum RoadType {
		Street, Avenue
	}

	protected static enum Direction {
		North, South, East, West;

		public static Direction getOpposite( Direction dir ) {
			switch ( dir ) {
				case North :
					return South;
				case East :
					return West;
				case South :
					return North;
				case West :
					return East;
			}

			return dir;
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
