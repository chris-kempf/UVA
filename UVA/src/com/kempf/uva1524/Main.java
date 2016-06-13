package com.kempf.uva1524;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.StringTokenizer;

class Main {
	private StringBuilder buffer = new StringBuilder( 16384 );

	void solve() throws IOException {
		InputReader reader = new InputReader( System.in );
		int degree;

		while ( ( degree = reader.nextInt() ) != 0 ) {
			double[] cos = new double[ degree + 1 ];

			for ( int i = 0; i < degree + 1; ++i ) {
				cos[i] = reader.nextDouble();
			}

			double start = reader.nextDouble();
			double end = reader.nextDouble();

			double area = evalIntegral( cos, end ) - evalIntegral( cos, start );
			buffer.append( String.format( "%.3f%n", area / ( end - start ) ) );
		}

		System.out.print( buffer );
	}

	private double evalIntegral( double[] cos, double x ) {
		double area = 0.0;
		double xraised = x;
		double div = 1.0;

		for ( int i = cos.length - 1; i >= 0; --i ) {
			area += cos[i] * ( xraised / div );
			xraised *= x;
			++div;
		}

		return area;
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
