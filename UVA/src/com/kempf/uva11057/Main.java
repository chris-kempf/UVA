package com.kempf.uva11057;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.HashSet;
import java.util.Set;
import java.util.StringTokenizer;

class Main {

	void solve() throws IOException {
		InputReader reader = new InputReader( System.in );
		int books;
		StringBuilder buffer = new StringBuilder( 8096 );

		while ( ( books = reader.nextInt() ) != -1 ) {
			int[] bs = new int[ books ];

			for ( int i = 0; i < books; ++i ) {
				bs[i] = reader.nextInt();
			}

			int targ = reader.nextInt();

			Set<Integer> needed = new HashSet<Integer>();
			int b1 = -1;
			int b2 = -1;
			for ( int i = 0; i < books; ++i ) {
				int need = targ - bs[i];

				if ( needed.contains( bs[i] ) ) {
					if ( b1 == -1 ) {
						b1 = bs[i];
						b2 = need;
					} else {
						int cur = Math.abs( b1 - b2 );

						if ( Math.abs( bs[i] - need ) < cur ) {
							b1 = bs[i];
							b2 = need;
						}
					}
				}

				needed.add( need );
			}

			if ( b1 > b2 ) {
				buffer.append( String.format( "Peter should buy books whose prices are %d and %d.", b2, b1 ) ).append( "\n\n" );
			} else {
				buffer.append( String.format( "Peter should buy books whose prices are %d and %d.", b1, b2 ) ).append( "\n\n" );
			}
		}

		System.out.print( buffer );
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
