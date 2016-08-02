package com.kempf.uva11343;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.StringTokenizer;

class Main {
	private StringBuilder buffer = new StringBuilder( 16384 );

	void solve() throws IOException {
		InputReader reader = new InputReader( System.in );
		int cases = reader.nextInt();
		List<Segment> segs = new ArrayList<Segment>();

		for ( int i = 0; i < cases; ++i ) {
			int S = reader.nextInt();
			segs.clear();

			for ( int s = 0; s < S; ++s ) {
				segs.add( new Segment( PointFactory.getPoint( reader.nextInt(), reader.nextInt() ),
						PointFactory.getPoint( reader.nextInt(), reader.nextInt() ) ) );
			}

			boolean[] noniso = new boolean[ S ];
			for ( int j = 0; j < S; ++j ) {
				Segment jseg = segs.get( j );

				for ( int k = j + 1; k < S; ++k ) {
					if ( jseg.intersects( segs.get( k ) ) ) {
						noniso[j] = true;
						noniso[k] = true;
					}
				}
			}

			int iso = 0;
			for ( boolean non : noniso ) {
				if ( !non ) {
					++iso;
				}
			}

			buffer.append( iso ).append( '\n' );
		}

		System.out.print( buffer );
	}

	public class UF {
		private int[] id;
		private int[] sz;

		public UF( int N ) {
			id = new int[ N ];
			for ( int i = 0; i < N; ++i ) {
				id[i] = i;
			}

			sz = new int[ N ];
			Arrays.fill( sz, 1 );
		}

		public UF( int[] id, int[] sz ) {
			this.id = id;
			this.sz = sz;
		}

		private int root( int i ) {
			while ( i != id[i] ) {
				id[i] = id[id[i]];
				i = id[i];
			}

			return i;
		}

		public int size( int p ) {
			return sz[root( p )];
		}

		public boolean connected( int p, int q ) {
			return root( p ) == root( q );
		}

		public void union( int p, int q ) {
			int i = root( p );
			int j = root( q );

			if ( i == j ) {
				return;
			}

			if ( sz[i] < sz[j] ) {
				id[i] = j;
				sz[j] += sz[i];
			} else {
				id[j] = i;
				sz[i] += sz[j];
			}
		}
	}

	protected interface IPoint {

		public int getXi();

		public int getYi();

		public double getXd();

		public double getYd();

		public double getDistance( IPoint other );

		public double getR();

		public double getTheta();

	}

	public static class GeoUtil {
		public static double DEFAULT_EPS = 1e-9;

		public static boolean effectivelyZero( double x, double eps ) {
			return Math.abs( x ) < eps;
		}

		public static boolean effectivelyZero( double x ) {
			return effectivelyZero( x, DEFAULT_EPS );
		}

		public static double crossProduct( IPoint p1, IPoint p2 ) {
			return p1.getXd() * p2.getYd() - p2.getXd() * p1.getYd();
		}
	}

	private enum Quadrant {
		I, II, III, IV;

		public static Quadrant fromCoords( double x, double y ) {
			return fromCoords( x, y, GeoUtil.DEFAULT_EPS );
		}

		public static Quadrant fromCoords( double x, double y, double eps ) {
			if ( GeoUtil.effectivelyZero( x, eps ) && GeoUtil.effectivelyZero( y, eps ) ) {
				return Quadrant.I;
			}

			if ( x > 0 || GeoUtil.effectivelyZero( x, eps ) ) {
				return y > 0 || GeoUtil.effectivelyZero( y, eps ) ? Quadrant.I : Quadrant.IV;
			} else {
				return y > 0 || GeoUtil.effectivelyZero( y, eps ) ? Quadrant.II : Quadrant.III;
			}
		}

	}

	private static class Segment {
		private IPoint p1;
		private IPoint p2;

		public Segment( IPoint p1, IPoint p2 ) {
			this.p1 = p1;
			this.p2 = p2;
		}

		public IPoint vector() {
			return PointFactory.getVectorAB( p1, p2 );
		}

		public boolean horizontal() {
			return GeoUtil.effectivelyZero( p1.getYd() - p2.getYd() );
		}

		public boolean vertical() {
			return GeoUtil.effectivelyZero( p1.getXd() - p2.getXd() );
		}

		public boolean intersects( Segment other ) {
			if ( bothHorizonalOrVertical( other ) ) {
				return linesOverlap( other );
			} else {
				return edgesTouch( other ) || boundingBoxesOverlap( other ) && straddles( other );
			}
		}

