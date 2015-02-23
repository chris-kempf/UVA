package com.kempf.uva184;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import java.util.StringTokenizer;

class Main {

	void solve() throws IOException {
		String input;
		StringTokenizer data;
		Set<Point> points = new HashSet<Point>();
		boolean done = false;

		while ( ( input = Main.readln() ) != null && !done ) {
			data = new StringTokenizer( input );

			while ( data.hasMoreTokens() ) {
				int x = Integer.parseInt( data.nextToken() );
				int y = Integer.parseInt( data.nextToken() );

				if ( x == 0 && y == 0 ) {
					if ( !points.isEmpty() ) {
						calcLines( new ArrayList<Point>( points ) );
						points.clear();
					} else {
						done = true;
					}
				} else {
					points.add( new Point( x, y ) );
				}
			}
		}
	}

	private void calcLines( List<Point> points ) {
		Collections.sort( points );
		int numPoints = points.size();
		List<Line> lines = new ArrayList<Line>();

		for ( int i = 0; i < numPoints; ++i ) {
			for ( int j = i + 1; j < numPoints; ++j ) {
				Line line = new Line( points.get( i ), points.get( j ) );

				for ( int k = j + 1; k < numPoints; ++k ) {
					if ( k != i && k != j ) {
						Point cur = points.get( k );

						if ( line.onLine( cur ) ) {
							line.addPoint( cur );
						}
					}
				}

				if ( line.numPoints() >= 3 ) {
					addLine( lines, line );
				}
			}
		}

		if ( !lines.isEmpty() ) {
			System.out.println( "The following lines were found:" );
			for ( Line line : lines ) {
				Collections.sort( line.points );

				for ( Point point : line.points ) {
					System.out.print( point );
				}

				System.out.println();
			}
		} else {
			System.out.println( "No lines were found" );
		}
	}

	private void addLine( List<Line> existing, Line newLine ) {
		for ( Line line : existing ) {
			if ( line.containsAllOfOther( newLine ) ) {
				return;
			}
		}

		existing.add( newLine );
	}

	private static class Line {
		private List<Point> points = new ArrayList<Point>();
		private RiseRun riseRun;
		private Point canonical;

		public Line( Point one, Point two ) {
			points.add( one );
			points.add( two );
			canonical = one;
			riseRun = RiseRun.getSlope( one, two );
		}

		public boolean containsAllOfOther( Line other ) {
			return points.containsAll( other.points );
		}

		public void addPoint( Point point ) {
			points.add( point );
		}

		public boolean onLine( Point other ) {
			return riseRun.onSameLine( RiseRun.getSlope( canonical, other ) );
		}

		public int numPoints() {
			return points.size();
		}
	}

	private static class RiseRun {
		private int rise;
		private int run;

		public static RiseRun getSlope( Point one, Point two ) {
			return new RiseRun( one.y - two.y, one.x - two.x );
		}

		public RiseRun( int rise, int run ) {
			this.rise = rise;
			this.run = run;

			int gcd = gcd( rise < 0 ? -rise : rise, run < 0 ? -run : run );
			this.rise /= gcd;
			this.run /= gcd;
		}

		public boolean onSameLine( RiseRun other ) {
			return ( rise == other.rise && run == other.run ) || ( -rise == other.rise && -run == other.run );
		}

		private int gcd( int a, int b ) {
			while ( b != 0 ) {
				int temp = b;
				b = a % b;
				a = temp;
			}

			return a;
		}
	}

	private static class Point implements Comparable<Point> {
		private int x;
		private int y;

		public Point( int x, int y ) {
			this.x = x;
			this.y = y;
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

		@Override
		public String toString() {
			return String.format( "(%4d,%4d)", x, y );
		}

		@Override
		public int compareTo( Point o ) {
			int diffx = x - o.x;

			if ( diffx != 0 ) {
				return diffx;
			}

			return y - o.y;
		}

	}

	private String readNextNonEmptyLine() throws IOException {
		String input = Main.readln();

		while ( input.trim().isEmpty() ) {
			input = Main.readln();
		}

		return input;
	}

	private static BufferedReader br = new BufferedReader( new InputStreamReader( System.in ), 65536 );

	static String readln() throws IOException {
		return br.readLine();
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
