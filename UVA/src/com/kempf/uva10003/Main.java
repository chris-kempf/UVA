package com.kempf.uva10003;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.StringTokenizer;

class Main {

	void solve() throws IOException {
		InputReader reader = new InputReader( System.in );
		int len;

		while ( ( len = reader.nextInt() ) != 0 ) {
			int numCuts = reader.nextInt();
			int[] cuts = new int[ numCuts ];

			for ( int j = 0; j < numCuts; ++j ) {
				cuts[j] = reader.nextInt();
			}

			System.out.println( String.format( "The minimum cutting is %d.", getCost( cuts, len ) ) );
		}
	}

	private int getCost( int[] cuts, int len ) {
		if ( cuts.length == 0 ) {
			return 0;
		}

		if ( cuts.length == 1 ) {
			return len;
		}

		int cutIdx = cuts.length / 2;
		if ( cuts.length % 2 == 0 ) {
			--cutIdx;
		}

		int cutSpot = cuts[cutIdx];
		int[] left = new int[ cutIdx ];
		System.arraycopy( cuts, 0, left, 0, cutIdx );

		int rightLen = cuts.length - cutIdx - 1;
		if ( rightLen > 0 ) {
			int[] right = new int[ rightLen ];
			int idx = 0;

			for ( int i = cutIdx + 1; i < cuts.length; ++i ) {
				right[idx++] = cuts[i] - cutSpot;
			}

			return getCost( left, cutSpot ) + getCost( right, len - cutSpot ) + len;
		} else {
			return getCost( left, cutSpot ) + len;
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
