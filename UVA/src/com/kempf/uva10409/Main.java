package com.kempf.uva10409;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.StringTokenizer;

class Main {

	void solve() throws IOException {
		InputReader reader = new InputReader( System.in );
		int rolls;

		while ( ( rolls = reader.nextInt() ) != 0 ) {
			Die die = new Die();

			for ( int i = 0; i < rolls; ++i ) {
				die.roll( Dir.valueOf( reader.next() ) );
			}

			System.out.println( die.getTop() );
		}
	}

	private static class Die {
		private static final int TOP_IDX = 0;
		private static final int NORTH_IDX = 1;
		private static final int WEST_IDX = 2;
		private static final int EAST_IDX = 3;
		private static final int SOUTH_IDX = 4;
		private static final int BOTTOM_IDX = 5;

		private int[] sides;

		public Die() {
			sides = new int[ 6 ];

			sides[TOP_IDX] = 1;
			sides[NORTH_IDX] = 2;
			sides[WEST_IDX] = 3;
			sides[EAST_IDX] = 4;
			sides[SOUTH_IDX] = 5;
			sides[BOTTOM_IDX] = 6;
		}

		public int getTop() {
			return sides[TOP_IDX];
		}

		public void roll( Dir dir ) {
			switch ( dir ) {
				case north :
					rollNorth();
					return;
				case south :
					rollSouth();
					return;
				case west :
					rollWest();
					return;
				case east :
					rollEast();
			}
		}

		private void rollEast() {
			int newTop = sides[WEST_IDX];

			sides[WEST_IDX] = sides[BOTTOM_IDX];
			sides[BOTTOM_IDX] = sides[EAST_IDX];
			sides[EAST_IDX] = sides[TOP_IDX];
			sides[TOP_IDX] = newTop;
		}

		private void rollWest() {
			int newTop = sides[EAST_IDX];

			sides[EAST_IDX] = sides[BOTTOM_IDX];
			sides[BOTTOM_IDX] = sides[WEST_IDX];
			sides[WEST_IDX] = sides[TOP_IDX];
			sides[TOP_IDX] = newTop;
		}

		private void rollNorth() {
			int newTop = sides[SOUTH_IDX];

			sides[SOUTH_IDX] = sides[BOTTOM_IDX];
			sides[BOTTOM_IDX] = sides[NORTH_IDX];
			sides[NORTH_IDX] = sides[TOP_IDX];
			sides[TOP_IDX] = newTop;
		}

		private void rollSouth() {
			int newTop = sides[NORTH_IDX];

			sides[NORTH_IDX] = sides[BOTTOM_IDX];
			sides[BOTTOM_IDX] = sides[SOUTH_IDX];
			sides[SOUTH_IDX] = sides[TOP_IDX];
			sides[TOP_IDX] = newTop;
		}

	}

	private static enum Dir {
		north, south, east, west;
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
