package com.kempf.uva10902;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.StringTokenizer;

class Main {
	private static final double EPS = 1e-8;

	void solve() throws IOException {
		InputReader reader = new InputReader( System.in );
		StringBuilder buffer = new StringBuilder( 8096 );
		int sticks;
		List<Line> tops = new ArrayList<Line>();
		List<Line> temp = new ArrayList<Line>();

		while ( ( sticks = reader.nextInt() ) != 0 ) {
			tops.clear();

			for ( int j = 1; j <= sticks; ++j ) {
				temp.clear();
				Line next = new Line( point( reader ), point( reader ), j );

				for ( Line top : tops ) {
					IntersectionResult intersection = next.intersect( top );
					
					if ( intersection.type != IntersectionType.None ) {
						
					}
				}
			}
		}
	}

	private Point point( InputReader reader ) {
		return new Point( reader.nextDouble(), reader.nextDouble() );
	}

	protected static class Line {
		private static final double EPS = 1e-8;
		private double slope;
		private double yIntercept;
		private boolean vertical;
		private double xIntercept;
		private Point left;
		private Point right;
		private int id;

		public Line( Point right, Point left ) {
			this( right, left, 0 );
		}

		public Line( Point right, Point left, int id ) {
			this.right = right;
			this.left = left;
			this.id = id;

			slope = slope( right, left );
			yIntercept = right.y - ( slope * right.x );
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
			return point.x >= left.x && point.x <= right.x;
		}

		public double evaluate( double x ) {
			if ( eq( left.x, x ) ) {
				return left.y;
			} else if ( eq( right.x, x ) ) {
				return right.y;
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

		public Point( double x, double y ) {
			this.x = x;
			this.y = y;
		}

	}

	protected static class PointByXComparator implements Comparator<Point> {

		@Override
		public int compare( Point o1, Point o2 ) {
			double xDif = o1.x - o2.x;

			if ( Math.abs( xDif ) < EPS ) {
				return 0;
			} else if ( xDif < 0.0 ) {
				return -1;
			} else {
				return 1;
			}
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
