package com.kempf.uva10927;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;
import java.util.StringTokenizer;

class Main {
	private static final double EPS = 1e-11;
	private StringBuilder buffer = new StringBuilder( 8096 );
	private Comparator<Point> xDec = new PointByXDecComparator();
	private Comparator<Point> xy = new PointByXYIncComparator();

	void solve() throws IOException {
		InputReader reader = new InputReader( System.in );
		Comparator<Line> slopeComp = new SlopeComparator();
		int N;
		List<Line> lines = new ArrayList<Line>();
		List<Point> verts = new ArrayList<Point>();
		List<Point> horizIV = new ArrayList<Point>();
		List<Point> horizI = new ArrayList<Point>();
		List<Point> invisible = new ArrayList<Point>();
		int setid = 1;

		while ( ( N = reader.nextInt() ) != 0 ) {
			buffer.append( "Data set " ).append( setid++ ).append( ":\n" );
			lines.clear();
			invisible.clear();
			verts.clear();
			horizIV.clear();
			horizI.clear();

			for ( int i = 0; i < N; ++i ) {
				Point point = point( reader );
				Line line = new Line( Point.ORIGIN, point );

				if ( line.isHorizontal() ) {
					if ( line.b.getXInt() < 0 ) {
						horizIV.add( line.b );
					} else {
						horizI.add( line.b );
					}
				} else if ( line.isVertical() ) {
					verts.add( line.b );
				} else {
					lines.add( line );
				}
			}

			Collections.sort( lines, slopeComp );
			processLines( lines, invisible );
			processPoints( verts, invisible );
			processPoints( horizIV, invisible );
			processPoints( horizI, invisible );

			if ( invisible.isEmpty() ) {
				buffer.append( "All the lights are visible.\n" );
			} else {
				buffer.append( "Some lights are not visible:\n" );
				Collections.sort( invisible, xy );

				for ( int i = 0, limit = invisible.size(); i < limit; ++i ) {
					Point next = invisible.get( i );
					buffer.append( "x = " ).append( next.getXInt() ).append( ", y = " ).append( next.getYInt() );

					if ( i == limit - 1 ) {
						buffer.append( ".\n" );
					} else {
						buffer.append( ";\n" );
					}
				}
			}
		}

		System.out.print( buffer );
	}

	private void processLines( List<Line> lines, List<Point> invisible ) {
		List<Point> points = new ArrayList<Point>();
		double referenceSlope = Double.NaN;

		for ( int i = 0, limit = lines.size(); i < limit; ++i ) {
			Line line = lines.get( i );
			Point cur = line.b;

			if ( points.isEmpty() ) {
				referenceSlope = line.slope;
				points.add( cur );
			} else {
				if ( Line.eq( referenceSlope, line.slope ) ) {
					points.add( cur );
				} else {
					processPoints( points, invisible );
					points.clear();
					referenceSlope = line.slope;
					points.add( cur );
				}
			}
		}

		processPoints( points, invisible );
	}

	private void processPoints( List<Point> points, List<Point> invisible ) {
		if ( points.isEmpty() ) {
			return;
		}

		Point referencePoint = points.get( 0 );
		if ( referencePoint.getXInt() < 0 ) {
			Collections.sort( points, xDec );
		} else {
			Collections.sort( points, xy );
		}

		int blocking = points.get( 0 ).getHeightInt();
		for ( int i = 1, limit = points.size(); i < limit; ++i ) {
			Point next = points.get( i );

			if ( next.getHeightInt() <= blocking ) {
				invisible.add( next );
			} else {
				blocking = next.getHeightInt();
			}
		}
	}

	private Point point( InputReader reader ) {
		return new Point( reader.nextDouble(), reader.nextDouble(), reader.nextDouble() );
	}

	protected static class Line {
		private double slope;
		private double yIntercept;
		private boolean vertical;
		private boolean horizontal;
		private double xIntercept;
		private Point b;
		private Point a;

		public Line( Point a, Point b ) {
			this.a = a;
			this.b = b;

			slope = slope( a, b );

			if ( eq( slope, 0.0 ) ) {
				horizontal = true;
			}
			yIntercept = a.y - ( slope * a.x );
		}

		public double getSlope() {
			return slope;
		}

		public double getyIntercept() {
			return yIntercept;
		}

		public boolean isVertical() {
			return vertical;
		}

		public boolean isHorizontal() {
			return horizontal;
		}

		public double getxIntercept() {
			return xIntercept;
		}

