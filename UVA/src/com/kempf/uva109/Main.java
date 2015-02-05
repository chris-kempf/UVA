package com.kempf.uva109;

import java.io.IOException;
import java.text.DecimalFormat;
import java.text.Format;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.LinkedList;
import java.util.List;
import java.util.StringTokenizer;

class Main {

	void solve() {
		String input;
		StringTokenizer data;
		List<Kingdom> kingdoms = new ArrayList<Kingdom>();

		while ( ( input = Main.readln( 255 ) ) != null ) {
			data = new StringTokenizer( input );
			int numPoints = Integer.parseInt( data.nextToken() );

			if ( numPoints == -1 ) {
				processMissiles( kingdoms );
			}

			Kingdom kingdom = new Kingdom();
			kingdoms.add( kingdom );
			int pointsProcessed = 0;
			while ( pointsProcessed < numPoints ) {
				input = Main.readln( 255 );
				data = new StringTokenizer( input );
				kingdom.addPoint( new Point( Integer.parseInt( data.nextToken() ), Integer.parseInt( data.nextToken() ) ) );
				++pointsProcessed;
			}

			kingdom.calcArea();
		}
	}

	private void processMissiles( List<Kingdom> kingdoms ) {
		String input;
		StringTokenizer data;
		double powerOutageArea = 0.0;

		while ( ( input = Main.readln( 255 ) ) != null ) {
			data = new StringTokenizer( input );
			Point missileAttackPoint = new Point( Integer.parseInt( data.nextToken() ), Integer.parseInt( data.nextToken() ) );

			for ( Kingdom kingdom : kingdoms ) {
				if ( kingdom.hasPower() ) {
					if ( kingdom.missileHit( missileAttackPoint ) ) {
						powerOutageArea += kingdom.getArea();
						kingdom.setPower( false );
					}
				}
			}
		}

		Format decimalFormat = new DecimalFormat( "##.00" );
		System.out.println( decimalFormat.format( powerOutageArea ) );
	}

	private static class Kingdom {
		private List<Point> points = new ArrayList<Point>();
		private double area;
		private boolean power = true;

		public double getArea() {
			return area;
		}

		public void addPoint( Point point ) {
			points.add( point );
		}

		public boolean hasPower() {
			return power;
		}

		public void setPower( boolean power ) {
			this.power = power;
		}

		public boolean missileHit( Point missile ) {

			return false;
		}

		public void calcArea() {
			double[][] dists = new double[ points.size() ][ points.size() ];

		}

		/**
		 * To calc area
		 * 1) calc mst
		 * 2) use the polygon area formula on the leaves of the mst in counterclockwise order to get the area
		 * 3) store tree so we can do some crazy vector shit for caling missile hits
		 */

	}

	private static class Point {
		private int x;
		private int y;
		private double r;
		private double theta;

		public Point( int x, int y ) {
			this.x = x;
			this.y = y;

			this.r = Math.sqrt( x * x + y * y );
			this.theta = Math.atan2( y, x );
		}

		public int getX() {
			return x;
		}

		public int getY() {
			return y;
		}

		public double getR() {
			return r;
		}

		public double getTheta() {
			return theta;
		}

	}

	private static class GrahamScan {
		private List<Point> points;

		public GrahamScan( List<Point> points ) {
			this.points = points;
		}

		public List<Point> getPoints() {
			return points;
		}

		public void setPoints( List<Point> points ) {
			this.points = points;
		}

		public List<Point> getConvexHull() {
			Point pivot = getPivotPoint();
			Collections.sort( points, new DeltaThetaWithPivotPointComparator( pivot ) );

			LinkedList<Point> convexHull = new LinkedList<Point>();
			//            convexHull.add(  )
			return null;
		}

		private Point getPivotPoint() {
			Point lowestY = points.get( 0 );

			for ( int idx = 1, limit = points.size(); idx < limit; ++idx ) {
				Point candidate = points.get( idx );

				if ( candidate.getY() < lowestY.getY() || ( candidate.getY() == lowestY.getY() && candidate.getX() < lowestY.getX() ) ) {
					lowestY = candidate;
				}
			}

			return lowestY;
		}
	}

	private static class DeltaThetaWithPivotPointComparator implements Comparator<Point> {
		private Point pivot;

		public DeltaThetaWithPivotPointComparator( Point pivot ) {
			this.pivot = pivot;
		}

		@Override
		public int compare( Point one, Point two ) {
			double deltaOne = one.getTheta() - pivot.getTheta();
			double deltaTwo = two.getTheta() - pivot.getTheta();

			return deltaOne < deltaTwo ? -1 : 1;
		}

	}

	static String readln( int maxLg ) {
		byte lin[] = new byte[ maxLg ];
		int lg = 0, car = -1;

		try {
			while ( lg < maxLg ) {
				car = System.in.read();
				if ( ( car < 0 ) || ( car == '\n' ) )
					break;
				lin[lg++] += car;
			}
		} catch ( IOException e ) {
			return ( null );
		}

		if ( ( car < 0 ) && ( lg == 0 ) )
			return ( null );
		return ( new String( lin, 0, lg ) );
	}

	public static void main( String args[] ) {
		Main myWork = new Main();
		myWork.solve();
	}

}
