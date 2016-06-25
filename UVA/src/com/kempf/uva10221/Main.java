package com.kempf.uva10221;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.StringTokenizer;

class Main {
	private static final double MINS_PER_360 = 60 * 360;
	private static final double DEGS_PER_MIN = 1.0 / 60.0;
	private static final double RAD_360 = 2 * Math.PI;
	private static final double RADS_PER_DEG = 360.0 / RAD_360;

	private StringBuilder buffer = new StringBuilder( 16384 );

	void solve() throws IOException {
		InputReader reader = new InputReader( System.in );

		while ( true ) {
			int s = reader.nextInt();
			if ( s < 0 ) {
				break;
			}

			int t = reader.nextInt();
			boolean degs = reader.next().toLowerCase().equals( "deg" );

			double theta;
			if ( degs ) {
				theta = t % 360;
				if ( theta > 360 - theta ) {
					theta = 360 - theta;
				}

				theta /= RADS_PER_DEG;
			} else {
				theta = t % MINS_PER_360;
				if ( theta > MINS_PER_360 - theta ) {
					theta = MINS_PER_360 - theta;
				}
				theta = theta * DEGS_PER_MIN / RADS_PER_DEG;
			}
			double r = s + 6440;
			double r2 = r * r;

			double chord = Math.sqrt( r2 + r2 - 2 * r2 * Math.cos( theta ) );
			double arc = 2 * Math.PI * r * ( theta / RAD_360 );
			buffer.append( String.format( "%.6f %.6f%n", arc, chord ) );
		}

		System.out.print( buffer );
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
