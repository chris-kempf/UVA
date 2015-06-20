package com.kempf.uva379;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.StringTokenizer;

class Main {

	void solve() throws IOException {
		System.out.println( "HI Q OUTPUT" );
		InputReader reader = new InputReader( System.in );
		int cases = reader.nextInt();

		for ( int i = 0; i < cases; ++i ) {
			HiQBoard hiQ = new HiQBoard();
			int pegId;

			while ( ( pegId = reader.nextInt() ) != 0 ) {
				hiQ.setPeg( pegId );
			}

			simulate( hiQ );
		}

		System.out.println( "END OF OUTPUT" );
	}

	private void simulate( HiQBoard hiQ ) {
		hiQ.play();
		System.out.println( hiQ.score() );
	}

	private static class HiQBoard {
		private static int[] dr = new int[] { 1, 0, -1, 0 };
		private static int[] dc = new int[] { 0, 1, 0, -1 };

		private static int[][] hiQPegNums;
		private static PegCoord[] pegCoords;

		static {
			pegCoords = new PegCoord[ 34 ];
			hiQPegNums = new int[ 7 ][ 7 ];
			int curPeg = 1;

			for ( int r = 0; r < 7; ++r ) {
				if ( r < 2 || r > 4 ) {
					for ( int c = 2; c < 5; ++c ) {
						hiQPegNums[r][c] = curPeg;
						pegCoords[curPeg] = new PegCoord( r, c );
						++curPeg;
					}
				} else {
					for ( int c = 0; c < 7; ++c ) {
						hiQPegNums[r][c] = curPeg;
						pegCoords[curPeg] = new PegCoord( r, c );
						++curPeg;
					}
				}
			}
		}

		private boolean[][] pegs = new boolean[ 7 ][ 7 ];

		public void setPeg( int pegId ) {
			PegCoord coord = pegCoords[pegId];
			pegs[coord.row][coord.col] = true;
		}

		public boolean pegEmpty( int pegId ) {
			PegCoord coord = pegCoords[pegId];
			return !pegs[coord.row][coord.col];
		}

		public void play() {
			boolean moved = true;

			while ( moved ) {
				moved = false;

				for ( int pegId = 33; pegId > 0 && !moved; --pegId ) {
					if ( pegEmpty( pegId ) ) {
						PegCoord coord = pegCoords[pegId];

						for ( int del = 0; del < dr.length; ++del ) {
							int r1 = coord.row + dr[del];
							int r2 = coord.row + 2 * dr[del];
							int c1 = coord.col + dc[del];
							int c2 = coord.col + 2 * dc[del];

							if ( onBoardAndOccupied( r1, c1 ) && onBoardAndOccupied( r2, c2 ) ) {
								moved = true;
								pegs[coord.row][coord.col] = true;
								pegs[r1][c1] = false;
								pegs[r2][c2] = false;
								break;
							}
						}
					}
				}
			}
		}

		private boolean onBoardAndOccupied( int row, int col ) {
			return row >= 0 && row < 7 && col >= 0 && col < 7 && hiQPegNums[row][col] > 0 && pegs[row][col];
		}

		public int score() {
			int score = 0;

			for ( int r = 0; r < 7; ++r ) {
				for ( int c = 0; c < 7; ++c ) {
					if ( pegs[r][c] ) {
						score += hiQPegNums[r][c];
					}
				}
			}

			return score;
		}
	}

	private static class PegCoord {
		private int row;
		private int col;

		public PegCoord( int row, int col ) {
			this.row = row;
			this.col = col;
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
