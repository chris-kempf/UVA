package com.kempf.uva11473;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.ArrayList;
import java.util.List;
import java.util.StringTokenizer;

class Main {
	private StringBuilder buffer = new StringBuilder( 16384 );

	void solve() throws IOException {
		InputReader reader = new InputReader( System.in );
		int cases = reader.nextInt();

		for ( int i = 1; i <= cases; ++i ) {
			int intersections = reader.nextInt();
			int trees = reader.nextInt();
			Arborist a = new Arborist();

			for ( int p = 0; p < intersections; ++p ) {
				a.addPoint( new Point( reader.nextDouble(), reader.nextDouble() ) );
			}

			buffer.append( "Road #" ).append( i ).append( ":\n" );
			for ( Point spot : a.plant( trees ) ) {
				buffer.append( String.format( "%.2f %.2f%n", spot.x, spot.y ) );
			}
			buffer.append( '\n' );
		}

		System.out.print( buffer );
	}

	private static class Arborist {
		private List<RoadSegment> segments = new ArrayList<RoadSegment>();
		private Point next;
		private double roadLength;
		private double[] cumDists;

		public List<Point> plant( int trees ) {
			List<Point> treeSpots = new ArrayList<Point>();

			double divisor = trees - 1.0;
			if ( firstCoincidentWithLast() ) {
				divisor = trees;
			}
			treeSpots.add( segments.get( 0 ).p1 );
			initDists();

			double spacing = roadLength / divisor;
			double nextTree = spacing;

			int segIdx = 0;
			int treesPlaced = 1;
			int treesToPlace = firstCoincidentWithLast() ? trees : trees - 1;
			while ( treesPlaced < treesToPlace && segIdx < cumDists.length ) {
				double left = 0.0;
				if ( segIdx != 0 ) {
					left = cumDists[segIdx - 1];
				}
				double right = cumDists[segIdx];

				if ( nextTree > left && nextTree < right || Math.abs( left - nextTree ) < RoadSegment.EPS
						|| Math.abs( right - nextTree ) < RoadSegment.EPS ) {

					treeSpots.add( segments.get( segIdx ).pointAt( nextTree - left ) );
					nextTree += spacing;
					++treesPlaced;
				} else {
					++segIdx;
				}
			}

			if ( !firstCoincidentWithLast() ) {
				treeSpots.add( segments.get( segments.size() - 1 ).p2 );
			}

			return treeSpots;
		}

		private void initDists() {
			cumDists = new double[ segments.size() ];
			cumDists[0] = segments.get( 0 ).length();

			for ( int segidx = 1, numSegs = segments.size(); segidx < numSegs; ++segidx ) {
				cumDists[segidx] = cumDists[segidx - 1] + segments.get( segidx ).length();
			}
		}

		public boolean firstCoincidentWithLast() {
			RoadSegment first = segments.get( 0 );
			RoadSegment last = segments.get( segments.size() - 1 );

			return first.p1.equals( last.p2 );
		}

		public void addPoint( Point p ) {
			if ( next != null ) {
				RoadSegment line = new RoadSegment( next, p );
				roadLength += line.length();
				segments.add( line );
			}

			next = p;
		}
	}

	protected static class RoadSegment {
		public static final double EPS = 1e-10;
		private Point p1;
		private Point p2;

		public RoadSegment( Point p1, Point p2 ) {
			this.p1 = p1;
			this.p2 = p2;
		}

		public Point pointAt( double dist ) {
			Point left = new Point( p1 );
			Point right = new Point( p2 );

			while ( left.dist( right ) > EPS ) {
				Point mid = new Point( ( left.x + right.x ) / 2.0, ( right.y + left.y ) / 2.0 );
				double distToMid = p1.dist( mid );

				if ( distToMid > dist ) {
					right = mid;
				} else {
					left = mid;
				}
			}

			return left;
		}

		public double length() {
			return p1.dist( p2 );
		}
	}

	protected static class Point {
		private String canonical;
		protected double x;
		protected double y;

		public Point( Point orig ) {
			this( orig.x, orig.y );
		}

		public Point( double x, double y ) {
			this.x = x;
			this.y = y;
		}

		public double dist( Point o ) {
			return Math.sqrt( ( x - o.x ) * ( x - o.x ) + ( y - o.y ) * ( y - o.y ) );
		}

		private String canonical() {
			if ( canonical == null ) {
				canonical = String.format( "%.10f %.10f", x, y );
			}

			return canonical;
		}

		@Override
		public int hashCode() {
			return canonical().hashCode();
		}

		@Override
		public boolean equals( Object obj ) {
			return canonical().equals( ( (Point) obj ).canonical() );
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
