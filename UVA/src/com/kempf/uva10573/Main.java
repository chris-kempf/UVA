package com.kempf.uva10573;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.StringTokenizer;

class Main {
	private StringBuilder buffer = new StringBuilder( 16384 );

	void solve() throws IOException {
		InputReader reader = new InputReader( System.in );
		int cases = reader.nextInt();

		for ( int i = 0; i < cases; ++i ) {
			String[] ds = reader.readln().trim().split( "\\s+" );
			double r1;
			double r2;
			double div = 1.0;

			if ( ds.length == 2 ) {
				r1 = Integer.parseInt( ds[0] );
				r2 = Integer.parseInt( ds[1] );
			} else {
				double R = Integer.parseInt( ds[0] );
				r1 = R / 2.0;
				r2 = r1;
				div = 4.0;
			}

			double enc = Math.PI * ( r1 + r2 ) * ( r1 + r2 );
			enc -= Math.PI * r1 * r1;
			enc -= Math.PI * r2 * r2;

			buffer.append( String.format( "%.4f%n", enc / div ) );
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
