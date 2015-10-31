package com.kempf.uva378;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.StringTokenizer;

class Main {
	private StringBuilder buffer = new StringBuilder( 16384 );

	void solve() throws IOException {
		InputReader reader = new InputReader( System.in );
		int cases = reader.nextInt();
		buffer.append( "INTERSECTING LINES OUTPUT\n" );

		for ( int i = 0; i < cases; ++i ) {
			Line line1 = new Line( point( reader ), point( reader ) );
			Line line2 = new Line( point( reader ), point( reader ) );

			IntersectionResult result = line1.intersect( line2 );
			if ( line1.vertical && !line2.vertical ) {
				result = line2.intersect( line1 );
			}

			if ( result.type == IntersectionType.None ) {
				buffer.append( "NONE\n" );
			} else if ( result.type == IntersectionType.Line ) {
				buffer.append( "LINE\n" );
			} else {
				buffer.append( String.format( "%s %.2f %.2f\n", "POINT", result.intersection.x, result.intersection.y ) );
			}
		}

		buffer.append( "END OF OUTPUT\n" );
		System.out.print( buffer );
	}

	private Point point( InputReader reader ) {
		return new Point( reader.nextDouble(), reader.nextDouble() );
	}

	private static class Line {
		private static final double EPS = 1e-8;
		private double slope;
		private double yIntercept;
		private boolean vertical;
		private double xIntercept;

		public Line( Point x1, Point x2 ) {
			slope = slope( x1, x2 );
			yIntercept = x1.y - ( slope * x1.x );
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

	private static class Point {
		private double x;
		private double y;

		public Point( double x, double y ) {
			this.x = x;
			this.y = y;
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
