package com.kempf.uva285;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.ArrayList;
import java.util.List;
import java.util.StringTokenizer;

class Main {
	private static final String CORRECT = "The solution is correct.";
	private static final String INCORRECT = "The solution is incorrect.";

	void solve() throws IOException {
		String input;
		StringTokenizer data;
		List<CrosswordEntry> words = new ArrayList<CrosswordEntry>();

		while ( ( input = Main.readln() ) != null ) {
			if ( input.startsWith( "#" ) ) {
				int cols = Integer.parseInt( Main.readln().trim() );
				int rows = Integer.parseInt( Main.readln().trim() );

				process( cols, rows, Main.readln(), words );
				words.clear();
			} else {
				data = new StringTokenizer( input );
				words.add( new CrosswordEntry( data.nextToken(), Integer.parseInt( data.nextToken() ) - 1, Integer.parseInt( data.nextToken() ) - 1,
						Direction.valueOf( data.nextToken() ) ) );
			}
		}
	}

	private void process( int cols, int rows, String chars, List<CrosswordEntry> entries ) {
		String givenSolution = getSolution( chars );
		String validSolution = solve( cols, rows, entries );

		if ( validSolution.equals( INCORRECT ) || !givenSolution.equals( validSolution ) ) {
			System.out.println( INCORRECT );
		} else {
			System.out.println( CORRECT );
		}
	}

	private String solve( int cols, int rows, List<CrosswordEntry> entries ) {
		char[][] crossword = new char[ rows ][ cols ];

		int lastUsedRow = -1;
		int lastUsedCol = -1;
		for ( CrosswordEntry entry : entries ) {
			int c = entry.col;
			int r = entry.row;

			for ( int idx = 0; idx < entry.word.length(); ++idx ) {
				char next = entry.word.charAt( idx );

				int col = c + idx * entry.dir.dc;
				int row = r + idx * entry.dir.dr;

				if ( row > lastUsedRow ) {
					lastUsedRow = row;
				}

				if ( col > lastUsedCol ) {
					lastUsedCol = col;
				}

				if ( row >= crossword.length || row < 0 || col >= crossword[0].length || col < 0 ) {
					return INCORRECT;
				}

				crossword[row][col] = next;
			}
		}

		if ( lastUsedRow != ( rows - 1 ) || lastUsedCol != ( cols - 1 ) ) {
			crossword[rows - 1][cols - 1] = '#';
		}

		return cleanSolution( crossword, rows, cols );
	}

	private String getSolution( String chars ) {
		StringBuilder buffer = new StringBuilder( chars.length() );

		for ( char c : chars.toCharArray() ) {
			if ( c != ' ' && c != '$' ) {
				buffer.append( c );
			}
		}

		return buffer.toString();
	}

	private String cleanSolution( char[][] crossword, int rows, int cols ) {
		StringBuilder buffer = new StringBuilder( rows * cols );

		if ( crossword[rows - 1][cols - 1] == '#' ) {
			return INCORRECT;
		}

		for ( int r = 0; r < rows; ++r ) {
			for ( int c = 0; c < cols; ++c ) {
				if ( crossword[r][c] != ' ' && crossword[r][c] != 0 ) {
					buffer.append( crossword[r][c] );
				}
			}
		}

		return buffer.toString();
	}

	private static enum Direction {
		u( 0, -1 ), r( 1, 0 ), d( 0, 1 ), l( -1, 0 );

		private int dc;
		private int dr;

		private Direction( int dc, int dr ) {
			this.dc = dc;
			this.dr = dr;
		}

	}

	private static class CrosswordEntry {
		private String word;
		private int col;
		private int row;
		private Direction dir;

		public CrosswordEntry( String word, int col, int row, Direction dir ) {
			this.word = word;
			this.col = col;
			this.row = row;
			this.dir = dir;
		}

	}

	private String readNextNonEmptyLine() throws IOException {
		String input = Main.readln();

		while ( input.trim().isEmpty() ) {
			input = Main.readln();
		}

		return input;
	}

	private static BufferedReader br = new BufferedReader( new InputStreamReader( System.in ), 65536 );

	static String readln() throws IOException {
		return br.readLine();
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