		public IntersectionResult intersect( Line other ) {
			if ( bothVertical( other ) ) {
				if ( eq( xIntercept, other.xIntercept ) ) {
					return new IntersectionResult( IntersectionType.Line );
				} else {
					return new IntersectionResult( IntersectionType.None );
				}
			} else if ( eq( slope, other.slope ) ) {
				if ( eq( yIntercept, other.yIntercept ) ) {
					return new IntersectionResult( IntersectionType.Line );
				} else {
					return new IntersectionResult( IntersectionType.None );
				}
			} else {
				if ( other.vertical ) {
					return new IntersectionResult( IntersectionType.Point, new Point( other.xIntercept, slope * other.xIntercept + yIntercept ) );
				} else {
					double m = slope - other.slope;
					double b = other.yIntercept - yIntercept;
					double x = b / m;
					double y = slope * x + yIntercept;

					return new IntersectionResult( IntersectionType.Point, new Point( x, y ) );
				}
			}
		}

		public boolean xInRange( Point point ) {
			return point.x >= b.x && point.x <= a.x;
		}

		public double evaluate( double x ) {
			if ( eq( b.x, x ) ) {
				return b.y;
			} else if ( eq( a.x, x ) ) {
				return a.y;
			}

			return x * slope + yIntercept;
		}

		private boolean bothVertical( Line other ) {
			return vertical && other.vertical;
		}

		public static boolean eq( double x1, double x2 ) {
			return Math.abs( x1 - x2 ) < EPS;
		}

		private double slope( Point x1, Point x2 ) {
			if ( eq( x1.x, x2.x ) ) {
				vertical = true;
				xIntercept = x1.x;
				return Double.NaN;
			}

			return ( x1.y - x2.y ) / ( x1.x - x2.x );
		}
	}

	protected static class SlopeComparator implements Comparator<Line> {

		@Override
		public int compare( Line o1, Line o2 ) {
			double slopeDiff = o1.getSlope() - o2.getSlope();

			if ( Math.abs( slopeDiff ) < EPS ) {
				return 0;
			} else if ( slopeDiff < 0.0 ) {
				return -1;
			} else {
				return 1;
			}
		}

	}

	protected static class LineAtXComparator implements Comparator<Line> {
		private Point point;

		public LineAtXComparator( Point point ) {
			this.point = point;
		}

		@Override
		public int compare( Line o1, Line o2 ) {
			double y1 = o1.evaluate( point.x );
			double y2 = o2.evaluate( point.x );

			if ( Math.abs( y1 - y2 ) < EPS ) {
				return 0;
			} else if ( y1 > y2 ) {
				return -1;
			} else {
				return 1;
			}
		}

	}

	protected static class IntersectionResult {
		private final IntersectionType type;
		private final Point intersection;

		public IntersectionResult( IntersectionType type ) {
			this( type, null );
		}

		public IntersectionResult( IntersectionType type, Point intersection ) {
			this.type = type;
			this.intersection = intersection;
		}

		public IntersectionType getType() {
			return type;
		}

		public Point getIntersection() {
			return intersection;
		}

	}

	protected static enum IntersectionType {
		Point,
		Line,
		None;
	}

	protected static class Point {
		public static final Point ORIGIN = new Point( 0.0, 0.0 );
		private double x;
		private double y;
		private double z;

		public Point( double x, double y ) {
			this( x, y, 0.0 );
		}

		public Point( double x, double y, double z ) {
			this.x = x;
			this.y = y;
			this.z = z;
		}

		public int getXInt() {
			return (int) x;
		}

		public int getYInt() {
			return (int) y;
		}

		public int getHeightInt() {
			return (int) z;
		}

		@Override
		public int hashCode() {
			final int prime = 31;
			int result = 1;
			long temp;
			temp = Double.doubleToLongBits( x );
			result = prime * result + (int) ( temp ^ ( temp >>> 32 ) );
			temp = Double.doubleToLongBits( y );
			result = prime * result + (int) ( temp ^ ( temp >>> 32 ) );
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
			if ( Double.doubleToLongBits( x ) != Double.doubleToLongBits( other.x ) )
				return false;
			if ( Double.doubleToLongBits( y ) != Double.doubleToLongBits( other.y ) )
				return false;
			return true;
		}

	}

	protected static abstract class AbstractPointComparator implements Comparator<Point> {

		protected int comp( double dif ) {
			if ( Math.abs( dif ) < EPS ) {
				return 0;
			} else if ( dif < 0.0 ) {
				return -1;
			} else {
				return 1;
			}
		}

	}

	protected static class PointByXDecComparator extends AbstractPointComparator {

		@Override
		public int compare( Point o1, Point o2 ) {
			return comp( o2.x - o1.x );
		}

	}

	protected static class PointByXIncComparator extends AbstractPointComparator {

		@Override
		public int compare( Point o1, Point o2 ) {
			return comp( o1.x - o2.x );
		}

	}

	protected static class PointByXYIncComparator extends AbstractPointComparator {

		@Override
		public int compare( Point o1, Point o2 ) {
			int comp = comp( o1.x - o2.x );

			if ( comp != 0 ) {
				return comp;
			}

			return comp( o1.y - o2.y );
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
		Main solver = new Main();

		try {
			solver.solve();
		} catch ( Throwable t ) {
			t.printStackTrace();
		}
	}

}
