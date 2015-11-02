package com.kempf.uva833;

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
	private static final double EPS = 1e-8;
	private StringBuilder buffer = new StringBuilder( 16384 );

	void solve() throws IOException {
		InputReader reader = new InputReader( System.in );
		int cases = reader.nextInt();
		reader.readln();
		List<Line> lines = new ArrayList<Line>();

		for ( int i = 0; i < cases; ++i ) {
			if ( i > 0 ) {
				buffer.append( '\n' );
			}

			lines.clear();
			int numLines = reader.nextInt();

			for ( int j = 0; j < numLines; ++j ) {
				lines.add( new Line( point( reader ), point( reader ) ) );
			}

			int np = reader.nextInt();
			for ( int j = 0; j < np; ++j ) {
				findDropPoint( point( reader ), lines );
			}

			reader.readln();
		}

		System.out.print( buffer );
	}

	private void findDropPoint( Point point, List<Line> lines ) {
		while ( point.x > EPS ) {
			LineComparator comp = new LineComparator( point );
			Collections.sort( lines, comp );

			Point newPoint = null;
			for ( Line line : lines ) {
				if ( line.xInRange( point ) ) {
					double y = line.evaluate( point.x );

					if ( y <= point.y ) {
						if ( line.slope < 0.0 ) {
							newPoint = line.right;
						} else {
							newPoint = line.left;
						}

						break;
					}
				}
			}

			if ( newPoint == null ) {
				buffer.append( (int) point.x ).append( '\n' );
				return;
			} else {
				point = new Point( newPoint.x, newPoint.y - 1e-5 );
			}
		}
	}

	private Point point( InputReader reader ) {
		return new Point( reader.nextDouble(), reader.nextDouble() );
	}

	private static class LineComparator implements Comparator<Line> {
		private Point point;

		public LineComparator( Point point ) {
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

	private static class Line {
		private double slope;
		private double yIntercept;
		private boolean vertical;
		private Point left;
		private Point right;

		public Line( Point right, Point left ) {
			this.right = right;
			this.left = left;

			if ( left.x > right.x ) {
				this.right = left;
				this.left = right;
			}

			slope = slope( right, left );
			yIntercept = right.y - ( slope * right.x );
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

		private boolean eq( double x1, double x2 ) {
			return Math.abs( x1 - x2 ) < EPS;
		}

		private double slope( Point x1, Point x2 ) {
			if ( eq( x1.x, x2.x ) ) {
				vertical = true;
				return Double.NaN;
			}

			return ( x1.y - x2.y ) / ( x1.x - x2.x );
		}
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
