package com.kempf.uva11975;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.ArrayList;
import java.util.List;
import java.util.StringTokenizer;

class Main {

	void solve() throws IOException {
		InputReader reader = new InputReader( System.in );
		int cases = reader.nextInt();
		int[] calls = new int[ 75 ];
		int[] prizes = new int[ 4 ];
		List<Card> cards = new ArrayList<Card>( 1000 );

		for ( int i = 1; i <= cases; ++i ) {
			if ( i > 1 ) {
				System.out.println();
			}
			System.out.println( String.format( "Case %d:", i ) );

			cards.clear();
			int balls = reader.nextInt();
			int numCards = reader.nextInt();

			for ( int j = 0; j < balls; ++j ) {
				calls[j] = reader.nextInt();
			}

			for ( int j = 0; j < prizes.length; ++j ) {
				prizes[j] = reader.nextInt();
			}

			for ( int j = 0; j < numCards; ++j ) {
				cards.add( new Card( reader ) );
			}

			processCards( balls, calls, prizes, cards );
		}
	}

	private void processCards( int numCards, int[] calls, int[] prizes, List<Card> cards ) {
		for ( int i = 0; i < numCards; ++i ) {
			for ( Card card : cards ) {
				card.mark( calls[i], i + 1 );
			}
		}

		StringBuilder buffer = new StringBuilder( 2048 );
		for ( Card card : cards ) {
			buffer.append( card.score( prizes ) ).append( '\n' );
		}

		System.out.print( buffer );
	}

	public static class Card {
		private static final int COVERED = -1;

		private int[][] grid = new int[ 5 ][ 5 ];
		private boolean wonCorners;
		private boolean wonMidline;
		private boolean wonDiags;
		private int marks;

		public Card( InputReader reader ) {
			for ( int i = 0; i < 25; ++i ) {
				grid[i / 5][i % 5] = reader.nextInt();
			}
		}

		public int score( int[] prizes ) {
			int score = 0;

			if ( wonCorners ) {
				score += prizes[0];
			}

			if ( wonMidline ) {
				score += prizes[1];
			}

			if ( wonDiags ) {
				score += prizes[2];
			}

			if ( marks == 25 ) {
				score += prizes[3];
			}

			return score;
		}

		public boolean gameOver() {
			return marks == 25;
		}

		private void mark( int ball, int callNum ) {
			int col = ball / 15;

			if ( ball % 15 == 0 ) {
				--col;
			}

			for ( int r = 0; r < 5; ++r ) {
				if ( grid[r][col] == ball ) {
					grid[r][col] = COVERED;
					++marks;
				}
			}

			checkWins( callNum );
		}

		private void checkWins( int callNum ) {
			if ( !wonCorners && callNum <= 35 ) {
				checkCorners();
			}

			if ( !wonMidline && callNum <= 40 ) {
				checkMidline();
			}

			if ( !wonDiags && callNum <= 45 ) {
				checkDiags();
			}
		}

		private void checkDiags() {
			wonDiags = grid[0][0] == COVERED && grid[0][4] == COVERED && grid[4][0] == COVERED && grid[4][4] == COVERED && grid[1][1] == COVERED
					&& grid[2][2] == COVERED && grid[3][3] == COVERED && grid[1][3] == COVERED && grid[3][1] == COVERED;
		}

		private void checkCorners() {
			wonCorners = grid[0][0] == COVERED && grid[0][4] == COVERED && grid[4][0] == COVERED && grid[4][4] == COVERED;
		}

		private void checkMidline() {
			wonMidline = grid[2][0] == COVERED && grid[2][1] == COVERED && grid[2][2] == COVERED && grid[2][3] == COVERED && grid[2][4] == COVERED;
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
