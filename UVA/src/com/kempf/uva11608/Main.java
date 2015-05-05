package com.kempf.uva11608;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.StringTokenizer;

class Main {

	void solve() throws IOException {
		InputReader reader = new InputReader( System.in );
		int probs;
		int[] probsAdded = new int[ 12 ];
		int[] probsNeeded = new int[ 12 ];
		int caseId = 1;

		while ( ( probs = reader.nextInt() ) >= 0 ) {
			System.out.println( String.format( "Case %d:", caseId ) );
			for ( int i = 0; i < 12; ++i ) {
				probsAdded[i] = reader.nextInt();
			}

			for ( int i = 0; i < 12; ++i ) {
				probsNeeded[i] = reader.nextInt();
			}

			int probsAvail = probs;
			for ( int i = 0; i < 12; ++i ) {
				if ( probsAvail >= probsNeeded[i] ) {
					System.out.println( "No problem! :D" );
					probsAvail -= probsNeeded[i];
				} else {
					System.out.println( "No problem. :(" );
				}

				probsAvail += probsAdded[i];
			}

			++caseId;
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
