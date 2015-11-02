package com.kempf.uva1249;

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

		while ( true ) {
			Point A = point( reader );
			Point B = point( reader );
			Point C = point( reader );
			Point D = point( reader );
			Point E = point( reader );
			Point F = point( reader );

			if ( A.zero() && B.zero() && C.zero() && D.zero() && E.zero() && F.zero() ) {
				break;
			}

			process( A, B, C, triangleArea( D, E, F ) );
		}

		System.out.print( buffer );
	}

	private double triangleArea( Point D, Point E, Point F ) {
		Line base = new Line( D, E );
		Point bisect = new Point( ( D.x + E.x ) / 2.0, ( D.y + E.y ) / 2.0 );
		Line height = new Line( bisect, F );
		return 0.5 * base.length() * height.length();
	}

	private void process( Point A, Point B, Point C, double area ) {
		Line ab = new Line( A, B );
		Line ac = new Line( A, C );
		double length = ab.length();
		double width = area / length;

	}

	private Point point( InputReader reader ) {
		return new Point( reader.nextDouble(), reader.nextDouble() );
	}

	private static class Line {
		private double slope;
		private double yIntercept;
		private boolean vertical;
		private Point a;
		private Point b;

		public Line( Point a, Point b ) {
			this.a = a;
			this.b = b;

			slope = slope( b, b );
			yIntercept = b.y - ( slope * b.x );
		}

		public double length() {
			return Math.sqrt( ( a.x - b.x ) * ( a.x - b.x ) + ( a.y - b.y ) * ( a.y - b.y ) );
		}

		public Point endPointWithLength( double length ) {

			return null;
		}

		public double evaluate( double x ) {
			if ( eq( a.x, x ) ) {
				return a.y;
			} else if ( eq( b.x, x ) ) {
				return b.y;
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

		public boolean zero() {
			return x < EPS && y < EPS;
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
