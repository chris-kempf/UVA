package com.kempf.uva11220;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.StringTokenizer;

class Main {

	void solve() throws IOException {
		InputReader reader = new InputReader( System.in );
		int cases = reader.nextInt();
		reader.readln();
		StringBuilder buffer = new StringBuilder( 256 );

		for ( int i = 1; i <= cases; ++i ) {
			if ( i > 1 ) {
				System.out.println();
			}
			
			System.out.println( String.format( "Case #%d:", i ) );
			String next;

			while ( ( next = reader.readln() ) != null ) {
				buffer.setLength( 0 );

				if ( next.trim().length() == 0 ) {
					break;
				} else {

					int letIdx = 0;
					StringTokenizer toke = new StringTokenizer( next );
					while ( toke.hasMoreTokens() ) {
						String token = toke.nextToken();

						if ( letIdx < token.length() ) {
							buffer.append( token.charAt( letIdx ) );
							++letIdx;
						}
					}

					System.out.println( buffer );
				}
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
