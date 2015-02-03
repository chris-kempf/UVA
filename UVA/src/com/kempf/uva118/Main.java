package com.kempf.uva118;

import java.io.IOException;
import java.util.HashSet;
import java.util.Set;
import java.util.StringTokenizer;

class Main {

	void solve() {
		String input = Main.readln( 255 );
		StringTokenizer data = new StringTokenizer( input );

		RobotGrid grid = new RobotGrid( Integer.parseInt( data.nextToken() ), Integer.parseInt( data.nextToken() ) );
		while ( ( input = Main.readln( 255 ) ) != null ) {
			data = new StringTokenizer( input );
			Point robotStart = new Point( Integer.parseInt( data.nextToken() ), Integer.parseInt( data.nextToken() ) );
			Direction orientation = Direction.valueOf( data.nextToken() );
			Robot robot = new Robot( robotStart, orientation );

			grid.setRobot( robot );
			input = Main.readln( 255 );
			data = new StringTokenizer( input );
			char[] instructions = data.nextToken().toCharArray();
			int idx = 0;
			boolean onGrid = true;

			while ( idx < instructions.length && onGrid ) {
				if ( !grid.move( RobotCommand.valueOf( instructions[idx] + "" ) ) ) {
					onGrid = false;
					printRobotResult( robot, true );
				}

				++idx;
			}

			if ( onGrid ) {
				printRobotResult( robot, false );
			}
		}
	}

	private void printRobotResult( Robot robot, boolean lost ) {
		if ( lost ) {
			System.out.println( robot.getLocation().getX() + " " + robot.getLocation().getY() + " " + robot.getOrientation() + " LOST" );
		} else {
			System.out.println( robot.getLocation().getX() + " " + robot.getLocation().getY() + " " + robot.getOrientation() );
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

		public static Point nextPoint( Point current, Direction orientation ) {
			return new Point( current.getX() + orientation.dx, current.getY() + orientation.dy );
		}

		public static Direction turnLeftFrom( Direction current ) {
			switch ( current ) {
				case N :
					return W;
				case E :
					return N;
				case S :
					return E;
				case W :
					return S;
				default:
					return Unset;
			}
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

	private static enum RobotCommand {
		F, R, L;
	}

	private static class Robot {
		private Point location;
		private Direction orientation;

		public Robot( Point location, Direction orientation ) {
			this.location = location;
			this.orientation = orientation;
		}

		public void move( RobotCommand command ) {
			switch ( command ) {
				case F :
					location = Direction.nextPoint( location, orientation );
					break;
				case R :
					orientation = Direction.turnRightFrom( orientation );
					break;
				case L :
					orientation = Direction.turnLeftFrom( orientation );
					break;
			}
		}

		public Direction getOrientation() {
			return orientation;
		}

		public void setLocation( Point location ) {
			this.location = location;
		}

		public Point getLocation() {
			return location;
		}
	}

	private static class Point {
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

	private static class RobotGrid {
		private int maxX;
		private int maxY;
		private Set<Point> robotStenchPoints = new HashSet<Point>();
		private Robot robot;

		public RobotGrid( int maxX, int maxY ) {
			this.maxX = maxX;
			this.maxY = maxY;
		}

		public void setRobot( Robot robot ) {
			this.robot = robot;
		}

		public boolean move( RobotCommand command ) {
			Point last = robot.getLocation();
			robot.move( command );

			if ( robotOffGrid() ) {
				if ( robotStenchPoints.contains( last ) ) {
					robot.setLocation( last );
				} else {
					robot.setLocation( last );
					robotStenchPoints.add( last );
					return false;
				}
			}

			return true;
		}

		private boolean robotOffGrid() {
			int robotX = robot.getLocation().getX();

			if ( robotX < 0 || robotX > maxX ) {
				return true;
			}

			int robotY = robot.getLocation().getY();
			return !( robotY >= 0 && robotY <= maxY );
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
