package com.kempf.uva10177;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.StringTokenizer;

class Main {
	private StringBuilder buffer = new StringBuilder( 16384 );

	void solve() throws IOException {
		InputReader reader = new InputReader( System.in );
		long n;

		while ( ( n = reader.nextInt() ) != -1 ) {
			long S2 = n * ( n + 1 ) * ( 2 * n + 1 ) / 6;
			long R2 = (long) Math.pow( n * ( n + 1 ) / 2, 2 ) - S2;
			long S3 = (long) Math.pow( n * ( n + 1 ) / 2, 2 );
			long R3 = (long) Math.pow( n * ( n + 1 ) / 2, 3 ) - S3;
			long S4 = n * ( n + 1 ) * ( 2 * n + 1 ) * ( 3 * n * n + 3 * n - 1 ) / 30;
			long R4 = (long) Math.pow( n * ( n + 1 ) / 2, 4.0 ) - S4;

			buffer.append( String.format( "%d %d %d %d %d %d%n", S2, R2, S3, R3, S4, R4 ) );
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

		public int nextInt() {
			String next = next();

			if ( next == null ) {
				return -1;
			}

			return Integer.parseInt( next );
		}
	}

	public static void main( String args[] ) {
		Main solver = new Main();

		try {
			solver.solve();
		} catch ( Throwable t ) {
			t.printStackTrace();
		}
	}

}
