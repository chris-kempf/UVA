package com.kempf.uva132;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;
import java.util.Stack;
import java.util.StringTokenizer;

class Main {

	void solve() throws IOException {
		String input;

		while ( ( input = readNextNonEmptyLine() ) != null ) {
			if ( input.equals( "#" ) ) {
				break;
			}

			processPolygon( input, loadPoint( new StringTokenizer( readNextNonEmptyLine() ) ), loadPolygon() );
		}
	}

	private void processPolygon( String name, Point moment, List<Point> polygon ) {
		int lowestBase = Integer.MAX_VALUE;
		List<Point> hull = new GrahamScan().getConvexHull( polygon );
		int hullVerts = hull.size();

		for ( int i = 0; i <= hullVerts; ++i ) {
			Point left = hull.get( i % hullVerts );
			Point right = hull.get( ( ( i + 1 ) % hullVerts ) );

			EdgeInfo info = getEdgeInfo( left, right, polygon );
			if ( isMoment( left, moment, right ) ) {
				if ( info.baseline < lowestBase ) {
					lowestBase = info.baseline;
				}
			}
		}

		System.out.println( String.format( "%-19s%2d", name, lowestBase ) );
	}

	private boolean isMoment( Point p1, Point cm, Point p2 ) {
		int vw = ( cm.x - p1.x ) * ( p2.x - p1.x ) + ( cm.y - p1.y ) * ( p2.y - p1.y );
		int ww = ( p2.x - p1.x ) * ( p2.x - p1.x ) + ( p2.y - p1.y ) * ( p2.y - p1.y );
		return 0 <= vw && vw <= ww;
	}

	private EdgeInfo getEdgeInfo( Point left, Point right, List<Point> polygon ) {
		List<Point> edge = new ArrayList<Point>();

		for ( Point p : polygon ) {
			if ( !right.equals( p ) && !left.equals( p ) ) {
				if ( collinear( left, p, right ) ) {
					edge.add( p );
				}
			}
		}

		edge.add( right );
		edge.add( left );
		return calcEdgeInfo( edge );
	}

	private EdgeInfo calcEdgeInfo( List<Point> edge ) {
		int leftX = edge.get( 0 ).x;
		int rightX = edge.get( 0 ).x;
		int idx = edge.get( 0 ).idx;

		for ( int i = 1; i < edge.size(); ++i ) {
			Point cur = edge.get( i );

			if ( cur.x < leftX ) {
				leftX = cur.x;
			}

			if ( cur.x > rightX ) {
				rightX = cur.x;
			}

			if ( cur.idx > idx ) {
				idx = cur.idx;
			}
		}

		return new EdgeInfo( idx, leftX, rightX );
	}

	private boolean collinear( Point A, Point B, Point C ) {
		return A.x * ( B.y - C.y ) + B.x * ( C.y - A.y ) + C.x * ( A.y - B.y ) == 0;
	}

	private List<Point> loadPolygon() throws IOException {
		StringTokenizer tokenizer = new StringTokenizer( readNextNonEmptyLine() );
		List<Point> points = new ArrayList<Point>();
		int idx = 1;

		while ( true ) {
			if ( !tokenizer.hasMoreTokens() ) {
				tokenizer = new StringTokenizer( readNextNonEmptyLine() );
			}

			Point point = loadPoint( tokenizer );
			point.setIdx( idx++ );

			if ( point.x == 0 && point.y == 0 ) {
				break;
			}

			points.add( point );
		}

		return points;
	}

	private Point loadPoint( StringTokenizer tokenizer ) {
		return new Point( Integer.parseInt( tokenizer.nextToken() ), Integer.parseInt( tokenizer.nextToken() ) );
	}

	private static class EdgeInfo {
		private int baseline;
		private int leftX;
		private int rightX;

		public EdgeInfo( int baseline, int leftX, int rightX ) {
			this.baseline = baseline;
			this.leftX = leftX;
			this.rightX = rightX;
		}

	}

	private static class Point {
		private int idx;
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

		public int getIdx() {
			return idx;
		}

		public void setIdx( int idx ) {
			this.idx = idx;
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
