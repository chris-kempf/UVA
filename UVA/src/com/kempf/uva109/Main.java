package com.kempf.uva109;

import java.io.IOException;
import java.text.DecimalFormat;
import java.text.Format;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import java.util.Stack;
import java.util.StringTokenizer;

class Main {

	void solve() {
		String input;
		StringTokenizer data;
		List<Kingdom> kingdoms = new ArrayList<Kingdom>();

		while ( ( input = Main.readln( 255 ) ) != null ) {
			data = new StringTokenizer( input );
			int numPoints = Integer.parseInt( data.nextToken() );

			if ( numPoints == -1 ) {
				processMissiles( kingdoms );
				break;
			}

			Kingdom kingdom = new Kingdom();
			kingdoms.add( kingdom );
			int pointsProcessed = 0;
			while ( pointsProcessed < numPoints ) {
				input = Main.readln( 255 );
				data = new StringTokenizer( input );

				while ( data.hasMoreTokens() ) {
					kingdom.addPoint( new Point( Integer.parseInt( data.nextToken() ), Integer.parseInt( data.nextToken() ) ) );
					++pointsProcessed;
				}
			}

			kingdom.calcArea();
		}
	}

	private void processMissiles( List<Kingdom> kingdoms ) {
		String input;
		StringTokenizer data;
		double powerOutageArea = 0.0;
		boolean done = false;

		while ( ( input = Main.readln( 255 ) ) != null && !done ) {
			data = new StringTokenizer( input );

			while ( data.hasMoreTokens() ) {
				Point missileAttackPoint = new Point( Integer.parseInt( data.nextToken() ), Integer.parseInt( data.nextToken() ) );

				if ( missileAttackPoint.x < 0 ) {
					done = true;
					break;
				}

				for ( Kingdom kingdom : kingdoms ) {
					if ( kingdom.hasPower() ) {
						if ( kingdom.missileHit( missileAttackPoint ) ) {
							powerOutageArea += kingdom.getArea();
							kingdom.setPower( false );
						}
					}
				}
			}
		}

		Format decimalFormat = new DecimalFormat( "#0.00" );
		System.out.println( decimalFormat.format( powerOutageArea ) );
	}

	private static class Kingdom {
		private static final double EPS = 0.00001;

		private Set<Point> pointSet = new HashSet<Point>();
		private List<Point> points = new ArrayList<Point>();
		private double area;
		private boolean power = true;

		public double getArea() {
			return area;
		}

		public void addPoint( Point point ) {
			pointSet.add( point );
		}

		public boolean hasPower() {
			return power;
		}

		public void setPower( boolean power ) {
			this.power = power;
		}

		public boolean missileHit( Point missile ) {
			double triangleAreas = 0.0;

			for ( int i = 0, limit = points.size(); i < limit; ++i ) {
				triangleAreas += triangleArea( points.get( i ), missile, points.get( ( i + 1 ) % limit ) );
			}

			return Math.abs( triangleAreas - area ) < EPS && !onBoundary( missile );
		}

		private boolean onBoundary( Point missile ) {
			for ( int i = 0, limit = points.size(); i < limit; ++i ) {
				if ( onSegment( points.get( i ), missile, points.get( ( i + 1 ) % limit ) ) ) {
					return true;
				}
			}

			return false;
		}

		private boolean onSegment( Point p, Point q, Point r ) {
			return Math.abs( triangleArea( p, q, r ) ) < EPS;
		}

		private double triangleArea( Point A, Point B, Point C ) {
			double top = A.x * ( B.y - C.y ) + B.x * ( C.y - A.y ) + C.x * ( A.y - B.y );
			return Math.abs( top / 2.0 );
		}

		public void calcArea() {
			GrahamScan scan = new GrahamScan();
			points = scan.getConvexHull( new ArrayList<Point>( pointSet ) );

			for ( int idx = 1, limit = points.size(); idx <= limit; ++idx ) {
				Point im1 = points.get( idx - 1 );
				Point i = points.get( idx % limit );
				area += ( im1.x * i.y ) - ( i.x * im1.y );
			}

			area /= 2.0;
		}

	}

	private static class Point {
		private int x;
		private int y;
		private double r;
		private double theta;

		public static Point polarUsingPAsOrigin( Point p, Point other ) {
			return new Point( other.x - p.x, other.y - p.y );
		}

		public Point( int x, int y ) {
			this.x = x;
			this.y = y;

			this.r = Math.sqrt( x * x + y * y );
			this.theta = Math.atan2( y, x );
		}

		public int getX() {
			return x;
		}

		public int getY() {
			return y;
		}

		public double getR() {
			return r;
		}

		public double getTheta() {
			return theta;
		}

		@Override
		public String toString() {
			return "Point [x=" + x + ", y=" + y + ", r=" + r + ", theta=" + theta + "]";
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

	private static class GrahamScan {

		public List<Point> getConvexHull( List<Point> points ) {
			Point pivot = getPivotPoint( points );
			points.remove( pivot );
			Collections.sort( points, new DeltaThetaWithPivotPointComparator( pivot ) );
			points.add( 0, pivot );

			Stack<Point> convexHull = new Stack<Point>();
			convexHull.push( points.get( 0 ) );
			convexHull.push( points.get( 1 ) );

			for ( int idx = 2; idx < points.size(); ++idx ) {
				Point top = convexHull.pop();

				while ( convexHull.size() > 0 && counterClockwiseTurn( convexHull.peek(), top, points.get( idx ) ) <= 0 ) {
					top = convexHull.pop();
				}

				convexHull.push( top );
				convexHull.push( points.get( idx ) );
			}

			return new ArrayList<Point>( convexHull );
		}

		private int counterClockwiseTurn( Point a, Point b, Point c ) {
			int area = ( b.x - a.x ) * ( c.y - a.y ) - ( b.y - a.y ) * ( c.x - a.x );

			if ( area > 0 ) {
				return 1;
			} else if ( area < 0 ) {
				return -1;
			}

			return 0;
		}

		private Point getPivotPoint( List<Point> points ) {
			Point lowestY = points.get( 0 );

			for ( int idx = 1, limit = points.size(); idx < limit; ++idx ) {
				Point candidate = points.get( idx );

				if ( candidate.getY() < lowestY.getY() || ( candidate.getY() == lowestY.getY() && candidate.getX() > lowestY.getX() ) ) {
					lowestY = candidate;
				}
			}

			return lowestY;
		}
	}

	private static class DeltaThetaWithPivotPointComparator implements Comparator<Point> {
		private Point pivot;

		public DeltaThetaWithPivotPointComparator( Point pivot ) {
			this.pivot = pivot;
		}

		@Override
		public int compare( Point one, Point two ) {
			Point polarToOne = Point.polarUsingPAsOrigin( pivot, one );
			Point polarToTwo = Point.polarUsingPAsOrigin( pivot, two );

			return polarToOne.getTheta() - polarToTwo.getTheta() < 0 ? -1 : 1;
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
