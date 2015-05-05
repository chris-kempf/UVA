package com.kempf.uva10530;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.StringTokenizer;

class Main {

	void solve() throws IOException {
		String input;
		boolean startNew = true;
		boolean[] gs = new boolean[ 11 ];

		while ( ( input = Main.readln() ) != null ) {
			if ( startNew ) {
				gs = new boolean[ 11 ];
				startNew = false;
			}

			int guess = Integer.parseInt( input.trim() );

			if ( guess == 0 ) {
				break;
			}

			String ans = Main.readln();
			if ( ans.equals( "right on" ) ) {
				if ( gs[guess] ) {
					System.out.println( "Stan is dishonest" );
				} else {
					System.out.println( "Stan may be honest" );
				}

				startNew = true;
			} else if ( ans.equals( "too low" ) ) {
				for ( int i = 1; i <= guess; ++i ) {
					gs[i] = true;
				}
			} else {
				for ( int i = guess; i <= 10; ++i ) {
					gs[i] = true;
				}
			}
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
