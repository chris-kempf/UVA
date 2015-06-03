package com.kempf.uva11900;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.Arrays;
import java.util.StringTokenizer;

class Main {

	void solve() throws IOException {
		InputReader reader = new InputReader( System.in );
		int cases = reader.nextInt();

		for ( int i = 1; i <= cases; ++i ) {
			int n = reader.nextInt();
			int p = reader.nextInt();
			int q = reader.nextInt();

			int[] eggs = new int[ n ];
			for ( int j = 0; j < n; ++j ) {
				eggs[j] = reader.nextInt();
			}

			Arrays.sort( eggs );
			int boiled = 0;
			int weight = 0;

			for ( int j = 0; j < n; ++j ) {
				if ( boiled >= p ) {
					break;
				}

				if ( eggs[j] + weight <= q ) {
					weight += eggs[j];
					++boiled;
				}
			}

			System.out.println( String.format( "Case %d: %d", i, boiled ) );
		}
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
