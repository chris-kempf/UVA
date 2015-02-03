package com.kempf.uva109;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Random;

/**
 * @author ckemp_000
 * born on Jan 28, 2015
 */

public class PointTest {

	public void test( int numPoints, int range ) {
		List<Point> points = load( numPoints, range );
		for ( Point p : points ) {
			System.out.println( p );
		}

		System.out.println();
		Collections.sort( points );
		for ( Point p : points ) {
			System.out.println( p );
		}
	}

	private List<Point> load( int numPoints, int range ) {
		int sub = range / 2;
		List<Point> points = new ArrayList<Point>();
		Random randy = new Random( System.currentTimeMillis() );

		for ( int i = 0; i < numPoints; ++i ) {
			points.add( new Point( randy.nextInt( range ) - sub, randy.nextInt( range ) - sub ) );
		}

		return points;
	}

	private static class Point implements Comparable<Point> {
		private static enum Quadrant {
			I( 1 ), II( 2 ), III( 3 ), IV( 3 );

			private int order;

			private Quadrant( int order ) {
				this.order = order;
			}

			public int getOrder() {
				return order;
			}

			public static Quadrant fromPoint( Point point ) {
				if ( point.x >= 0 && point.y >= 0 ) {
					return Quadrant.I;
				} else if ( point.x < 0 && point.y >= 0 ) {
					return Quadrant.II;
				} else if ( point.x < 0 && point.y < 0 ) {
					return Quadrant.III;
				} else {
					return Quadrant.IV;
				}
			}
		}

		private int x;
		private int y;

		public Point( int x, int y ) {
			this.x = x;
			this.y = y;
		}

		@Override
		public String toString() {
			return "Point [x=" + x + ", y=" + y + "]";
		}

		@Override
		public int compareTo( Point other ) {
			int quadDiff = Quadrant.fromPoint( this ).getOrder() - Quadrant.fromPoint( other ).getOrder();

			if ( quadDiff != 0 ) {
				return quadDiff;
			}

			switch ( Quadrant.fromPoint( this ) ) {
				case I :
					return other.x - this.x;
				case II :
					return this.x - other.x;
				case III :
					return other.x - this.x;
				default:
					return this.x - other.x;
			}
		}

	}

	public static void main( String[] args ) {
		new PointTest().test( 5, 8 );
	}

}
