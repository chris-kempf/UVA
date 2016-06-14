package com.kempf.uva10832;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.StringTokenizer;

class Main {
	private StringBuilder buffer = new StringBuilder( 16384 );

	void solve() throws IOException {
		InputReader reader = new InputReader( System.in );

		while ( true ) {
			int fuel = reader.nextInt();
			int burnRate = reader.nextInt();
			int speed = reader.nextInt();
			int buoys = reader.nextInt();

			if ( fuel == 0 && burnRate == 0 && speed == 0 && buoys == 0 ) {
				break;
			}
		}

		System.out.print( buffer );
	}

	private static class Buoy {
		private double x;
		private double y;
		private double z;

		public Buoy( double x, double y, double z ) {
			this.x = x;
			this.y = y;
			this.z = z;
		}

		public double dist( Buoy o ) {
			return Math.sqrt( ( x - o.x ) * ( x - o.x ) + ( y - o.y ) * ( y - o.y ) + ( z - o.z ) * ( z - o.z ) );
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
