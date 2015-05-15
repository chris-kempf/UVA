package com.kempf.uva11824;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.StringTokenizer;

class Main {

	void solve() throws IOException {
		InputReader reader = new InputReader( System.in );
		int cases = reader.nextInt();
		List<Integer> prices = new ArrayList<Integer>();

		for ( int i = 0; i < cases; ++i ) {
			prices.clear();

			int N;
			while ( ( N = reader.nextInt() ) != 0 ) {
				prices.add( N );
			}

			Collections.sort( prices );
			Collections.reverse( prices );

			long total = 0;
			for ( int j = 0, len = prices.size(); j < len; ++j ) {
				total += 2 * Math.pow( prices.get( j ), j + 1 );

				if ( total > 5000000 ) {
					break;
				}
			}

			if ( total <= 5000000 ) {
				System.out.println( total );
			} else {
				System.out.println( "Too expensive" );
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
