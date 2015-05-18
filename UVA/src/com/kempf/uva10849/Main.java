package com.kempf.uva10849;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.StringTokenizer;

class Main {

	void solve() throws IOException {
		InputReader reader = new InputReader( System.in );
		int T = reader.nextInt();

		for ( int i = 0; i < T; ++i ) {
			int boards = reader.nextInt();
			int N = reader.nextInt();

			for ( int j = 0; j < N; ++j ) {
				int r1 = reader.nextInt();
				int c1 = reader.nextInt();
				int r2 = reader.nextInt();
				int c2 = reader.nextInt();

				if ( Math.abs( r2 - r1 ) == Math.abs( c2 - c1 ) ) {
					System.out.println( 1 );
				} else {
					int rd = Math.abs( r1 - r2 );
					int cd = Math.abs( c2 - c1 );

					if ( rd == 1 || cd == 1 ) {
						System.out.println( "no move" );
					} else if ( rd > cd && rd % cd == 0 ) {
						System.out.println( 2 );
					} else if ( cd > rd && cd % rd == 0 ) {
						System.out.println( 2 );
					} else {
						System.out.println( "no move" );
					}
				}
			}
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
