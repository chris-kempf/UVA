package com.kempf.uva12150;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.StringTokenizer;

class Main {

	private static int[] POLE = new int[ 1000 ];

	static {
		for ( int i = 0; i < POLE.length; ++i ) {
			POLE[i] = -1;
		}
	}

	void solve() throws IOException {
		InputReader reader = new InputReader( System.in );
		int N;

		while ( ( N = reader.nextInt() ) != 0 ) {
			int[] pole = getPole( N );

			for ( int i = 0; i < N; ++i ) {

			}
		}
	}

	private int[] getPole( int N ) {
		int[] pole = new int[ N ];
		System.arraycopy( POLE, 0, pole, 0, N );
		return pole;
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
