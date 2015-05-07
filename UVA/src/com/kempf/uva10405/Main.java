package com.kempf.uva10405;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.StringTokenizer;

class Main {

	void solve() throws IOException {
		String stringi;

		while ( ( stringi = Main.readln() ) != null ) {
			String stringj = Main.readln();
			int leni = stringi.length();
			int lenj = stringj.length();

			int[][] table = new int[ leni + 1 ][ lenj + 1 ];

			for ( int i = 1; i <= leni; ++i ) {
				for ( int j = 1; j <= lenj; ++j ) {
					if ( stringi.charAt( i - 1 ) == stringj.charAt( j - 1 ) ) {
						table[i][j] = table[i - 1][j - 1] + 1;
					} else {
						table[i][j] = Math.max( table[i - 1][j], table[i][j - 1] );
					}
				}
			}

			System.out.println( table[leni][lenj] );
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
