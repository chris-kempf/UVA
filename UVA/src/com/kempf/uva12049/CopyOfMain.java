package com.kempf.uva12049;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.HashSet;
import java.util.StringTokenizer;

class CopyOfMain {

	void solve() throws IOException {
		InputReader reader = new InputReader( System.in );
		int cases = reader.nextInt();
		HashSet<Integer> one = new HashSet<Integer>();
		HashSet<Integer> two = new HashSet<Integer>();

		for ( int i = 0; i < cases; ++i ) {
			int listOneSz = reader.nextInt();
			int listTwoSz = reader.nextInt();
			int rems = 0;

			for ( int j = 0; j < listOneSz; ++j ) {
				one.add( reader.nextInt() );
			}

			for ( int j = 0; j < listTwoSz; ++j ) {
				int next = reader.nextInt();
				two.add( next );

				if ( !one.contains( next ) ) {
					++rems;
				}
			}

			two.removeAll( one );
			rems += two.size();
			System.out.println( rems );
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
		CopyOfMain solver = new CopyOfMain();

		try {
			solver.solve();
		} catch ( Throwable t ) {
			t.printStackTrace();
		}
	}

}
