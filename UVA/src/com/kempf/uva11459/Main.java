package com.kempf.uva11459;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.StringTokenizer;

class Main {

	void solve() throws IOException {
		StringTokenizer data;

		int testCaseCount = Integer.parseInt( Main.readln() );
		for ( int caseIdx = 0; caseIdx < testCaseCount; ++caseIdx ) {
			data = new StringTokenizer( Main.readln() );

			int playerCount = Integer.parseInt( data.nextToken() );
			int tubeCount = Integer.parseInt( data.nextToken() );
			int rolls = Integer.parseInt( data.nextToken() );

			int[] players = getPlayers( playerCount );
			int[] tubes = loadTubes( tubeCount );

			boolean haveWinner = false;
			for ( int i = 0; i < rolls; ++i ) {
				int roll = Integer.parseInt( Main.readln() );

				if ( haveWinner ) {
					continue;
				}

				int playerId = i % playerCount;
				int nextLoc = players[playerId] + roll;

				if ( nextLoc >= 100 ) {
					players[playerId] = 100;
					haveWinner = true;
				} else {
					if ( tubes[nextLoc] != 0 ) {
						players[playerId] = tubes[nextLoc];

						if ( players[playerId] >= 100 ) {
							players[playerId] = 100;
							haveWinner = true;
						}
					} else {
						players[playerId] = nextLoc;
					}
				}
			}

			for ( int i = 0; i < players.length; ++i ) {
				System.out.println( String.format( "Position of player %d is %d.", i + 1, players[i] ) );
			}
		}
	}

	private int[] loadTubes( int tubeCount ) throws IOException {
		int[] tubes = new int[ 100 ];
		StringTokenizer data;

		for ( int i = 0; i < tubeCount; ++i ) {
			data = new StringTokenizer( Main.readln() );

			int begin = Integer.parseInt( data.nextToken() );
			int end = Integer.parseInt( data.nextToken() );
			tubes[begin] = end;
		}

		return tubes;
	}

	private int[] getPlayers( int playerCount ) {
		int[] players = new int[ playerCount ];

		for ( int i = 0; i < playerCount; ++i ) {
			players[i] = 1;
		}

		return players;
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