		/**
		 * Assumes that this is only called on segment that are horizontal or vertical
		 * @param other
		 * @return
		 */
		protected boolean linesOverlap( Segment other ) {
			double totalLength = this.length() + other.length();
			double[] coords = new double[] { p1.getXd(), p2.getXd(), other.p1.getXd(), other.p2.getXd() };

			if ( vertical() ) {
				coords = new double[] { p1.getYd(), p2.getYd(), other.p1.getYd(), other.p2.getYd() };
			}

			Arrays.sort( coords );
			double intersectLen = coords[3] - coords[0];
			return intersectLen < totalLength || GeoUtil.effectivelyZero( totalLength - intersectLen );
		}

		private boolean bothHorizonalOrVertical( Segment other ) {
			if ( vertical() && other.vertical() && GeoUtil.effectivelyZero( p1.getXd() - other.p1.getXd() ) ) {
				return true;
			}

			if ( horizontal() && other.horizontal() && GeoUtil.effectivelyZero( p1.getYd() - other.p1.getYd() ) ) {
				return true;
			}

			return false;
		}

		private boolean edgesTouch( Segment other ) {
			return p1.equals( other.p1 ) || p1.equals( other.p2 ) || p2.equals( other.p1 ) || p2.equals( other.p2 );
		}

		private boolean straddles( Segment other ) {
			return straddles( this, other ) && straddles( other, this );
		}

		private boolean straddles( Segment a, Segment b ) {
			IPoint c = a.vector();

			double ac = GeoUtil.crossProduct( PointFactory.getVectorAB( a.p1, b.p1 ), c );
			double bc = GeoUtil.crossProduct( PointFactory.getVectorAB( a.p1, b.p2 ), c );

			if ( GeoUtil.effectivelyZero( ac, 1e-9 ) || GeoUtil.effectivelyZero( bc, 1e-9 ) ) {
				return true;
			}

			return ac * bc < 0.0;
		}

		private boolean boundingBoxesOverlap( Segment other ) {
			return ( BoundingBox.getBoundingBox( p1, p2 ).overlaps( BoundingBox.getBoundingBox( other.p1, other.p2 ) ) );
		}

		public double length() {
			return Math.sqrt( ( p1.getXd() - p2.getXd() ) * ( p1.getXd() - p2.getXd() ) + ( p1.getYd() - p2.getYd() ) * ( p1.getYd() - p2.getYd() ) );
		}
	}

	private static class BoundingBox {

		public static BoundingBox getBoundingBox( IPoint... points ) {
			double leftx = points[0].getXd();
			double rightx = points[0].getXd();
			double highy = points[0].getYd();
			double lowy = points[0].getYd();

			for ( int i = 1; i < points.length; ++i ) {
				double x = points[i].getXd();
				if ( x < leftx ) {
					leftx = x;
				}
				if ( x > rightx ) {
					rightx = x;
				}

				double y = points[i].getYd();
				if ( y > highy ) {
					highy = y;
				}
				if ( y < lowy ) {
					lowy = y;
				}
			}

			return new BoundingBox( PointFactory.getPoint( leftx, highy ), PointFactory.getPoint( rightx, lowy ) );
		}

		private IPoint ul;
		private IPoint lr;

		public BoundingBox( IPoint ul, IPoint lr ) {
			this.ul = ul;
			this.lr = lr;
		}

		public boolean overlaps( BoundingBox other ) {
			// If one rectangle is on left side of other
			if ( ul.getXd() > other.lr.getXd() || other.ul.getXd() > lr.getXd() ) {
				return false;
			}

			//if the sides touch
			if ( GeoUtil.effectivelyZero( ul.getXd() - other.lr.getXd() ) || GeoUtil.effectivelyZero( other.ul.getXd() - lr.getXd() ) ) {
				return false;
			}

			// If one rectangle is above other
			if ( ul.getYd() < other.lr.getYd() || other.ul.getYd() < lr.getYd() ) {
				return false;
			}

			//if the top touches a bottom
			if ( GeoUtil.effectivelyZero( ul.getYd() - other.lr.getYd() ) || GeoUtil.effectivelyZero( other.ul.getYd() - lr.getYd() ) ) {
				return false;
			}

			return true;
		}
	}

	private static class PointFactory {

		public static IPoint origin() {
			return new IntPoint( 0, 0 );
		}

		public static IPoint getPoint( int x, int y ) {
			return new IntPoint( x, y );
		}

		public static IPoint getPoint( double x, double y ) {
			return new DoublePoint( x, y );
		}

		public static IPoint getPolarPoint( double r, double theta ) {
			return new PolarPoint( r, theta );
		}

		public static IPoint getVectorAB( IPoint A, IPoint B ) {
			return new DoublePoint( B.getXd() - A.getXd(), B.getYd() - A.getYd() );
		}

