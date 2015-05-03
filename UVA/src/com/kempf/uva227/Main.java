package com.kempf.uva227;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.StringTokenizer;

class Main {
	private static final String NO_FINAL = "This puzzle has no final configuration.";

	void solve() throws IOException {
		String firstRow;
		int puzzleId = 1;

		while ( ( firstRow = Main.readln() ) != null ) {
			if ( "Z".equals( firstRow ) ) {
				break;
			}

			if ( puzzleId > 1 ) {
				System.out.println();
			}
			
			System.out.println( String.format( "Puzzle #%d:", puzzleId ) );
			Puzzle puzzle = new Puzzle();
			puzzle.addRow( firstRow );
			for ( int i = 1; i < 5; ++i ) {
				puzzle.addRow( Main.readln() );
			}

			boolean done = false;
			boolean valid = true;
			while ( !done ) {
				firstRow = Main.readln();

				for ( char c : firstRow.toCharArray() ) {
					if ( c == '0' ) {
						done = true;
						break;
					}

					if ( !puzzle.move( c ) ) {
						valid = false;
					}
				}
			}

			if ( valid ) {
				System.out.print( puzzle.getFInalConfig() );
			} else {
				System.out.println( NO_FINAL );
			}

			++puzzleId;
		}
	}

	private static class Puzzle {
		private int idx;
		private char[][] puzzle = new char[ 5 ][];
		private int spaceRow;
		private int spaceCol;

		public String getFInalConfig() {
			StringBuilder buffer = new StringBuilder( 64 );

			for ( int r = 0; r < 5; ++r ) {
				for ( int c = 0; c < 5; ++c ) {
					buffer.append( puzzle[r][c] );

					if ( c != 4 ) {
						buffer.append( ' ' );
					}
				}

				buffer.append( '\n' );
			}

			return buffer.toString();
		}

		public void addRow( String row ) {
			puzzle[idx] = row.toCharArray();

			for ( int i = 0; i < puzzle[idx].length; ++i ) {
				if ( puzzle[idx][i] == ' ' ) {
					spaceRow = idx;
					spaceCol = i;
				}
			}

			++idx;
		}

		public boolean move( char move ) {
			switch ( move ) {
				case 'A' :
					return swapEmptyWith( spaceRow - 1, spaceCol );
				case 'B' :
					return swapEmptyWith( spaceRow + 1, spaceCol );
				case 'L' :
					return swapEmptyWith( spaceRow, spaceCol - 1 );
				case 'R' :
					return swapEmptyWith( spaceRow, spaceCol + 1 );
			}

			return true;
		}

		private boolean swapEmptyWith( int row, int col ) {
			if ( row < 0 || row >= 5 || col < 0 || col >= 5 ) {
				return false;
			}

			char swap = puzzle[row][col];
			puzzle[row][col] = ' ';
			puzzle[spaceRow][spaceCol] = swap;

			spaceRow = row;
			spaceCol = col;
			return true;
		}
	}

	private static BufferedReader br = new BufferedReader( new InputStreamReader( System.in ), 65536 );

	static String readln() throws IOException {
		return br.readLine();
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
