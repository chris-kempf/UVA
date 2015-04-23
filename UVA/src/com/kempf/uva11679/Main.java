package com.kempf.uva11679;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.StringTokenizer;

class Main {

	void solve() throws IOException {
		InputReader reader = new InputReader( System.in );

		while ( true ) {
			int banks = reader.nextInt();
			int debs = reader.nextInt();

			if ( banks == 0 && debs == 0 ) {
				break;
			}

			int[] res = new int[ 21 ];

			for ( int i = 1; i <= banks; ++i ) {
				res[i] = reader.nextInt();
			}

			for ( int i = 0; i < debs; ++i ) {
				int debtor = reader.nextInt();
				int creditor = reader.nextInt();
				int debt = reader.nextInt();
				res[debtor] -= debt;
				res[creditor] += debt;
			}

			boolean liquid = true;
			for ( int i = 1; i <= banks; ++i ) {
				if ( res[i] < 0 ) {
					liquid = false;
				}
			}
			
			if ( liquid ) {
				System.out.println( 'S' );
			} else {
				System.out.println( 'N' );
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
