package com.kempf.uva414;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.StringTokenizer;

class Main {

	void solve() throws IOException {
		String input;

		while ( ( input = Main.readln() ) != null ) {
			int lines = Integer.parseInt( input.trim() );

			if ( lines == 0 ) {
				break;
			}
			
			int[] gaps = new int[ lines ];
			int minGap = Integer.MAX_VALUE;

			for ( int i = 0; i < lines; ++i ) {
				String next = Main.readln();
				int nextGap = 0;

				for ( int j = 1; j < next.length(); ++j ) {
					char nc = next.charAt( j );
					if ( nc == ' ' || nc == 'B' ) {
						++nextGap;
					}
				}

				if ( nextGap < minGap ) {
					minGap = nextGap;
				}
				gaps[i] = nextGap;
			}

			int spaces = 0;
			for ( int i = 0; i < gaps.length; ++i ) {
				spaces += gaps[i] - minGap;
			}

			System.out.println( spaces );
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
