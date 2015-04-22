package com.kempf.uva1237;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.StringTokenizer;
import java.util.TreeMap;

class Main {

	void solve() throws IOException {
		InputReader reader = new InputReader( System.in );
		int cases = reader.nextInt();

		for ( int i = 0; i < cases; ++i ) {
			int dbSz = reader.nextInt();
			TreeMap<Integer, String> priceToMake = new TreeMap<Integer, String>();

			for ( int j = 0; j < dbSz; ++j ) {
				String make = reader.next();
				int low = reader.nextInt();
				int high = reader.nextInt();

				Integer currentLow = priceToMake.floorKey( low );
				if ( currentLow != null && currentLow == low ) {
					priceToMake.put( low, "UNDETERMINED " );
				} else {
					priceToMake.put( low, make );
				}

				Integer currentHigh = priceToMake.ceilingKey( high );
				if ( currentHigh != null && currentHigh == high ) {
					priceToMake.put( high, "UNDETERMINED " );
				} else {
					priceToMake.put( high, make );
				}
			}

			int q = reader.nextInt();
			for ( int k = 0; k < q; ++k ) {
				int query = reader.nextInt();

				Integer floor = priceToMake.floorKey( query );
				Integer ceil = priceToMake.ceilingKey( query );

				if ( floor == null || ceil == null ) {
					System.out.println( "UNDETERMINED" );
				} else {
					String m1 = priceToMake.get( floor );
					String m2 = priceToMake.get( ceil );

					if ( m1.equals( m2 ) ) {
						System.out.println( m1 );
					} else {
						System.out.println( "UNDETERMINED" );
					}
				}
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
