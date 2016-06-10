package com.kempf.uva11227;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import java.util.StringTokenizer;

class Main {
	private StringBuilder buffer = new StringBuilder( 16384 );

	void solve() throws IOException {
		InputReader reader = new InputReader( System.in );
		Set<Point> pset = new HashSet<Point>();
		List<Point> plist = new ArrayList<Point>();
		int cases = reader.nextInt();

		for ( int serial = 1; serial <= cases; ++serial ) {
			int N = reader.nextInt();
			pset.clear();
			plist.clear();

			for ( int n = 0; n < N; ++n ) {
				int x = (int) Math.round( reader.nextDouble() * 100.0 );
				int y = (int) Math.round( reader.nextDouble() * 100.0 );
				pset.add( new Point( x, y ) );
			}

			plist.addAll( pset );
			process( serial, plist );
		}

		System.out.print( buffer );
	}

	private void process( int serial, List<Point> gnus ) {
		int G = gnus.size();
		buffer.append( "Data set #" ).append( serial ).append( " contains " );

		if ( G == 1 ) {
			buffer.append( "a single gnu." );
		} else {
			buffer.append( G ).append( " gnus, out of which a maximum of " ).append( aligned( gnus ) ).append( " are aligned." );
		}

		buffer.append( '\n' );
	}

	private int aligned( List<Point> gnus ) {
		int line = 2;
		int G = gnus.size();

		for ( int i = 0; i < G; ++i ) {
			Point a = gnus.get( i );

			for ( int j = i + 1; j < G; ++j ) {
				int cur = 2;
				Point b = gnus.get( j );

				for ( int k = j + 1; k < G; ++k ) {
					if ( collinear( a, b, gnus.get( k ) ) ) {
						++cur;
					}
				}

				if ( cur > line ) {
					line = cur;
				}
			}
		}

		return line;
	}

	private boolean collinear( Point A, Point B, Point C ) {
		return A.x * ( B.y - C.y ) + B.x * ( C.y - A.y ) + C.x * ( A.y - B.y ) == 0;
	}

	private static class Point {
		private int x;
		private int y;

		public Point( int x, int y ) {
			this.x = x;
			this.y = y;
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
