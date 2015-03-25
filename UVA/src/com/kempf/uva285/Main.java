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

				process( buildCrossword( cols, rows, Main.readln() ), words );
				words.clear();
			} else {
				data = new StringTokenizer( input );
				words.add( new CrosswordEntry( data.nextToken(), Integer.parseInt( data.nextToken() ) - 1, Integer.parseInt( data.nextToken() ) - 1,
						Direction.valueOf( data.nextToken() ) ) );
			}
		}
	}

	private void process( char[][] crossword, List<CrosswordEntry> entries ) {
		for ( CrosswordEntry entry : entries ) {
			int x = entry.x;
			int y = entry.y;

			for ( int idx = 0; idx < entry.word.length(); ++idx ) {
				char next = entry.word.charAt( idx );

				int row = x + idx * entry.dir.dx;
				int col = y + idx * entry.dir.dy;

				if ( row >= crossword.length || row < 0 || col >= crossword[0].length || col < 0 ) {
					System.out.println( INCORRECT );
					return;
				}

				if ( crossword[row][col] != next ) {
					System.out.println( INCORRECT );
					return;
				}
			}
		}

		System.out.println( CORRECT );
	}

	private char[][] buildCrossword( int cols, int rows, String chars ) {
		char[][] cross = new char[ rows ][ cols ];

		for ( int r = 0; r < rows; ++r ) {
			for ( int c = 0; c < cols; ++c ) {
				cross[r][c] = chars.charAt( r * c + c );
			}
		}

		return cross;
	}

	private static enum Direction {
		u( -1, 0 ), r( 0, 1 ), d( 1, 0 ), l( 0, -1 );

		private int dx;
		private int dy;

		private Direction( int dx, int dy ) {
			this.dx = dx;
			this.dy = dy;
		}

	}

	private static class CrosswordEntry {
		private String word;
		private int x;
		private int y;
		private Direction dir;

		public CrosswordEntry( String word, int x, int y, Direction dir ) {
			this.word = word;
			this.x = x;
			this.y = y;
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
