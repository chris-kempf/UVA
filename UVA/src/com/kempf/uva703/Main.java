package com.kempf.uva703;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import java.util.StringTokenizer;

class Main {

	void solve() throws IOException {
		InputReader reader = new InputReader( System.in );
		int[][] tourney = new int[ 100 ][ 100 ];
		int N;
		List<Player> players = new ArrayList<Player>( 100 );
		Set<Undecidable> undecidables = new HashSet<Undecidable>( 100 );
		Set<Integer> uniqueScores = new HashSet<Integer>();

		while ( ( N = reader.nextInt() ) != -1 ) {
			players.clear();
			undecidables.clear();
			uniqueScores.clear();

			for ( int i = 0; i < N; ++i ) {
				int wins = 0;

				for ( int j = 0; j < N; ++j ) {
					tourney[i][j] = reader.nextInt();
					wins += tourney[i][j];
				}

				uniqueScores.add( wins );
				players.add( new Player( i, i + 1, wins ) );
			}

			List<Player> playersMatchingWinTotal = new ArrayList<Player>();
			for ( int wins : uniqueScores ) {
				for ( Player player : players ) {
					if ( player.wins == wins ) {
						playersMatchingWinTotal.add( player );
					}
				}

				if ( playersMatchingWinTotal.size() >= 3 ) {
					undecidables.addAll( decide( playersMatchingWinTotal, tourney ) );
				}
			}

			System.out.println( undecidables.size() );
			List<Undecidable> unList = new ArrayList<Undecidable>( undecidables );
			Collections.sort( unList );
			for ( Undecidable un : unList ) {
				System.out.println( un );
			}
		}
	}

	private Set<Undecidable> decide( List<Player> players, int[][] tourney ) {
		Set<Undecidable> uns = new HashSet<Undecidable>();
		int len = players.size();

		for ( int i = 0; i < len; ++i ) {
			for ( int j = i + 1; j < len; ++j ) {
				for ( int k = j + 1; k < len; ++k ) {
					Undecidable un = decide( new Player[] { players.get( i ), players.get( j ), players.get( k ) }, tourney );

					if ( un != null ) {
						uns.add( un );
					}
				}
			}
		}

		return uns;
	}

	private Undecidable decide( Player[] threeP, int[][] tourney ) {
		if ( allTies( threeP[0], threeP[1], threeP[2], tourney ) ) {
			Undecidable undecidable = new Undecidable( threeP[0].id, threeP[1].id, threeP[2].id );
			undecidable.orderForTie();
			return undecidable;
		}

		return beatCycle( threeP, tourney );
	}

	private static int[][] perms = new int[][] { new int[] { 0, 1, 2 }, new int[] { 0, 2, 1 }, new int[] { 2, 1, 0 }, new int[] { 1, 2, 0 },
			new int[] { 1, 0, 2 }, new int[] { 2, 0, 1 } };

	private Undecidable beatCycle( Player[] threeP, int[][] tourney ) {
		for ( int[] ord : perms ) {
			Player one = threeP[ord[0]];
			Player two = threeP[ord[1]];
			Player three = threeP[ord[2]];

			if ( aBeatB( one, two, tourney ) && aBeatB( two, three, tourney ) && aBeatB( three, one, tourney ) ) {
				Undecidable un = new Undecidable( one.id, two.id, three.id );
				un.orderForCycle( tourney );
				return un;
			}
		}

		return null;
	}

	private boolean aBeatB( Player a, Player b, int[][] tourney ) {
		return tourney[a.idx][b.idx] == 1;
	}

	private boolean allTies( Player one, Player two, Player three, int[][] tourney ) {
		return tourney[one.idx][two.idx] == 0 && tourney[two.idx][one.idx] == 0 && tourney[one.idx][three.idx] == 0
				&& tourney[three.idx][one.idx] == 0 && tourney[two.idx][three.idx] == 0 && tourney[three.idx][two.idx] == 0;
	}

	private static class Undecidable implements Comparable<Undecidable> {
		private int player1;
		private int player2;
		private int player3;

		public Undecidable( int player1, int player2, int player3 ) {
			this.player1 = player1;
			this.player2 = player2;
			this.player3 = player3;
		}

		public void orderForCycle( int[][] tourney ) {
			int[] players = new int[] { player1, player2, player3 };
			Arrays.sort( players );

			if ( tourney[players[0] - 1][players[1] - 1] == 1 && tourney[players[1] - 1][players[2] - 1] == 1 ) {
				assignFrom( players );
			} else {
				int temp = players[2];
				players[2] = players[0];
				players[0] = temp;
				assignFrom( players );
			}
		}

		public void orderForTie() {
			int[] players = new int[] { player1, player2, player3 };
			Arrays.sort( players );

			assignFrom( players );
		}

		private void assignFrom( int[] players ) {
			player1 = players[0];
			player2 = players[1];
			player3 = players[2];
		}

		public String toString() {
			return player1 + " " + player2 + " " + player3;
		}

		@Override
		public int hashCode() {
			final int prime = 31;
			int result = 1;
			result = prime * result + player1;
			result = prime * result + player2;
			result = prime * result + player3;
			return result;
		}

		@Override
		public boolean equals( Object obj ) {
			if ( this == obj )
				return true;
			if ( obj == null )
				return false;
			if ( getClass() != obj.getClass() )
				return false;
			Undecidable other = (Undecidable) obj;
			if ( player1 != other.player1 )
				return false;
			if ( player2 != other.player2 )
				return false;
			if ( player3 != other.player3 )
				return false;
			return true;
		}

		@Override
		public int compareTo( Undecidable o ) {
			int d1 = player1 - o.player1;
			if ( d1 != 0 ) {
				return d1;
			}

			int d2 = player2 - o.player2;
			if ( d2 != 0 ) {
				return d2;
			}

			return player3 - o.player3;
		}
	}

	private static class Player implements Comparable<Player> {
		private int idx;
		private int id;
		private int wins;

		public Player( int idx, int id, int wins ) {
			this.idx = idx;
			this.id = id;
			this.wins = wins;
		}

		@Override
		public int compareTo( Player o ) {
			return wins - o.wins;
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
