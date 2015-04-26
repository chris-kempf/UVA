package com.kempf.uva1237;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.StringTokenizer;

class Main {

	void solve() throws IOException {
		InputReader reader = new InputReader( System.in );
		int cases = reader.nextInt();
		Car[] cars = new Car[ 10000 ];

		for ( int i = 0; i < cases; ++i ) {
			if ( i > 0 ) {
				System.out.println();
			}
			
			int D = reader.nextInt();

			for ( int j = 0; j < D; ++j ) {
				String model = reader.next();
				int low = reader.nextInt();
				int high = reader.nextInt();
				cars[j] = new Car( model, low, high );
			}

			int q = reader.nextInt();
			for ( int k = 0; k < q; ++k ) {
				int query = reader.nextInt();
				int matches = 0;
				String model = "UNDETERMINED";

				for ( int j = 0; j < D; ++j ) {
					if ( cars[j].low <= query && cars[j].high >= query ) {
						++matches;
						model = cars[j].model;
					}

					if ( matches > 1 ) {
						model = "UNDETERMINED";
						break;
					}
				}
				System.out.println( model );
			}
		}
	}

	private static class Car implements Comparable<Car> {
		private String model;
		private int low;
		private int high;

		public Car( String model, int low, int high ) {
			this.model = model;
			this.low = low;
			this.high = high;
		}

		@Override
		public int compareTo( Car o ) {
			int dif = low - o.low;

			if ( dif != 0 ) {
				return dif;
			}

			return o.high - high;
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
