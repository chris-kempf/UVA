package com.kempf.uva114;

import java.io.IOException;
import java.util.HashMap;
import java.util.Map;
import java.util.StringTokenizer;

class Main {

	void solve() {
		int[] pinballDimensions = readInts( 2 );
		PinballMachine machine = new PinballMachine( pinballDimensions[0], pinballDimensions[1] );
		machine.setCostForHittingWall( readInt() );

		int numBumpers = readInt();
		for ( int i = 0; i < numBumpers; ++i ) {
			int[] bumper = readInts( 4 );
			machine.addBumper( new Bumper( new Point( bumper[0], bumper[1] ), bumper[2], bumper[3] ) );
		}

		String input = null;
		while ( ( input = Main.readln( 255 ) ) != null ) {
			int[] ball = readInts( input, 4 );
			Pinball pinball = new Pinball( new Point( ball[0], ball[1] ), Direction.fromIntegerInPinballProblem( ball[2] ), ball[3] );
			System.out.println( machine.playBall( pinball ) );
		}

		System.out.println( machine.getTotalScore() );
	}

	protected int[] readInts( String input, int numInts ) {
		int[] ints = new int[ numInts ];
		StringTokenizer data = new StringTokenizer( input );

		for ( int i = 0; i < ints.length; ++i ) {
			ints[i] = Integer.parseInt( data.nextToken() );
		}

		return ints;
	}

	protected int[] readInts( int num ) {
		return readInts( Main.readln( 1024 ), num );
	}

	protected int readInt() {
		String input = Main.readln( 32 );
		StringTokenizer data = new StringTokenizer( input );
		return Integer.parseInt( data.nextToken() );
	}

	private static class Point {
		public static final Point UNSET = new Point( -1, -1 );
		private final int x;
		private final int y;

		public Point( int x, int y ) {
			this.x = x;
			this.y = y;
		}

		public int getX() {
			return x;
		}

		public int getY() {
			return y;
		}

		@Override
		public int hashCode() {
			final int prime = 31;
			int result = 1;
			result = prime * result + x;
			result = prime * result + y;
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
			Point other = (Point) obj;
			if ( x != other.x )
				return false;
			if ( y != other.y )
				return false;
			return true;
		}

	}

	private static enum Direction {
		N( 0, 1 ), E( 1, 0 ), S( 0, -1 ), W( -1, 0 ), Unset( Integer.MIN_VALUE, Integer.MAX_VALUE );

		private int dx;
		private int dy;

		private Direction( int dx, int dy ) {
			this.dx = dx;
			this.dy = dy;
		}

		public static Direction fromIntegerInPinballProblem( int initialDir ) {
			switch ( initialDir ) {
				case 0 :
					return E;
				case 1 :
					return N;
				case 2 :
					return W;
				default:
					return S;
			}
		}

		public static Point nextPoint( Point current, Direction orientation ) {
			return new Point( current.getX() + orientation.dx, current.getY() + orientation.dy );
		}

		public static Direction turnRightFrom( Direction current ) {
			switch ( current ) {
				case N :
					return E;
				case E :
					return S;
				case S :
					return W;
				case W :
					return N;
				default:
					return Unset;
			}
		}

	}

	private static class Pinball {
		private Point location;
		private Direction orientation;
		private int life;
		private int points;

		public Pinball( Point location, Direction orientation, int life ) {
			this.location = location;
			this.orientation = orientation;
			this.life = life;
		}

		public void adjustLife( int lifeChange ) {
			life -= lifeChange;
		}

		public boolean isAlive() {
			return life > 0;
		}

		public void addPoints( int points ) {
			this.points += points;
		}

		public Point getLocation() {
			return location;
		}

		public void setLocation( Point location ) {
			this.location = location;
		}

		public Point getNextMoveWithCurrentOrientation() {
			return Direction.nextPoint( location, orientation );
		}

		public void move( boolean obstructed ) {
			if ( !obstructed ) {
				location = getNextMoveWithCurrentOrientation();
			}

			--life;
		}

		public Direction getOrientation() {
			return orientation;
		}

		public void setOrientation( Direction orientation ) {
			this.orientation = orientation;
		}

		public int getScore() {
			return points;
		}

	}

	private static class Bumper {
		private final Point location;
		private final int value;
		private final int cost;

		public Bumper( Point location, int value, int cost ) {
			this.location = location;
			this.value = value;
			this.cost = cost;
		}

		public Point getLocation() {
			return location;
		}

		public int getPoints() {
			return value;
		}

		public int getCost() {
			return cost;
		}

	}

	private static class PinballMachine {
		private final int rows;
		private final int cols;
		private int costForHittingWall;
		private Map<Point, Bumper> locationToBumper = new HashMap<Point, Bumper>();
		private int totalScore;

		public PinballMachine( int rows, int cols ) {
			this.rows = rows;
			this.cols = cols;
		}

		public void setCostForHittingWall( int costForHittingWall ) {
			this.costForHittingWall = costForHittingWall;
		}

		public void addBumper( Bumper bumper ) {
			locationToBumper.put( bumper.getLocation(), bumper );
		}

		public int playBall( Pinball ball ) {
			Point previous = Point.UNSET;

			while ( ball.isAlive() ) {
				Point currentLocation = ball.getLocation();
				Point nextLocation = ball.getNextMoveWithCurrentOrientation();
				boolean bumped = false;

				if ( willHitBumper( currentLocation ) ) {
					Point bumperLocation = currentLocation;
					ball.setOrientation( Direction.turnRightFrom( ball.getOrientation() ) );
					ball.move( true );
					ball.setLocation( previous );
					bumped = true;

					Bumper bumper = locationToBumper.get( bumperLocation );
					if ( ball.isAlive() ) {
						ball.addPoints( bumper.getPoints() );
					}

					ball.adjustLife( bumper.getCost() );
				} else if ( willHitWall( nextLocation ) ) {
					ball.setOrientation( Direction.turnRightFrom( ball.getOrientation() ) );
					ball.adjustLife( costForHittingWall );
					ball.move( false );
				} else {
					ball.move( false );
				}

				if ( !bumped ) {
					previous = currentLocation;
				}
			}

			totalScore += ball.getScore();
			return ball.getScore();
		}

		private boolean willHitBumper( Point currentLocation ) {
			return locationToBumper.containsKey( currentLocation );
		}

		private boolean willHitWall( Point location ) {
			return location.getX() == 1 || location.getX() == cols || location.getY() == 1 || location.getY() == rows;
		}

		public int getTotalScore() {
			return totalScore;
		}

	}

	static String readln( int maxLg ) {
		byte lin[] = new byte[ maxLg ];
		int lg = 0, car = -1;

		try {
			while ( lg < maxLg ) {
				car = System.in.read();
				if ( ( car < 0 ) || ( car == '\n' ) )
					break;
				lin[lg++] += car;
			}
		} catch ( IOException e ) {
			return ( null );
		}

		if ( ( car < 0 ) && ( lg == 0 ) )
			return ( null );
		return ( new String( lin, 0, lg ) );
	}

	public static void main( String args[] ) {
		Main myWork = new Main();
		myWork.solve();
	}

}
