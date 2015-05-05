package com.kempf.uva10260;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.StringTokenizer;

class Main {

	void solve() throws IOException {
		String input;

		while ( ( input = Main.readln() ) != null ) {
			soundex( input );
		}
	}

	private void soundex( String str ) {
		StringBuilder buffer = new StringBuilder( 20 );
		int last = 10;

		for ( char c : str.toCharArray() ) {
			int next = getCode( c );

			if ( next == -1 || next == last ) {
				last = next;
			} else {
				buffer.append( next );
				last = next;
			}
		}

		System.out.println( buffer );
	}

	private int getCode( char c ) {
		if ( "BFPV".indexOf( c ) != -1 ) {
			return 1;
		} else if ( "CGJKQSXZ".indexOf( c ) != -1 ) {
			return 2;
		} else if ( "DT".indexOf( c ) != -1 ) {
			return 3;
		} else if ( c == 'L' ) {
			return 4;
		} else if ( "MN".indexOf( c ) != -1 ) {
			return 5;
		} else if ( c == 'R' ) {
			return 6;
		}

		return -1;
	}

	private static BufferedReader br = new BufferedReader( new InputStreamReader( System.in ), 65536 );

	static String readln() throws IOException {
		return br.readLine();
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
