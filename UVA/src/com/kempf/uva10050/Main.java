package com.kempf.uva10050;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.StringTokenizer;

class Main {

	void solve() throws IOException {
		InputReader reader = new InputReader( System.in );
		int cases = reader.nextInt();

		for ( int i = 0; i < cases; ++i ) {
			int days = reader.nextInt();
			boolean[] hartals = new boolean[ days ];
			int parties = reader.nextInt();

			for ( int j = 0; j < parties; ++j ) {
				int pHartal = reader.nextInt();

				for ( int k = pHartal - 1; k < days; k += pHartal ) {
					hartals[k] = true;
				}
			}

			int daysLost = 0;
			int daysWorked = 0;
			for ( int j = 0; j < days; ++j ) {
				++daysWorked;

				if ( daysWorked == 6 ) {
					continue;
				}

				if ( daysWorked == 7 ) {
					daysWorked = 0;
					continue;
				}

				if ( hartals[j] ) {
					++daysLost;
				}
			}

			System.out.println( daysLost );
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
