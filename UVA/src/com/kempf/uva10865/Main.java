package com.kempf.uva10865;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.ArrayList;
import java.util.List;
import java.util.StringTokenizer;

class Main {
	private StringBuilder buffer = new StringBuilder( 16384 );

	void solve() throws IOException {
		InputReader reader = new InputReader( System.in );
		int pts;
		List<Point> ps = new ArrayList<Point>( 20000 );

		while ( ( pts = reader.nextInt() ) != 0 ) {
			ps.clear();

			for ( int i = 0; i < pts; ++i ) {
				ps.add( new Point( reader.nextInt(), reader.nextInt() ) );
			}

			Point split = ps.get( pts / 2 );
			int stan = 0;
			int ollie = 0;

			for ( Point b : ps ) {
				int rq = split.relativeQuad( b );
				if ( rq < 0 ) {
					++ollie;
				} else if ( rq > 0 ) {
					++stan;
				}
			}

			buffer.append( stan ).append( ' ' ).append( ollie ).append( '\n' );
		}

		System.out.print( buffer );
	}

	private static class Point {
		private int x;
		private int y;

		public Point( int x, int y ) {
			this.x = x;
			this.y = y;
		}

		public int relativeQuad( Point o ) {
			int xSign = getSign( x, o.x );
			int ySign = getSign( y, o.y );

			return (int) ( xSign * ySign );
		}

		private int getSign( int a, int b ) {
			long del = a - b;

			if ( del == 0 ) {
				return 0;
			}

			if ( del < 0 ) {
				return -1;
			} else {
				return 1;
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
