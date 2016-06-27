package com.kempf.uva11152;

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
			int a = reader.nextInt();
			if ( a == -1 ) {
				break;
			}

			double b = reader.nextDouble();
			double c = reader.nextDouble();

			double diameter = (double) a / Math.sin( b / c );
			double bigCircle = Math.PI * ( diameter / 2.0 ) * ( diameter / 2.0 );
			double halfPerim = ( a + b + c ) / 2.0;
			double triangle = Math.sqrt( halfPerim * ( halfPerim - a ) * ( halfPerim - b ) * ( halfPerim - c ) );
			double littleR = Math.sqrt( ( ( halfPerim - a ) * ( halfPerim - b ) * ( halfPerim - c ) ) / 2.0 );
			double littleCircle = Math.PI * littleR * littleR;
			buffer.append( String.format( "%.4f %.4f %.4f%n", bigCircle, triangle, littleCircle ) );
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
