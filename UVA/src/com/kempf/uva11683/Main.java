package com.kempf.uva11683;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.StringTokenizer;

class Main {

	void solve() throws IOException {
		InputReader reader = new InputReader( System.in );

		while ( true ) {
			int height = reader.nextInt();

			if ( height == 0 ) {
				break;
			}

			int width = reader.nextInt();
			int[] hs = new int[ width ];
			for ( int i = 0; i < width; ++i ) {
				hs[i] = reader.nextInt();
			}

			int lasers = 0;
			int curHeight = height;
			for ( int w = 0; w < hs.length; ++w ) {
				int next = hs[w];
				
				if ( next <= curHeight ) {
					lasers += curHeight - next;
				}
				
				curHeight = next;
			}

			System.out.println( lasers );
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
