package com.kempf.uva476;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.ArrayList;
import java.util.List;
import java.util.StringTokenizer;

class Main {

	private static final double SENTINEL = 9999.9;

	void solve() throws IOException {
		InputReader reader = new InputReader( System.in );
		List<Rect> rects = new ArrayList<Rect>();
		boolean loadingRects = true;
		int pointIdx = 1;

		while ( true ) {
			if ( loadingRects ) {
				String type = reader.next();

				if ( "*".equals( type ) ) {
					loadingRects = false;
				} else {
					rects.add( new Rect( reader.nextDouble(), reader.nextDouble(), reader.nextDouble(), reader.nextDouble() ) );
				}
			} else {
				double x = reader.nextDouble();

				if ( Math.abs( SENTINEL - x ) < Rect.EPS ) {
					break;
				} else {
					processPoint( pointIdx, x, reader.nextDouble(), rects );
				}

				++pointIdx;
			}
		}
	}

	private void processPoint( int pointIdx, double x, double y, List<Rect> rects ) {
		boolean contained = false;
		int rectIdx = 1;

		for ( Rect rect : rects ) {
			if ( rect.contains( x, y ) ) {
				contained = true;
				System.out.println( String.format( "Point %d is contained in figure %d", pointIdx, rectIdx ) );
			}

			++rectIdx;
		}

		if ( !contained ) {
			System.out.println( String.format( "Point %d is not contained in any figure", pointIdx ) );
		}
	}

	private static class Rect {
		public static final double EPS = 10e-9;
		private double[] xs = new double[ 4 ];
		private double[] ys = new double[ 4 ];
		private double area;

		public Rect( double ulx, double uly, double lrx, double lry ) {
			area = ( lrx - ulx ) * ( uly - lry );

			xs[0] = ulx;
			xs[1] = ulx;
			xs[2] = lrx;
			xs[3] = lrx;

			ys[0] = uly;
			ys[1] = lry;
			ys[2] = lry;
			ys[3] = uly;
		}

		private boolean contains( double x, double y ) {
			double triangleAreas = 0.0;

			for ( int i = 0; i < 4; ++i ) {
				if ( areCollinear( x, xs[i], xs[( i + 1 ) % 4], y, ys[i], ys[( i + 1 ) % 4] ) ) {
					return false;
				}
				
				triangleAreas += triangleArea( x, xs[i], xs[( i + 1 ) % 4], y, ys[i], ys[( i + 1 ) % 4] );
			}

			return Math.abs( area - triangleAreas ) < EPS;
		}

		private boolean areCollinear( double x1, double x2, double x3, double y1, double y2, double y3 ) {
			return x1 * ( y2 - y3 ) + x2 * ( y3 - y1 ) + x3 * ( y1 - y2 ) == 0;
		}

		private double triangleArea( double x1, double x2, double x3, double y1, double y2, double y3 ) {
			return Math.abs( ( x1 - x3 ) * ( y2 - y1 ) - ( x1 - x2 ) * ( y3 - y1 ) ) * 0.5;
		}
	}

	static class InputReader {
		private BufferedReader reader;
		private StringTokenizer tokenizer;

		public InputReader( InputStream stream ) {
			reader = new BufferedReader( new InputStreamReader( stream ) );
			tokenizer = null;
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
				return SENTINEL;
			}

			return Double.parseDouble( next );
		}

		public int nextInt() {
			String next = next();

			if ( next == null ) {
				return -1;
			}

			return Integer.parseInt( next );
		}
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
