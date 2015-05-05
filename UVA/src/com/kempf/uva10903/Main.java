package com.kempf.uva10903;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.StringTokenizer;

class Main {

	void solve() throws IOException {
		InputReader reader = new InputReader( System.in );
		int numPlayers;
		Player[] players = new Player[ 101 ];
		int cases = 1;

		while ( ( numPlayers = reader.nextInt() ) != 0 ) {
			if ( cases > 1 ) {
				System.out.println();
			}

			for ( int i = 1; i <= numPlayers; ++i ) {
				players[i] = new Player();
			}

			int gamesPerPlayer = reader.nextInt();
			int games = numPlayers * gamesPerPlayer * ( numPlayers - 1 ) / 2;

			for ( int i = 0; i < games; ++i ) {
				int p1 = reader.nextInt();
				RSP one = RSP.valueOf( reader.next() );
				int p2 = reader.nextInt();
				RSP two = RSP.valueOf( reader.next() );

				if ( one != two ) {
					if ( one == RSP.rock && two == RSP.scissors || one == RSP.scissors && two == RSP.paper || one == RSP.paper && two == RSP.rock ) {
						players[p1].wins();
						players[p2].loses();
					} else if ( two == RSP.rock && one == RSP.scissors || two == RSP.scissors && one == RSP.paper || two == RSP.paper
							&& one == RSP.rock ) {
						players[p1].loses();
						players[p2].wins();
					}
				}
			}

			for ( int i = 1; i <= numPlayers; ++i ) {
				System.out.println( players[i].getWinPercentage() );
			}
			++cases;
		}
	}

	private static enum RSP {
		rock, scissors, paper;
	}

	private static class Player {
		private int wins;
		private int losses;

		public void wins() {
			++wins;
		}

		public void loses() {
			++losses;
		}

		public String getWinPercentage() {
			if ( wins + losses == 0 ) {
				return "-";
			}

			return String.format( "%.3f", (double) wins / (double) ( wins + losses ) );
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
