package com.kempf.uva10585;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;
import java.util.StringTokenizer;

class Main3 {
	private static final double EPS = 1e-9;
	private StringBuilder buffer = new StringBuilder( 16384 );

	void solve() throws IOException {
		InputReader reader = new InputReader( System.in );
		int cases = reader.nextInt();
		List<Point> pts = new ArrayList<Point>();

		for ( int i = 0; i < cases; ++i ) {
			int P = reader.nextInt();
			Point lowerRight = null;

			for ( int p = 0; p < P; ++p ) {
				Point next = new Point( reader.nextInt(), reader.nextInt() );
				pts.add( next );

				if ( lowerRight == null || next.y < lowerRight.y || ( next.y == lowerRight.y && next.x > lowerRight.x ) ) {
					lowerRight = next;
				}
			}

			if ( P % 2 == 1 ) {
				buffer.append( "no\n" );
			} else {
				pts.remove( lowerRight );
				Collections.sort( pts, new PolarComparator( lowerRight ) );
				pts.add( 0, lowerRight );

				int symidx = P / 2;
				boolean sym = true;
				double x = Double.NaN;
				double y = Double.NaN;

				for ( int j = 0, lim = P / 2; j < lim; ++j ) {
					Point a = pts.get( j );
					Point b = pts.get( symidx + j );

					double xm = ( a.xd + b.xd ) / 2.0;
					double ym = ( a.yd + b.yd ) / 2.0;

					if ( Double.isNaN( x ) ) {
						x = xm;
						y = ym;
					} else if ( Math.abs( xm - x ) > EPS || Math.abs( ym - y ) > EPS ) {
						sym = false;
						break;
					}
				}

				buffer.append( sym ? "yes\n" : "no\n" );
			}
		}

		System.out.print( buffer );
	}

	protected static class Point {
		protected int x;
		protected int y;
		private double xd;
		private double yd;

		public Point( int x, int y ) {
			this.x = x;
			this.y = y;

			this.xd = x;
			this.yd = y;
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

	}

	protected static class PolarComparator implements Comparator<Point> {
		private Point pivot;

		public PolarComparator( Point pivot ) {
			this.pivot = pivot;
		}

		@Override
		public int compare( Point o1, Point o2 ) {
			if ( o1.y == pivot.y && o2.y == pivot.y ) {
				return o1.x - o2.x;
			} else if ( o1.y == pivot.y ) {
				return 1;
			} else if ( o2.y == pivot.y ) {
				return -1;
			}

			return Double.compare( cotan( o1 ), cotan( o2 ) );
		}

		private double cotan( Point o1 ) {
			return -( o1.xd - pivot.xd ) / ( o1.yd - pivot.yd );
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
		new Main3().solve();
	}

}
