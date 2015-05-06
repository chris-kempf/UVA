package com.kempf.uva11850;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.Arrays;
import java.util.StringTokenizer;

class Main {

	void solve() throws IOException {
		InputReader reader = new InputReader( System.in );
		int stations;

		while ( ( stations = reader.nextInt() ) != 0 ) {
			int[] charge = new int[ stations ];
			for ( int i = 0; i < stations; ++i ) {
				charge[i] = reader.nextInt();
			}

			Arrays.sort( charge );
			boolean canTravel = true;

			for ( int i = 0; i < charge.length - 1; ++i ) {
				if ( charge[i + 1] - charge[i] > 200 ) {
					canTravel = false;
					break;
				}
			}

			int last = charge[charge.length - 1];
			if ( ( 1422 - last ) * 2 > 200 ) {
				canTravel = false;
			}

			System.out.println( canTravel ? "POSSIBLE" : "IMPOSSIBLE" );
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
