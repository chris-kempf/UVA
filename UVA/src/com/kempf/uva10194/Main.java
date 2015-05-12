package com.kempf.uva10194;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.OutputStreamWriter;
import java.io.PrintWriter;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.StringTokenizer;

class Main {

	void solve() throws IOException {
		int tourneys = Integer.parseInt( Main.readln().trim() );
		PrintWriter writer = new PrintWriter( new OutputStreamWriter( System.out, "ISO-8859-1" ) );

		for ( int i = 0; i < tourneys; ++i ) {
			if ( i > 0 ) {
				writer.println();
			}

			Tournament tournament = new Tournament( Main.readln() );
			int teams = Integer.parseInt( Main.readln().trim() );

			for ( int j = 0; j < teams; ++j ) {
				tournament.addTeam( Main.readln() );
			}

			int games = Integer.parseInt( Main.readln().trim() );
			for ( int j = 0; j < games; ++j ) {
				tournament.addGame( new GameResult( Main.readln() ) );
			}

			writer.println( tournament.name );
			List<Team> standings = tournament.getStandings();
			for ( int j = 0, len = standings.size(); j < len; ++j ) {
				writer.println( standings.get( j ).getResult( j + 1 ) );
			}

			writer.flush();
		}
	}

	private static class GameResult {
		private String team1;
		private int goals1;
		private String team2;
		private int goals2;

		public GameResult( String game ) {
			String[] goalsByTeam = game.split( "@" );
			String[] t1 = goalsByTeam[0].split( "#" );
			team1 = t1[0];
			goals1 = Integer.parseInt( t1[1] );

			String[] t2 = goalsByTeam[1].split( "#" );
			team2 = t2[1];
			goals2 = Integer.parseInt( t2[0] );
		}
	}

	private static class Tournament {
		private String name;
		private Map<String, Team> nameToTeam = new HashMap<String, Team>();

		public Tournament( String name ) {
			this.name = name;
		}

		public List<Team> getStandings() {
			List<Team> standings = new ArrayList<Team>( nameToTeam.values() );
			Collections.sort( standings );
			return standings;
		}

		public void addGame( GameResult game ) {
			if ( game.goals1 == game.goals2 ) {
				getTeam( game.team1 ).addTie( game.goals1 );
				getTeam( game.team2 ).addTie( game.goals1 );
			} else if ( game.goals1 > game.goals2 ) {
				getTeam( game.team1 ).addWin( game.goals1, game.goals2 );
				getTeam( game.team2 ).addLoss( game.goals2, game.goals1 );
			} else {
				getTeam( game.team2 ).addWin( game.goals2, game.goals1 );
				getTeam( game.team1 ).addLoss( game.goals1, game.goals2 );
			}
		}

		public void addTeam( String name ) {
			nameToTeam.put( name, new Team( name ) );
		}

		private Team getTeam( String name ) {
			return nameToTeam.get( name );
		}

	}

	private static class Team implements Comparable<Team> {
		private int wins;
		private int losses;
		private int ties;
		private int gf;
		private int ga;
		private String name;

		public Team( String name ) {
			this.name = name;
		}

		public String getResult( int place ) {
			return String.format( "%d) %s %dp, %dg (%d-%d-%d), %dgd (%d-%d)", place, name, getPoints(), getGames(), wins, ties, losses, gf - ga, gf,
					ga );
		}

		public int getGames() {
			return wins + losses + ties;
		}

		public int getPoints() {
			return wins * 3 + ties;
		}

		public void addWin( int gf, int ga ) {
			++wins;
			this.ga += ga;
			this.gf += gf;
		}

		public void addLoss( int gf, int ga ) {
			++losses;
			this.ga += ga;
			this.gf += gf;
		}

		public void addTie( int goals ) {
			++ties;
			this.ga += goals;
			this.gf += goals;
		}

		@Override
		public int compareTo( Team o ) {
			int dif = comp( new int[] { getPoints(), wins, gf - ga, gf }, new int[] { o.getPoints(), o.wins, o.gf - o.ga, o.gf } );
			if ( dif != 0 ) {
				return dif;
			}

			int gDif = getGames() - o.getGames();
			if ( gDif != 0 ) {
				return gDif;
			}

			return name.toLowerCase().compareTo( o.name.toLowerCase() );
		}

		private int comp( int[] me, int[] other ) {
			for ( int i = 0; i < me.length; ++i ) {
				int dif = other[i] - me[i];

				if ( dif != 0 ) {
					return dif;
				}
			}

			return 0;
		}
	}

	private static BufferedReader br;

	static String readln() throws IOException {
		if ( br == null ) {
			br = new BufferedReader( new InputStreamReader( System.in, "ISO-8859-1" ), 65536 );
		}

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
