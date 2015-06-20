package com.kempf.uva11150;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.StringTokenizer;

class Main {

	void solve() throws IOException {
		InputReader reader = new InputReader( System.in );
		int colas;

		while ( ( colas = reader.nextInt() ) != -1 ) {
			int maxColas = Math.max( maxColas( colas, 0 ), maxColas( colas, 1 ) );
			maxColas = Math.max( maxColas, maxColas( colas, 2 ) );

			System.out.println( maxColas );
		}
	}

	private int maxColas( int start, int maxBorrow ) {
		int empties = start + maxBorrow;
		int drank = start;

		while ( true ) {
			if ( empties < 3 ) {
				if ( empties >= maxBorrow ) {
					return drank;
				} else {
					return start;
				}
			}
			
			int drankThisRound = empties / 3;
			drank += drankThisRound;
			empties = empties % 3 + drankThisRound;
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
