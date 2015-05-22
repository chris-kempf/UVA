package com.kempf.uva12488;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.ArrayList;
import java.util.List;
import java.util.StringTokenizer;

class Main {

	void solve() throws IOException {
		InputReader reader = new InputReader( System.in );
		List<Integer> start = new ArrayList<Integer>( 32 );
		List<Integer> end = new ArrayList<Integer>( 32 );

		int N;
		while ( ( N = reader.nextInt() ) != -1 ) {
			for ( int i = 0; i < N; ++i ) {
				start.add( reader.nextInt() );
			}

			for ( int i = 0; i < N; ++i ) {
				end.add( reader.nextInt() );
			}

			int passes = 0;
			while ( !start.isEmpty() ) {
				int targ = end.get( 0 );
				int i;

				for ( i = 0; i < end.size(); ++i ) {
					if ( start.get( i ) == targ ) {
						passes += i;
						break;
					}
				}

				start.remove( i );
				end.remove( 0 );
			}

			System.out.println( passes );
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
