package com.kempf.uva438;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.StringTokenizer;

class Main {
	private static final double EPS = 1e-8;
	private StringBuilder buffer = new StringBuilder( 16384 );

	void solve() throws IOException {
		InputReader reader = new InputReader( System.in );

		while ( true ) {
			double x1 = reader.nextDouble();

			if ( Double.isNaN( x1 ) ) {
				break;
			}

			Point p1 = new Point( x1, reader.nextDouble() );
			Point p2 = new Point( reader.nextDouble(), reader.nextDouble() );
			Point p3 = new Point( reader.nextDouble(), reader.nextDouble() );

		}

		System.out.print( buffer );
	}

	private static class Line {
		private Point p1;
		private Point p2;

		public Line( Point p1, Point p2 ) {
			this.p1 = p1;
			this.p2 = p2;
		}

		public double slope() {
			return ( p1.y - p2.y ) / ( p1.x - p2.x );
		}

		public Point intersection( Line other ) {
			if ( isSpecial() && !other.isSpecial() ) {
				return intersectOneSpecial( this, other );
			} else if ( !isSpecial() && other.isHorizontal() ) {
				return intersectOneSpecial( other, this );
			} else if ( isSpecial() && other.isSpecial() ) {
				return intersectBothSpecial( this, other );
			} else {
				return intersectNonSpecial( other );
			}
		}

		private boolean isVertical() {
			return Math.abs( p1.x - p2.x ) < EPS;
		}

		private boolean isHorizontal() {
			return Math.abs( p1.y - p2.y ) < EPS;
		}

		private boolean isSpecial() {
			return isHorizontal() || isVertical();
		}

		private Point intersectNonSpecial( Line other ) {
			return null;
		}

		private Point intersectBothSpecial( Line special1, Line special2 ) {
			return null;
		}

		private Point intersectOneSpecial( Line special, Line regular ) {
			return null;
		}
	}

	private static class Point {
		private double x;
		private double y;

		public Point( double x, double y ) {
			this.x = x;
			this.y = y;
		}

		public Point midpoint( Point other ) {
			return new Point( ( x + other.x ) / 2, ( y + other.y ) / 2 );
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
				return Double.NaN;
			}

			return Double.parseDouble( next );
		}

		public long nextLong() {
			String next = next();

			if ( next == null ) {
				return -1;
			}

			return Long.parseLong( next );
		}

		public int nextInt() {
			String next = next();

			if ( next == null ) {
				return -1;
			}

			return Integer.parseInt( next );
		}
	}

	public static void main( String args[] ) throws IOException {
		new Main().solve();
	}

}
