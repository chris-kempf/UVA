package com.kempf.uva12748;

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
		int cases = reader.nextInt();
		List<Router> rs = new ArrayList<Router>();

		for ( int i = 1; i <= cases; ++i ) {
			buffer.append( "Case " ).append( i ).append( ":\n" );
			rs.clear();
			int R = reader.nextInt();
			int Q = reader.nextInt();

			for ( int r = 0; r < R; ++r ) {
				rs.add( new Router( new Point( reader.nextInt(), reader.nextInt() ), reader.nextInt() ) );
			}

			for ( int q = 0; q < Q; ++q ) {
				Point p = new Point( reader.nextInt(), reader.nextInt() );

				boolean inRange = false;
				for ( Router r : rs ) {
					if ( r.inRange( p ) ) {
						inRange = true;
						break;
					}
				}

				buffer.append( inRange ? "Yes" : "No" ).append( '\n' );
			}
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

		public int dist2( Point other ) {
			return ( x - other.x ) * ( x - other.x ) + ( y - other.y ) * ( y - other.y );
		}

	}

	private static class Router {
		private Point p;
		private int r2;

		public Router( Point p, int r ) {
			this.p = p;
			this.r2 = r * r;
		}

		public boolean inRange( Point o ) {
			return r2 >= p.dist2( o );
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
