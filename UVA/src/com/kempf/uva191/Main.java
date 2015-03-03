package com.kempf.uva191;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.StringTokenizer;

class Main {
	private static final double EPS = 0.00001;

	void solve() throws IOException {
		StringTokenizer data;
		int cases = Integer.parseInt( Main.readln().trim() );

		for ( int i = 0; i < cases; ++i ) {
			data = new StringTokenizer( Main.readln() );

			int xstart = Integer.parseInt( data.nextToken() );
			int ystart = Integer.parseInt( data.nextToken() );
			int xend = Integer.parseInt( data.nextToken() );
			int yend = Integer.parseInt( data.nextToken() );

			int xleft = Integer.parseInt( data.nextToken() );
			int ytop = Integer.parseInt( data.nextToken() );
			int xright = Integer.parseInt( data.nextToken() );
			int ybottom = Integer.parseInt( data.nextToken() );

			Segment lineSegment = new Segment( new Point( xstart, ystart ), new Point( xend, yend ) );
			Segment[] rectangleSegments = new Segment[ 4 ];
			rectangleSegments[0] = new Segment( new Point( xleft, ytop ), new Point( xleft, ybottom ) );
			rectangleSegments[1] = new Segment( new Point( xleft, ybottom ), new Point( xright, ybottom ) );
			rectangleSegments[2] = new Segment( new Point( xright, ybottom ), new Point( xright, ytop ) );
			rectangleSegments[3] = new Segment( new Point( xright, ytop ), new Point( xleft, ytop ) );

			double rectArea = Math.abs( xleft - xright ) * Math.abs( ytop - ybottom );
			boolean intersects = isTotallyEnclosedInRectangle( rectArea, lineSegment, rectangleSegments );

			for ( Segment rectangleSegment : rectangleSegments ) {
				if ( lineSegment.intersects( rectangleSegment ) ) {
					intersects = true;
					break;
				}
			}

			System.out.println( intersects ? "T" : "F" );
		}
	}

	private boolean isTotallyEnclosedInRectangle( double rectArea, Segment lineSegment, Segment[] rectangle ) {
		return Math.abs( rectArea - areaWithPoint( lineSegment.p1, rectangle ) ) < EPS
				&& Math.abs( rectArea - areaWithPoint( lineSegment.p2, rectangle ) ) < EPS;
	}

	private double areaWithPoint( Point point, Segment[] rectangle ) {
		double area = 0.0;

		for ( Segment rectSeg : rectangle ) {
			area += triangleArea( rectSeg.p1, point, rectSeg.p2 );
		}

		return area;
	}

	private double triangleArea( Point A, Point B, Point C ) {
		double top = A.x * ( B.y - C.y ) + B.x * ( C.y - A.y ) + C.x * ( A.y - B.y );
		return Math.abs( top / 2.0 );
	}

	private static class Segment {
		private final Point p1;
		private final Point p2;

		public Segment( Point p1, Point p2 ) {
			this.p1 = p1;
			this.p2 = p2;
		}

		public boolean intersects( Segment other ) {
			Vector2D p = new Vector2D( p1.getX(), p1.getY() );
			Vector2D q = new Vector2D( other.p1.getX(), other.p1.getY() );

			Vector2D pPlusR = new Vector2D( p2.getX(), p2.getY() );
			Vector2D qPlusS = new Vector2D( other.p2.getX(), other.p2.getY() );

			Vector2D r = pPlusR.minus( p );
			Vector2D s = qPlusS.minus( q );

			return collinearAndOverlapping( p, q, r, s ) || intersect( p, q, r, s );
		}

		private boolean collinearAndOverlapping( Vector2D p, Vector2D q, Vector2D r, Vector2D s ) {
			if ( collinear( p, q, r, s ) ) {
				return overlapping( p, q, r, s );
			}

			return false;
		}

		private boolean overlapping( Vector2D p, Vector2D q, Vector2D r, Vector2D s ) {
			int qMinusPDotR = q.minus( p ).dot( r );
			int rDotR = r.dot( r );

			if ( qMinusPDotR >= 0 && qMinusPDotR <= rDotR ) {
				return true;
			}

			int pMinusQDotS = p.minus( q ).dot( s );
			int sDotS = s.dot( s );

			return pMinusQDotS >= 0 && pMinusQDotS <= sDotS;
		}

		private boolean collinear( Vector2D p, Vector2D q, Vector2D r, Vector2D s ) {
			return r.cross( s ) == 0 && q.minus( p ).cross( r ) == 0;
		}

		private boolean intersect( Vector2D p, Vector2D q, Vector2D r, Vector2D s ) {
			if ( r.cross( s ) != 0 ) {
				double rCrossS = r.cross( s );

				double t = (double) ( q.minus( p ).cross( s ) ) / rCrossS;
				double u = (double) ( q.minus( p ).cross( r ) ) / rCrossS;

				return t >= 0 && t <= 1 && u >= 0 && u <= 1;
			}

			return false;
		}
	}

	private static class Point {
		private final int x;
		private final int y;

		public Point( int x, int y ) {
			this.x = x;
			this.y = y;
		}

		public int getX() {
			return x;
		}

		public int getY() {
			return y;
		}

	}

	private static class Vector2D {
		private int i;
		private int j;

		public Vector2D( int i, int j ) {
			this.i = i;
			this.j = j;
		}

		public int dot( Vector2D other ) {
			return i * other.i + j * other.j;
		}

		public int cross( Vector2D other ) {
			return i * other.j - j * other.i;
		}

		public Vector2D plus( Vector2D other ) {
			return new Vector2D( i + other.i, j + other.j );
		}

		public Vector2D minus( Vector2D other ) {
			return new Vector2D( i - other.i, j - other.j );
		}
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
