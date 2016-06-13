package com.kempf.uva12808;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.StringTokenizer;

class Main {
	private static final double g = 9.81;
	private static final double EPS = 1e-8;
	private static final Landing[] zones = new Landing[] { Landing.FLOOR, Landing.EDGE, Landing.POOL, Landing.EDGE };
	private StringBuilder buffer = new StringBuilder( 16384 );

	void solve() throws IOException {
		InputReader reader = new InputReader( System.in );
		int cases = reader.nextInt();

		for ( int i = 0; i < cases; ++i ) {
			double L = reader.nextDouble() / 1000.0;
			double D = reader.nextDouble() / 1000.0;
			double H = reader.nextDouble() / 1000.0;
			double V = reader.nextDouble() / 1000.0;

			double t = Math.sqrt( 2.0 * H / g );
			double d = V * t;

			double[] areas = new double[ 4 ];
			areas[0] = D - 0.5;
			areas[1] = D + 0.5;
			areas[2] = D + L - 0.5;
			areas[3] = D + L + 0.5;

			Landing landing = Landing.FLOOR;
			for ( int j = 0; j < areas.length; ++j ) {
				if ( d < areas[j] || Math.abs( d - areas[j] ) < EPS ) {
					landing = zones[j];
					break;
				}
			}

			buffer.append( landing ).append( '\n' );
		}
		
		System.out.print( buffer );
	}

	private static enum Landing {
		EDGE, POOL, FLOOR;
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
