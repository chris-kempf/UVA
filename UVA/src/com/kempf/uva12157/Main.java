package com.kempf.uva12157;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.StringTokenizer;

class Main {

	void solve() throws IOException {
		InputReader reader = new InputReader( System.in );
		int cases = reader.nextInt();

		for ( int i = 1; i <= cases; ++i ) {
			int calls = reader.nextInt();
			int mile = 0;
			int juice = 0;

			for ( int j = 0; j < calls; ++j ) {
				int dur = reader.nextInt();

				mile += cost( dur, 10, 30 );
				juice += cost( dur, 15, 60 );
			}

			if ( mile == juice ) {
				System.out.println( String.format( "Case %d: %s %d", i, "Mile Juice", mile ) );
			} else if ( mile < juice ) {
				System.out.println( String.format( "Case %d: %s %d", i, "Mile", mile ) );
			} else {
				System.out.println( String.format( "Case %d: %s %d", i, "Juice", juice ) );
			}
		}
	}

	private int cost( int duration, int costPerUnit, int unit ) {
		int chargeUnits = duration / unit + 1;
		return chargeUnits * costPerUnit;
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
