package com.kempf.uva11541;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.StringTokenizer;

class Main {

	void solve() throws IOException {
		InputReader reader = new InputReader( System.in );
		int cases = reader.nextInt();

		for ( int i = 1; i <= cases; ++i ) {
			System.out.println( String.format( "Case %d: %s", i, decode( reader.next() ) ) );
		}
	}

	private String decode( String rle ) {
		StringBuilder buffer = new StringBuilder( 256 );
		StringBuilder occBuffer = new StringBuilder( 4 );

		for ( int i = 0, limit = rle.length(); i < limit; ++i ) {
			char next = rle.charAt( i );
			int occs = 1;

			while ( i < limit - 1 && Character.isDigit( rle.charAt( i + 1 ) ) ) {
				occBuffer.append( rle.charAt( i + 1 ) );
				++i;
			}

			if ( occBuffer.length() > 0 ) {
				occs = Integer.parseInt( occBuffer.toString() );
				occBuffer.setLength( 0 );
			}
			
			for ( int j = 0; j < occs; ++j ) {
				buffer.append( next );
			}
		}

		return buffer.toString();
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
