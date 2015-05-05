package com.kempf.uva484;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.LinkedHashMap;
import java.util.StringTokenizer;

class Main {

	void solve() throws IOException {
		String input;
		StringTokenizer data;
		LinkedHashMap<Integer, Integer> intToCount = new LinkedHashMap<Integer, Integer>();

		while ( ( input = Main.readln() ) != null ) {
			if ( "#".equals( input ) ) {
				break;
			}
			
			data = new StringTokenizer( input );

			while ( data.hasMoreTokens() ) {
				int next = Integer.parseInt( data.nextToken() );
				Integer occ = intToCount.get( next );

				if ( occ == null ) {
					occ = 0;
				}

				++occ;
				intToCount.put( next, occ );
			}
		}

		for ( int key : intToCount.keySet() ) {
			System.out.println( String.format( "%d %d", key, intToCount.get( key ) ) );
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