		private static abstract class AbstractPoint implements IPoint {
			protected double xd;
			protected double yd;
			protected int xi;
			protected int yi;
			protected double r = Double.NaN;
			protected double theta = Double.NaN;

			public AbstractPoint() {

			}

			public AbstractPoint( int x, int y ) {
				this.xi = x;
				this.yi = y;
				this.xd = x;
				this.yd = y;
			}

			public AbstractPoint( double x, double y ) {
				this.xd = x;
				this.yd = y;

				initRoundedIntCoords();
			}

			@Override
			public int getXi() {
				return xi;
			}

			@Override
			public int getYi() {
				return yi;
			}

			@Override
			public double getXd() {
				return xd;
			}

			@Override
			public double getYd() {
				return yd;
			}

			@Override
			public double getDistance( IPoint other ) {
				return Math.sqrt( ( xd - other.getXd() ) * ( xd - other.getXd() ) + ( yd - other.getYd() ) * ( yd - other.getYd() ) );
			}

			@Override
			public double getR() {
				if ( Double.isNaN( r ) ) {
					initPolar();
				}

				return r;
			}

			@Override
			public double getTheta() {
				if ( Double.isNaN( theta ) ) {
					initPolar();
				}

				return theta;
			}

			protected void initRoundedIntCoords() {
				xi = (int) Math.round( xd );
				yi = (int) Math.round( yd );
			}

			protected void initCartesian() {
				xd = r * Math.cos( theta );
				yd = r * Math.sin( theta );

				initRoundedIntCoords();
			}

			@SuppressWarnings( "incomplete-switch" )
			protected void initPolar() {
				if ( GeoUtil.effectivelyZero( xd ) && GeoUtil.effectivelyZero( yd ) ) {
					return; // r and theta are 0.0
				}

				r = Math.sqrt( xd * xd + yd * yd );
				if ( GeoUtil.effectivelyZero( xd ) ) {
					theta = Math.PI / 2.0;

					if ( yd < 0.0 ) {
						theta += Math.PI;
					}

					return;
				} else if ( GeoUtil.effectivelyZero( xd ) ) {
					if ( xd < 0.0 ) {
						theta = Math.PI;
					}

					return;
				} else {
					theta = Math.atan( (double) yd / (double) xd );
				}

				Quadrant quaddy = Quadrant.fromCoords( xd, yd );
				switch ( quaddy ) {
					case II :
					case III :
						theta += Math.PI;
						break;
					case IV :
						theta += 2 * Math.PI;
				}
			}

		}

		private static class PolarPoint extends AbstractPoint {

			public PolarPoint( double r, double theta ) {
				this.r = r;
				this.theta = theta;

				initCartesian();
			}

			@Override
			public int hashCode() {
				final int prime = 31;
				int result = 1;
				long temp;
				temp = Double.doubleToLongBits( r );
				result = prime * result + (int) ( temp ^ ( temp >>> 32 ) );
				temp = Double.doubleToLongBits( theta );
				result = prime * result + (int) ( temp ^ ( temp >>> 32 ) );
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
				AbstractPoint other = (AbstractPoint) obj;
				if ( Double.doubleToLongBits( r ) != Double.doubleToLongBits( other.r ) )
					return false;
				if ( Double.doubleToLongBits( theta ) != Double.doubleToLongBits( other.theta ) )
					return false;
				return true;
			}
		}

		private static class DoublePoint extends AbstractPoint {

			public DoublePoint( double x, double y ) {
				super( x, y );
			}

			@Override
			public int hashCode() {
				final int prime = 31;
				int result = 1;
				long temp;
				temp = Double.doubleToLongBits( xd );
				result = prime * result + (int) ( temp ^ ( temp >>> 32 ) );
				temp = Double.doubleToLongBits( yd );
				result = prime * result + (int) ( temp ^ ( temp >>> 32 ) );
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
				AbstractPoint other = (AbstractPoint) obj;
				if ( Double.doubleToLongBits( xd ) != Double.doubleToLongBits( other.xd ) )
					return false;
				if ( Double.doubleToLongBits( yd ) != Double.doubleToLongBits( other.yd ) )
					return false;
				return true;
			}

		}

		private static class IntPoint extends AbstractPoint {

			public IntPoint( int x, int y ) {
				super( x, y );
			}

			@Override
			public int hashCode() {
				final int prime = 31;
				int result = 1;
				result = prime * result + xi;
				result = prime * result + yi;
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
				AbstractPoint other = (AbstractPoint) obj;
				if ( xi != other.xi )
					return false;
				if ( yi != other.yi )
					return false;
				return true;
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
