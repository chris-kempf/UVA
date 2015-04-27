package com.kempf.uva661;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.StringTokenizer;

class Main {

	void solve() throws IOException {
		InputReader reader = new InputReader( System.in );
		int caseId = 1;

		while ( true ) {
			int devices = reader.nextInt();
			int toggles = reader.nextInt();
			int cap = reader.nextInt();

			if ( devices == 0 && toggles == 0 && cap == 0 ) {
				break;
			}

			System.out.println( String.format( "Sequence %d", caseId ) );
			int[] consump = new int[ devices ];

			for ( int i = 0; i < devices; ++i ) {
				consump[i] = reader.nextInt();
			}

			int amps = 0;
			int maxAmp = 0;
			boolean[] on = new boolean[ devices ];

			for ( int i = 0; i < toggles; ++i ) {
				int nextApp = reader.nextInt() - 1;

				if ( on[nextApp] ) {
					amps -= consump[nextApp];
				} else {
					amps += consump[nextApp];

					if ( amps > maxAmp ) {
						maxAmp = amps;
					}
				}

				on[nextApp] = !on[nextApp];
			}

			if ( maxAmp > cap ) {
				System.out.println( "Fuse was blown." );
			} else {
				System.out.println( "Fuse was not blown." );
				System.out.println( String.format( "Maximal power consumption was %d amperes.", maxAmp ) );
			}

			System.out.println();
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
