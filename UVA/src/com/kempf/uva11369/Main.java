package com.kempf.uva11369;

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
		List<Integer> items = new ArrayList<Integer>( 20000 );

		for ( int i = 0; i < cases; ++i ) {
			items.clear();
			int n = reader.nextInt();

			for ( int j = 0; j < n; ++j ) {
				items.add( reader.nextInt() );
			}

			Collections.sort( items );
			Collections.reverse( items );

			long savings = 0;
			for ( int j = 0; j < n; j += 3 ) {
				if ( j + 2 < n ) {
					savings += items.get( j + 2 );
				}
			}

			System.out.println( savings );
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
