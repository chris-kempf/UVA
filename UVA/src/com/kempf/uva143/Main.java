package com.kempf.uva143;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.StringTokenizer;

class Main {
	private static final double EPS = 1E-9;

	void solve() throws IOException {
		String input;
		StringTokenizer data;
		Point[] points = getCandidatePoints();

		while ( ( input = Main.readln() ) != null ) {
			data = new StringTokenizer( input );

			Point A = getPoint( data );
			Point B = getPoint( data );
			Point C = getPoint( data );

			if ( allZeros( A, B, C ) ) {
				break;
			}

			int count = 0;
			if ( collinear( A, B, C ) ) {
				count = getCollinearTreeCount( A, B, C, points );
			} else {
				count = getTreeCount( A, B, C, points );
			}

			System.out.println( String.format( "%4d", count ) );
		}
	}

	private boolean collinear( Point A, Point B, Point C ) {
		return Math.abs( triangleArea( A, B, C ) ) < EPS;
	}

	private boolean allZeros( Point A, Point B, Point C ) {
		return A.zeroPoint() && B.zeroPoint() && C.zeroPoint();
	}

	private Point getPoint( StringTokenizer tokenizer ) {
		return new Point( Double.parseDouble( tokenizer.nextToken() ), Double.parseDouble( tokenizer.nextToken() ) );
	}

	private int getCollinearTreeCount( Point A, Point B, Point C, Point[] points ) {
		int count = 0;
		double minX = Math.min( A.x, Math.min( B.x, C.x ) );
		double maxX = Math.max( A.x, Math.max( B.x, C.x ) );
		double minY = Math.min( A.y, Math.min( B.y, C.y ) );
		double maxY = Math.max( A.y, Math.max( B.y, C.y ) );

		double triangleArea = triangleArea( A, B, C );
		for ( Point point : points ) {
			if ( pointIsOnOrInside( A, B, C, point, triangleArea ) ) {
				if ( point.x >= minX && point.x <= maxX && point.y >= minY && point.y <= maxY ) {
					++count;
				}
			}
		}

		return count;
	}

	private int getTreeCount( Point A, Point B, Point C, Point[] points ) {
		int count = 0;

		double triangleArea = triangleArea( A, B, C );
		for ( Point point : points ) {
			if ( pointIsOnOrInside( A, B, C, point, triangleArea ) ) {
				++count;
			}
		}

		return count;
	}

	public boolean pointIsOnOrInside( Point A, Point B, Point C, Point checkPoint, double area ) {
		double compositeTriangleAreas = triangleArea( A, checkPoint, B ) + triangleArea( B, checkPoint, C ) + triangleArea( C, checkPoint, A );

		return Math.abs( compositeTriangleAreas - area ) < EPS;
	}

	private double triangleArea( Point A, Point B, Point C ) {
		double top = A.x * ( B.y - C.y ) + B.x * ( C.y - A.y ) + C.x * ( A.y - B.y );
		return Math.abs( top / 2.0 );
	}

	private Point[] getCandidatePoints() {
		Point[] points = new Point[ 99 * 99 ];
		int idx = 0;

		for ( double x = 1; x < 100.0; x += 1.0 ) {
			for ( double y = 1; y < 100; y += 1.0 ) {
				points[idx++] = new Point( x, y );
			}
		}

		return points;
	}

	private static class Point {
		private double x;
		private double y;

		public Point( double x, double y ) {
			this.x = x;
			this.y = y;
		}

		public boolean zeroPoint() {
			return Math.abs( x ) < EPS && Math.abs( y ) < EPS;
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
