package com.kempf.uva270;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.ArrayList;
import java.util.List;
import java.util.StringTokenizer;

class Main {
	private StringBuilder aux = new StringBuilder( 128 );
	private StringBuilder buffer = new StringBuilder( 16384 );

	void solve() throws IOException {
		InputReader reader = new InputReader( System.in );
		int cases = reader.nextInt();
		reader.readln();
		List<Point> pts = new ArrayList<Point>();

		for ( int i = 0; i < cases; ++i ) {
			if ( i > 0 ) {
				buffer.append( '\n' );
			}

			pts.clear();
			String pt = null;

			while ( true ) {
				pt = reader.readln();

				if ( pt == null || pt.isEmpty() ) {
					break;
				}

				String[] xy = pt.split( "\\s+" );
				pts.add( new Point( Integer.parseInt( xy[0].trim() ), Integer.parseInt( xy[1].trim() ) ) );
			}

			buffer.append( line( pts ) ).append( '\n' );
		}

		System.out.print( buffer );
	}

	private int line( List<Point> pts ) {
		int max = 2;

		for ( int i = 0, lim = pts.size(); i < lim; ++i ) {
			Point p1 = pts.get( i );

			for ( int j = i + 1; j < lim; ++j ) {
				Point p2 = pts.get( j );
				Line line = new Line( p1, p2 );
				int onThisLine = 2;

				for ( int k = j + 1; k < lim; ++k ) {
					Point kp = pts.get( k );

					if ( !p1.equals( kp ) && !p2.equals( kp ) && line.onLine( kp ) ) {
						++onThisLine;
					}
				}

				if ( onThisLine > max ) {
					max = onThisLine;
				}
			}
		}

		return max;
	}

	private static class Line {
		private Point p1;
		private Point p2;

		public Line( Point p1, Point p2 ) {
			this.p1 = p1;
			this.p2 = p2;
		}

		public boolean onLine( Point p3 ) {
			return p1.x * ( p2.y - p3.y ) + p2.x * ( p3.y - p1.y ) + p3.x * ( p1.y - p2.y ) == 0;
		}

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

	static class FastIntInputReader {
		private BufferedReader reader;
		private int idx;
		private String next;
		private int len;

		public FastIntInputReader( InputStream stream ) {
			reader = new BufferedReader( new InputStreamReader( stream ) );
		}

		public void next() throws IOException {
			next = reader.readLine().trim();
			idx = 0;
			len = next.length();
		}

		public int nextInt() throws IOException {
			if ( next == null || idx >= len ) {
				next();
			}

			while ( idx < len && next.charAt( idx ) == ' ' ) {
				++idx;
			}

			int num = 0;
			char ch;
			boolean neg = false;
			while ( idx < len && ( ch = next.charAt( idx ) ) != ' ' ) {
				if ( ch == '-' ) {
					neg = true;
				} else {
					num *= 10;
					num += ch - 48;
				}

				++idx;
			}

			return neg ? -num : num;
		}
	}

	public static void main( String args[] ) throws IOException {
		new Main().solve();
	}

}
