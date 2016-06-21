package com.kempf.uva10585;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.ArrayList;
import java.util.List;
import java.util.StringTokenizer;

class Main2 {
	private StringBuilder buffer = new StringBuilder( 16384 );

	void solve() throws IOException {
		InputReader reader = new InputReader( System.in );
		int cases = reader.nextInt();
		List<Point> pts = new ArrayList<Point>();

		for ( int i = 0; i < cases; ++i ) {
			int P = reader.nextInt();

			for ( int p = 0; p < P; ++p ) {
				pts.add( new Point( reader.nextInt(), reader.nextInt() ) );
			}
		}

		System.out.print( buffer );
	}

	protected static class Point {
		private int x;
		private int y;
		private double r;
		private double theta;

		public Point( int x, int y ) {
			this.x = x;
			this.y = y;

			toPolar();
		}

		@SuppressWarnings( "incomplete-switch" )
		private void toPolar() {
			r = Math.sqrt( x * x + y * y );

			if ( x == 0 ) {
				theta = 0.0;
			} else {
				theta = Math.atan( (double) y / (double) x );
			}

			switch ( Quadrant.fromCoords( x, y ) ) {
				case II :
				case III :
					theta += Math.PI / 2.0;
					break;
				case IV :
					theta += Math.PI;
			}
		}

		public static enum Quadrant {
			I, II, III, IV;

			public static Quadrant fromCoords( int x, int y ) {
				if ( x == 0 && y == 0 ) {
					return Quadrant.I;
				}

				if ( x >= 0 ) {
					return y >= 0 ? Quadrant.I : Quadrant.IV;
				} else {
					return y >= 0 ? Quadrant.II : Quadrant.III;
				}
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
		new Main2().solve();
	}

}
