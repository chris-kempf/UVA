package com.kempf.uva11894;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import java.util.StringTokenizer;

class Main {
	private StringBuilder buffer = new StringBuilder( 16384 );
	private InputReader reader;

	void solve() throws IOException {
		reader = new InputReader( System.in );
		int cases = reader.nextInt();

		for ( int i = 0; i < cases; ++i ) {
			int P = reader.nextInt();
			List<Point> pins = new ArrayList<Point>( P );
			loadPoints( P, pins );
			List<Point> holes = new ArrayList<Point>( P );
			loadPoints( P, holes );

			classify( pins, holes );
		}

		System.out.print( buffer );
	}

	private void classify( List<Point> pins, List<Point> holes ) {
		boolean matched = false;
		Collections.sort( pins );
		Point pinPivot = pins.get( 0 );
		Set<Point> pinSet = new HashSet<Point>( pins );

		for ( int round = 0; round < 4; ++round ) {
			List<Point> holes90 = new ArrayList<Point>( pins.size() );
			for ( Point hole : holes ) {
				holes90.add( hole.rotate90() );
			}

			Collections.sort( holes90 );
			Point holePivot = holes90.get( 0 );
			Point deltaPoint = new Point( pinPivot.x - holePivot.x, pinPivot.y - holePivot.y );
			Set<Point> holePrime = new HashSet<Point>();
			for ( Point hole : holes90 ) {
				holePrime.add( new Point( hole.x + deltaPoint.x, hole.y + deltaPoint.y ) );
			}

			if ( pinSet.equals( holePrime ) ) {
				matched = true;
				break;
			}

			holes = holes90;
		}

		buffer.append( matched ? "MATCHED\n" : "NOT MATCHED\n" );
	}

	private void loadPoints( int P, List<Point> ps ) {
		for ( int p = 0; p < P; ++p ) {
			ps.add( new Point( reader.nextInt(), reader.nextInt() ) );
		}
	}

	protected static class Point implements Comparable<Point> {
		protected int x;
		protected int y;

		public Point( int x, int y ) {
			this.x = x;
			this.y = y;
		}

		public Point rotate90() {
			return new Point( y, -x );
		}

		@Override
		public int compareTo( Point o ) {
			int dif = x - o.x;

			if ( dif != 0 ) {
				return dif;
			}

			return y - o.y;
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
