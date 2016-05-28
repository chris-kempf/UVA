package com.kempf.uva10161;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.StringTokenizer;

class Main {
	private StringBuilder buffer = new StringBuilder( 16384 );

	void solve() throws IOException {
		InputReader reader = new InputReader( System.in );
		int t;

		while ( ( t = reader.nextInt() ) != 0 ) {
			int rc = (int) Math.ceil( Math.sqrt( t ) );
			int sentinel = rc * rc;
			int ps = ( rc - 1 ) * ( rc - 1 );
			int dist = sentinel - t;
			int col = 0;
			int row = 0;

			if ( rc % 2 == 0 ) {
				if ( dist < rc ) {
					col = rc;
					row = dist + 1;
				} else {
					row = rc;
					col = t - ps;
				}
			} else {
				if ( dist < rc ) {
					row = rc;
					col = sentinel - t + 1;
				} else {
					col = rc;
					row = t - ps;
				}
			}

			buffer.append( col ).append( ' ' ).append( row ).append( '\n' );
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
