package com.kempf.uva10465;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.StringTokenizer;

class Main {

	void solve() throws IOException {
		InputReader reader = new InputReader( System.in );
		int m;

		while ( ( m = reader.nextInt() ) != -1 ) {
			int n = reader.nextInt();
			int t = reader.nextInt();

			int[] best = new int[ t + 1 ];
			best[m] = best[n] = 1;

			for ( int i = Math.min( m, n ); i <= t; i++ ) {
//				if ( i >= m && best[i - m] + 1 > best[i] && best[i - m] )
//					best[i] = best[i - m] + 1;
//				if ( i >= n && best[i - n] + 1 > best[i] && best[i - n] )
//					best[i] = best[i - n] + 1;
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
