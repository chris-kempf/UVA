package com.kempf.uva11062;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.StringTokenizer;
import java.util.TreeSet;

class Main {

	void solve() throws IOException {
		String input;
		StringBuilder buffer = new StringBuilder( 32 );
		TreeSet<String> dict = new TreeSet<String>();

		while ( ( input = Main.readln() ) != null ) {
			if ( "#done-done#".equals( input ) ) {
				break;
			}

			char[] cs = input.toCharArray();
			boolean wordWraps = false;
			boolean lastWasAlpha = false;

			for ( int i = 0; i < cs.length; ++i ) {
				char ch = cs[i];
				if ( ch == '-' ) {
					if ( i == cs.length - 1 && buffer.length() > 0 ) {
						wordWraps = true;
						continue;
					}
				}

				if ( Character.isAlphabetic( ch ) || ( ch == '-' && lastWasAlpha ) ) {
					buffer.append( Character.toLowerCase( ch ) );
				} else if ( buffer.length() > 0 ) {
					dict.add( buffer.toString() );
					buffer.setLength( 0 );
				}

				if ( Character.isAlphabetic( ch ) ) {
					lastWasAlpha = true;
				} else {
					lastWasAlpha = false;
				}
			}

			if ( !wordWraps && buffer.length() > 0 ) {
				dict.add( buffer.toString() );
				buffer.setLength( 0 );
			}
		}

		for ( String d : dict ) {
			System.out.println( d );
		}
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
