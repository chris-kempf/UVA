package com.kempf.uva10282;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.HashMap;
import java.util.Map;
import java.util.StringTokenizer;

class Main {

	void solve() throws IOException {
		String input;
		Map<String, String> foreignToEnglish = new HashMap<String, String>();
		StringTokenizer data;
		boolean reading = true;
		while ( ( input = Main.readln() ) != null ) {
			input = input.trim();

			if ( input.isEmpty() ) {
				reading = false;
				continue;
			}

			if ( reading ) {
				data = new StringTokenizer( input );
				String english = data.nextToken();
				String foreign = data.nextToken();
				foreignToEnglish.put( foreign, english );
			} else {
				String word = foreignToEnglish.get( input );

				if ( word == null ) {
					System.out.println( "eh" );
				} else {
					System.out.println( word );
				}
			}

		}
	}

	private String readNextNonEmptyLine() throws IOException {
		String input = Main.readln();

		while ( input.trim().isEmpty() ) {
			input = Main.readln();
		}

		return input;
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
