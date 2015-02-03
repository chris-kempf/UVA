package com.kempf.uva109;

import java.io.IOException;
import java.text.DecimalFormat;
import java.text.Format;
import java.util.ArrayList;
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
		private List<Point> spanningTree = new ArrayList<Point>();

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
