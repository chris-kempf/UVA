package com.kempf.uva10585;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import java.util.StringTokenizer;

class Main {
	private static final double EPS = 1e-9;
	private StringBuilder buffer = new StringBuilder( 16384 );

	void solve() throws IOException {
		InputReader reader = new InputReader( System.in );
		int cases = reader.nextInt();
		List<Point> pts = new ArrayList<Point>();
		Set<Point> centered = new HashSet<Point>();

		for ( int i = 0; i < cases; ++i ) {
			double xs = 0.0;
			double ys = 0.0;
			pts.clear();
			centered.clear();
			int P = reader.nextInt();

			for ( int p = 0; p < P; ++p ) {
				Point pt = new Point( reader.nextInt(), reader.nextInt() );
				pts.add( pt );
				xs += pt.x;
				ys += pt.y;
			}

			Point centroid = Point.doublePoint( xs / P, ys / P );
			for ( Point p : pts ) {
				Point cent = Point.doublePoint( p.x - centroid.x, p.y - centroid.y );
				centered.add( cent );
				Point ref = Point.reflect180( cent );
				centered.add( ref );
			}

			buffer.append( centered.size() == P ? "yes\n" : "no\n" );
		}

		System.out.print( buffer );
	}

	protected static class Point {

		public static Point doublePoint( double x, double y ) {
			Point p = new Point();

			p.x = x;
			p.y = y;
			p.initCartesian();

			return p;
		}

		public static Point reflect180( Point p ) {
			double theta = p.theta + Math.PI;

			if ( theta > 2 * Math.PI ) {
				theta -= 2 * Math.PI;
			}

			return new Point( p.r, theta );
		}

		private static final double MULT = 1e6;
		protected double x;
		protected double y;
		protected double r;
		protected double theta;
		protected long xl = Long.MAX_VALUE;
		protected long yl = Long.MAX_VALUE;

		public Point() {

		}

		public Point( double r, double theta ) {
			this.r = r;
			this.theta = theta;

			initPolar();
		}

		public Point( int x, int y ) {
			this.x = x;
			this.y = y;

			initCartesian();
		}

		protected void initPolar() {
			toCartesian();
			xl = xl();
			yl = yl();
		}

		protected void initCartesian() {
			toPolar();
			xl = xl();
			yl = yl();
		}

		private void toCartesian() {
			x = r * Math.cos( theta );
			y = r * Math.sin( theta );
		}

		@Override
		public int hashCode() {
			final int prime = 31;
			int result = 1;
			result = prime * result + (int) ( xl ^ ( xl >>> 32 ) );
			result = prime * result + (int) ( yl ^ ( yl >>> 32 ) );
			return result;
		}

		@Override
		public boolean equals( Object obj ) {
			Point other = (Point) obj;

			if ( xl != other.xl )
				return false;
			if ( yl != other.yl )
				return false;
			return true;
		}

		private long xl() {
			return xl == Long.MAX_VALUE ? (long) Math.round( x * MULT ) : xl;
		}

		private long yl() {
			return yl == Long.MAX_VALUE ? (long) Math.round( y * MULT ) : yl;
		}

		@SuppressWarnings( "incomplete-switch" )
		private void toPolar() {
			if ( Quadrant.ez( x ) && Quadrant.ez( y ) ) {
				return; // r and theta are 0.0
			}

			r = Math.sqrt( x * x + y * y );
			if ( Quadrant.ez( x ) ) {
				theta = Math.PI / 2.0;

				if ( y < 0.0 ) {
					theta += Math.PI;
				}

				return;
			} else if ( Quadrant.ez( x ) ) {
				if ( x < 0.0 ) {
					theta = Math.PI;
				}

				return;
			} else {
				theta = Math.atan( (double) y / (double) x );
			}

			Quadrant quaddy = Quadrant.fromCoords( x, y );
			switch ( quaddy ) {
				case II :
				case III :
					theta += Math.PI;
					break;
				case IV :
					theta += 2 * Math.PI;
			}
		}

		public static enum Quadrant {
			I, II, III, IV;

			public static Quadrant fromCoords( double x, double y ) {
				if ( ez( x ) && ez( y ) ) {
					return Quadrant.I;
				}

				if ( x > 0 || ez( x ) ) {
					return y > 0 || ez( y ) ? Quadrant.I : Quadrant.IV;
				} else {
					return y > 0 || ez( y ) ? Quadrant.II : Quadrant.III;
				}
			}

			protected static boolean ez( double x ) {
				return Math.abs( x ) < EPS;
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
