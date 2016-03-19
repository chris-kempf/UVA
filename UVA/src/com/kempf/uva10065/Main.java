package com.kempf.uva10065;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import java.util.Stack;
import java.util.StringTokenizer;

class Main {
	private StringBuilder buffer = new StringBuilder( 16192 );

	void solve() {
		InputReader reader = new InputReader( System.in );
		int N;
		int serial = 1;

		while ( ( N = reader.nextInt() ) != 0 ) {
			buffer.append( "Tile #" ).append( serial++ ).append( "\n" );
			Tile tile = new Tile( N );

			for ( int i = 0; i < N; ++i ) {
				tile.addPoint( new Point( reader.nextInt(), reader.nextInt(), i ) );
			}

			tile.calcArea();
			double area = tile.getArea();
			double empty = 0;

			for ( Point A : tile.hullPoints ) {
				int nextId = ( A.id + 1 ) % N;
				Point B = tile.allPoints.get( nextId );

				if ( !tile.hullPoints.contains( B ) ) {
					nextId = ( B.id + 1 ) % N;
					Point C = tile.allPoints.get( nextId );

					if ( tile.hullPoints.contains( C ) ) {
						System.out.println( tile.triangleArea( A, B, C ) );
						empty += tile.triangleArea( A, B, C );
					}
				}
			}

			buffer.append( "Wasted Space = " ).append( String.format( "%.2f", 100.0 * empty / area ) ).append( "%\n\n" );
		}

		System.out.print( buffer );
	}

	private static class Tile {
		private static final double EPS = 1e-8;

		private List<Point> allPoints;
		private List<Point> hullPoints = new ArrayList<Point>();
		private Set<Point> hullSet = new HashSet<Point>();
		private double area;

		public Tile( int N ) {
			allPoints = new ArrayList<Point>( N );
		}

		public double getArea() {
			return area;
		}

		public void addPoint( Point point ) {
			allPoints.add( point );
		}

		private boolean onSegment( Point p, Point q, Point r ) {
			return Math.abs( triangleArea( p, q, r ) ) < EPS;
		}

		public double triangleArea( Point A, Point B, Point C ) {
			double top = A.x * ( B.y - C.y ) + B.x * ( C.y - A.y ) + C.x * ( A.y - B.y );
			return Math.abs( top / 2.0 );
		}

		public void calcArea() {
			GrahamScan scan = new GrahamScan();
			hullPoints = scan.getConvexHull( allPoints );
			hullSet = new HashSet<Point>( hullPoints );

			for ( int idx = 1, limit = hullPoints.size(); idx <= limit; ++idx ) {
				Point im1 = hullPoints.get( idx - 1 );
				Point i = hullPoints.get( idx % limit );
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
		private int id;

		public static Point polarUsingPAsOrigin( Point p, Point other ) {
			return new Point( other.x - p.x, other.y - p.y, p.y );
		}

		public Point( int x, int y, int id ) {
			this.x = x;
			this.y = y;
			this.id = id;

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

		public double nextDouble() {
			String next = next();

			if ( next == null ) {
				return -1;
			}

			return Double.parseDouble( next );
		}

		public int nextInt() {
			String next = next();

			if ( next == null ) {
				return -1;
			}

			return Integer.parseInt( next );
		}
	}

	static class FastIntInputReader {
		private BufferedReader reader;
		private int idx;
		private String next;
		private int len;

		public FastIntInputReader( InputStream stream ) {
			reader = new BufferedReader( new InputStreamReader( stream ) );
		}

		public void next() throws IOException {
			next = reader.readLine().trim();
			idx = 0;
			len = next.length();
		}

		public int nextInt() throws IOException {
			if ( next == null || idx >= len ) {
				next();
			}

			while ( idx < len && next.charAt( idx ) == ' ' ) {
				++idx;
			}

			int num = 0;
			char ch;
			boolean neg = false;
			while ( idx < len && ( ch = next.charAt( idx ) ) != ' ' ) {
				if ( ch == '-' ) {
					neg = true;
				} else {
					num *= 10;
					num += ch - 48;
				}

				++idx;
			}

			return neg ? -num : num;
		}
	}

	public static void main( String args[] ) {
		Main myWork = new Main();
		myWork.solve();
	}

}
