package com.kempf.uva11137;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.StringTokenizer;

class Main {
	private static int[] denoms;
	private static long[][] cubeChange;

	static {
		denoms = new int[ 21 ];

		for ( int i = 1; i <= denoms.length; ++i ) {
			denoms[i - 1] = i * i * i;
		}

		cubeChange = new long[ 10000 ][ 21 ];
		for ( int i = 0; i < 21; i++ ) {
			cubeChange[0][i] = 1;
		}

		for ( int value = 1; value < 10000; ++value ) {
			for ( int i = 0; i < denoms.length; ++i ) {
				long withI = ( value - denoms[i] >= 0 ) ? cubeChange[value - denoms[i]][i] : 0;
				long withoutI = ( i >= 1 ) ? cubeChange[value][i - 1] : 0;

				cubeChange[value][i] = withI + withoutI;
			}
		}
	}

	void solve() throws IOException {
		InputReader reader = new InputReader( System.in );
		int N;

		while ( ( N = reader.nextInt() ) != -1 ) {
			System.out.println( cubeChange[N][20] );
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
