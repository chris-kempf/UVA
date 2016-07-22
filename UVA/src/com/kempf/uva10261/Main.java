package com.kempf.uva10261;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.ArrayList;
import java.util.List;
import java.util.StringTokenizer;

class Main {
	private StringBuilder buffer = new StringBuilder( 16384 );
	private int carsToLoad;
	private int length;
	private int[] carsa;

	void solve() throws IOException {
		InputReader reader = new InputReader( System.in );
		int cases = reader.nextInt();
		List<Integer> cars = new ArrayList<Integer>();

		for ( int i = 0; i < cases; ++i ) {
			cars.clear();

			carsToLoad = 0;
			length = reader.nextInt() * 100;
			int totalCarLength = 0;
			int nextCar;

			while ( ( nextCar = reader.nextInt() ) != 0 ) {
				totalCarLength += nextCar;

				if ( totalCarLength <= 2 * length ) {
					++carsToLoad;
					cars.add( nextCar );
				}
			}

			carsa = new int[ carsToLoad ];
			for ( int j = 0; j < carsToLoad; ++j ) {
				carsa[j] = cars.get( j );
			}
		}

		System.out.print( buffer );
	}

	private void load() {
		
	}
	
	static class InputReader {
		private BufferedReader reader;
		private StringTokenizer tokenizer;

		public InputReader( InputStream stream ) {
			reader = new BufferedReader( new InputStreamReader( stream ) );
			tokenizer = null;
		}

		public String readln() throws IOException {
			return reader.readLine();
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

		public double nextDouble() {
			String next = next();

			if ( next == null ) {
				return -1;
			}

			return Double.parseDouble( next );
		}

		public long nextLong() {
			String next = next();

			if ( next == null ) {
				return -1;
			}

			return Long.parseLong( next );
		}

		public int nextInt() {
			String next = next();

			if ( next == null ) {
				return -1;
			}

			return Integer.parseInt( next );
		}
	}

	public static void main( String args[] ) throws IOException {
		new Main().solve();
	}

}
