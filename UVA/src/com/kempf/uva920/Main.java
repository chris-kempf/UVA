package com.kempf.uva920;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.StringTokenizer;

class Main {
	private static final double EPS = 1e-8;
	private StringBuilder buffer = new StringBuilder( 16384 );

	void solve() throws IOException {
		InputReader reader = new InputReader( System.in );
		int cases = reader.nextInt();
		List<Point> points = new ArrayList<Point>();

		for ( int i = 0; i < cases; ++i ) {
			points.clear();
			int np = reader.nextInt();

			for ( int j = 0; j < np; ++j ) {
				points.add( point( reader ) );
			}

			Collections.sort( points );
			findRedSnow( points );
		}

		System.out.print( buffer );
	}

	private void findRedSnow( List<Point> points ) {
		double red = 0.0;
		int np = points.size();
		Line line = new Line( points.get( np - 1 ), points.get( np - 2 ) );

		if ( !line.horizontal && line.slope < 0 ) {
			red = Line.dist( line.left, line.right );
		}

		Point highest = line.highest();

		for ( int pidx = np - 3; pidx >= 0; --pidx ) {
			Point next = points.get( pidx );

			if ( next.higher( highest ) ) {
				Point right = points.get( pidx + 1 );
				Line nextLine = new Line( right, next );
				red += Line.dist( nextLine.firstVisible( highest ), next );
				highest = next;
			}
		}

		buffer.append( String.format( "%.2f\n", red ) );
	}

	private Point point( InputReader reader ) {
		return new Point( reader.nextDouble(), reader.nextDouble() );
	}

	private static class Line {
		private double slope;
		private double yIntercept;
		private boolean vertical;
		private boolean horizontal;
		private double xIntercept;
		private Point left;
		private Point right;

		public Line( Point right, Point left ) {
			this.right = right;
			this.left = left;
			slope = slope( right, left );

			if ( Math.abs( slope ) < EPS ) {
				horizontal = true;
			}

			yIntercept = right.y - ( slope * right.x );
		}

		public Point firstVisible( Point highest ) {
			double midx = ( right.x + left.x ) / 2.0;
			double leftx = left.x;
			double rightx = right.x;
			double targety = highest.y;
			double cury = evaluate( midx );
			boolean negSlope = slope < 0.0;

			while ( Math.abs( cury - targety ) > EPS ) {
				if ( negSlope ) {
					if ( cury < targety ) {
						rightx = midx;
					} else {
						leftx = midx;
					}
				} else {
					if ( cury < targety ) {
						leftx = midx;
					} else {
						rightx = midx;
					}
				}

				midx = ( leftx + rightx ) / 2.0;
				cury = evaluate( midx );
			}

			return new Point( midx, targety );
		}

		private double evaluate( double x ) {
			return x * slope + yIntercept;
		}

		public Point highest() {
			if ( left.y > right.y ) {
				return left;
			} else {
				return right;
			}
		}

		public static double dist( Point right, Point left ) {
			double x2 = ( left.x - right.x ) * ( left.x - right.x );
			double y2 = ( left.y - right.y ) * ( left.y - right.y );

			return Math.sqrt( x2 + y2 );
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

		private boolean bothVertical( Line other ) {
			return vertical && other.vertical;
		}

		private boolean eq( double x1, double x2 ) {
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

	private static class IntersectionResult {
		private IntersectionType type;
		private Point intersection;

		public IntersectionResult( IntersectionType type ) {
			this( type, null );
		}

		public IntersectionResult( IntersectionType type, Point intersection ) {
			this.type = type;
			this.intersection = intersection;
		}

	}

	private static enum IntersectionType {
		Point,
		Line,
		None;
	}

	private static class Point implements Comparable<Point> {
		private double x;
		private double y;

		public Point( double x, double y ) {
			this.x = x;
			this.y = y;
		}

		public boolean higher( Point other ) {
			return this.y - other.y > EPS;
		}

		@Override
		public int compareTo( Point o ) {
			double dif = x - o.x;

			if ( Math.abs( dif ) < EPS ) {
				return 0;
			}

			return dif < 0 ? -1 : 1;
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
