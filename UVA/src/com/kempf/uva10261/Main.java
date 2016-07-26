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
	private int[] cars;
	private int totalCarLength;

	void solve() throws IOException {
		InputReader reader = new InputReader( System.in );
		int cases = reader.nextInt();
		List<Integer> carList = new ArrayList<Integer>();

		for ( int i = 0; i < cases; ++i ) {
			carList.clear();

			carsToLoad = 0;
			length = reader.nextInt() * 100;
			totalCarLength = 0;
			int nextCar;

			while ( ( nextCar = reader.nextInt() ) != 0 ) {
				totalCarLength += nextCar;

				if ( totalCarLength <= 2 * length ) {
					++carsToLoad;
					carList.add( nextCar );
				}
			}

			cars = new int[ carsToLoad ];
			for ( int j = 0; j < carsToLoad; ++j ) {
				cars[j] = carList.get( j );
			}
		}

		System.out.print( buffer );
	}

	private void load() {
		int[][] knapsack = new int[ carsToLoad + 1 ][ totalCarLength + 1 ];
		for ( int i = 1; i <= carsToLoad; ++i ) {
			for ( int j = 1; j <= totalCarLength; ++j ) {
				if ( knapsack[i - 1][j] > 0 ) {
					knapsack[i][j] = knapsack[i - 1][j];
				} else if ( j - cars[i - 1] >= 0 && knapsack[i - 1][j - cars[i - 1]] > 0 ) {
					knapsack[i][j] = i;
				}
			}
		}

		int leftIdx = 0;
		int targ = totalCarLength / 2;
		for ( int i = targ; i >= 0; --i ) {
			if ( knapsack[cars.length][i] > 0 ) {
				leftIdx = i;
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
