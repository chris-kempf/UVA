package com.kempf.uva647;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.StringTokenizer;

class Main {

	void solve() throws IOException {
		InputReader reader = new InputReader( System.in );
		List<Integer> rolls = loadRolls( reader );

		int numPlayers;
		while ( ( numPlayers = reader.nextInt() ) != 0 ) {
			Player[] players = new Player[ numPlayers ];

			for ( int i = 1; i <= numPlayers; ++i ) {
				players[i - 1] = new Player( i );
			}

			ChutesAndLadders cl = new ChutesAndLadders( reader, players );
			System.out.println( cl.play( rolls ) );
		}
	}

	private List<Integer> loadRolls( InputReader reader ) {
		List<Integer> rolls = new ArrayList<Integer>();
		int roll;

		while ( ( roll = reader.nextInt() ) != 0 ) {
			rolls.add( roll );
		}

		return rolls;
	}

	private static class Player {
		private int id;
		private int loc;
		private boolean lostTurn;

		public Player( int id ) {
			this.id = id;
		}

		public boolean lostTurn() {
			return lostTurn;
		}

		public void setLostTurn( boolean lostTurn ) {
			this.lostTurn = lostTurn;
		}

	}

	public static class ChutesAndLadders {
		private ChuteLadderManager clm;
		private Player[] players;
		private SpecialSquares specials;
		private int activePlayerIdx = -1;

		public ChutesAndLadders( InputReader reader, Player[] players ) {
			this.players = players;
			clm = new ChuteLadderManager( reader );
			specials = new SpecialSquares( reader );
		}

		public int play( List<Integer> rolls ) {
			int rollIdx = 0;

			while ( true ) {
				Player activePlayer = getNextPlayer();
				int nextRoll = rolls.get( rollIdx++ );
				int nextLoc = activePlayer.loc + nextRoll;

				if ( nextLoc == 100 ) {
					return activePlayer.id;
				}

				if ( nextLoc < 100 ) {
					if ( specials.isSpecial( nextLoc ) ) {
						activePlayer.loc = nextLoc;

						switch ( specials.getSpecial( nextLoc ) ) {
							case LoseTurn :
								activePlayer.setLostTurn( true );
								break;
							case ExtraTurn :
								decPlayerIdx();
								break;
						}
					} else if ( clm.canWarp( nextLoc ) ) {
						activePlayer.loc = clm.getEnd( nextLoc );
					} else {
						activePlayer.loc = nextLoc;
					}
				}
			}
		}

		private Player getNextPlayer() {
			incPlayerIdx();
			Player nextPlayer = players[activePlayerIdx];

			while ( nextPlayer.lostTurn() ) {
				nextPlayer.setLostTurn( false );
				incPlayerIdx();
				nextPlayer = players[activePlayerIdx];
			}

			return nextPlayer;
		}

		private void decPlayerIdx() {
			--activePlayerIdx;

			if ( activePlayerIdx < 0 ) {
				activePlayerIdx = players.length - 1;
			}
		}

		private void incPlayerIdx() {
			++activePlayerIdx;

			if ( activePlayerIdx == players.length ) {
				activePlayerIdx = 0;
			}
		}
	}

	private static class SpecialSquares {
		private SpecialSquare[] specials = new SpecialSquare[ 101 ];

		public SpecialSquares( InputReader reader ) {
			Arrays.fill( specials, SpecialSquare.NotSpecial );
			int special;

			while ( ( special = reader.nextInt() ) != 0 ) {
				if ( special < 0 ) {
					specials[-special] = SpecialSquare.LoseTurn;
				} else {
					specials[special] = SpecialSquare.ExtraTurn;
				}
			}
		}

		public boolean isSpecial( int spot ) {
			return specials[spot] != SpecialSquare.NotSpecial;
		}

		public SpecialSquare getSpecial( int spot ) {
			return specials[spot];
		}

	}

	private static enum SpecialSquare {
		LoseTurn,
		ExtraTurn,
		NotSpecial;
	}

	private static class ChuteLadderManager {
		private Map<Integer, Integer> startToEnd = new HashMap<Integer, Integer>();

		public ChuteLadderManager( InputReader reader ) {
			while ( true ) {
				int start = reader.nextInt();
				int end = reader.nextInt();

				if ( start == 0 && end == 0 ) {
					break;
				}

				startToEnd.put( start, end );
			}
		}

		public boolean canWarp( int loc ) {
			return startToEnd.get( loc ) != null;
		}

		public int getEnd( int start ) {
			Integer end = startToEnd.get( start );

			if ( end == null ) {
				return start;
			}

			return end;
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
