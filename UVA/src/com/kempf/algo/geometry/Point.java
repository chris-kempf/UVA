package com.kempf.algo.geometry;

public class Point implements Comparable<Point> {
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

	private static final double TWO_PI = Math.PI * 2;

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
		return theta < 0 ? theta + TWO_PI : theta;
	}

	@Override
	public String toString() {
		return "Point [x=" + x + ", y=" + y + ", r=" + r + ", theta=" + getTheta() + "]";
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
