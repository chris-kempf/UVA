package com.kempf.uva11456;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.StringTokenizer;

class Main {

	void solve() throws IOException {
		InputReader reader = new InputReader( System.in );
		int cases = reader.nextInt();
		int[] X = new int[ 2000 ];
		int[] dec = new int[ 2001 ];
		int[] inc = new int[ 2001 ];

		for ( int i = 0; i < cases; ++i ) {
			int N = reader.nextInt();

			if ( N == 0 ) {
				System.out.println( 0 );
				continue;
			}

			for ( int j = 0; j < N; ++j ) {
				X[j] = reader.nextInt();
			}

			lisTrain( X, inc, N );
			ldsTrain( X, dec, N );

			int runTrain = 0;
			for ( int j = 0; j < N; ++j ) {
				int cur = inc[j] + dec[j] - 1;

				if ( cur > runTrain ) {
					runTrain = cur;
				}
			}

			System.out.println( runTrain );
		}
	}

	private void ldsTrain( int[] X, int[] M, int N ) {
		M[N - 1] = 1;

		for ( int i = N - 2; i >= 0; --i ) {
			int maxEndingHere = 1;

			for ( int j = N - 1; j > i; --j ) {
				if ( X[i] > X[j] ) {
					int next = M[j] + 1;

					if ( next > maxEndingHere ) {
						maxEndingHere = next;
					}
				}
			}

			M[i] = maxEndingHere;
		}
	}

	private void lisTrain( int[] X, int[] M, int N ) {
		M[N - 1] = 1;

		for ( int i = N - 2; i >= 0; --i ) {
			int maxEndingHere = 1;

			for ( int j = N - 1; j > i; --j ) {
				if ( X[i] < X[j] ) {
					int next = M[j] + 1;

					if ( next > maxEndingHere ) {
						maxEndingHere = next;
					}
				}
			}

			M[i] = maxEndingHere;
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
