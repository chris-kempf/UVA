package com.kempf.uva10172;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.HashMap;
import java.util.LinkedList;
import java.util.Map;
import java.util.StringTokenizer;

class Main {

	void solve() throws IOException {
		InputReader reader = new InputReader( System.in );
		int teams;
		StringBuilder buffer = new StringBuilder( 8096 );
		int scenario = 1;

		while ( ( teams = reader.nextInt() ) != 0 ) {
			buffer.setLength( 0 );
			buffer.append( "Scenario #" ).append( scenario ).append( '\n' );
			TeamMemberManager manager = loadTeams( reader, teams );
			processCommands( manager, buffer, reader );
			System.out.println( buffer );
			++scenario;
		}
	}

	private void processCommands( TeamMemberManager teamIdManager, StringBuilder buffer, InputReader reader ) {
		String instruction;
		LinkedList<Team> teamQueue = new LinkedList<Team>();
		TeamManager teamManager = new TeamManager();

		while ( !( instruction = reader.next() ).equals( "STOP" ) ) {
			if ( "DEQUEUE".equals( instruction ) ) {
				Team team = teamQueue.getFirst();
				buffer.append( team.dequeue() ).append( '\n' );

				if ( team.isEmpty() ) {
					teamQueue.removeFirst();
				}
			} else {
				int memberId = reader.nextInt();
				int teamId = teamIdManager.getTeamId( memberId );
				Team team = teamManager.getTeam( teamId );

				if ( team.isEmpty() ) {
					teamQueue.add( team );
				}

				team.enqueue( memberId );
			}
		}
	}

	private TeamMemberManager loadTeams( InputReader reader, int numTeams ) {
		TeamMemberManager manager = new TeamMemberManager();

		for ( int teamId = 0; teamId < numTeams; ++teamId ) {
			int memberCount = reader.nextInt();

			for ( int j = 0; j < memberCount; ++j ) {
				manager.addTeamMember( reader.nextInt(), teamId );
			}
		}

		return manager;
	}

	private static class Team {
		private int headIdx;
		private int tailIdx;
		private int[] memberIds = new int[ 1000 ];

		public void reset() {
			headIdx = 0;
			tailIdx = 0;
		}

		public int dequeue() {
			return memberIds[headIdx++];
		}

		public void enqueue( int memberId ) {
			memberIds[tailIdx++] = memberId;
		}

		public boolean isEmpty() {
			return headIdx == tailIdx;
		}
	}

	private static class TeamManager {
		private Map<Integer, Team> idToTeam = new HashMap<Integer, Team>();

		public Team getTeam( int id ) {
			Team team = idToTeam.get( id );

			if ( team == null ) {
				team = new Team();
				idToTeam.put( id, team );
			}

			return team;
		}
	}

	private static class TeamMemberManager {
		private Map<Integer, Integer> idToTeam = new HashMap<Integer, Integer>();

		public void addTeamMember( int memberId, int team ) {
			idToTeam.put( memberId, team );
		}

		public int getTeamId( int memberId ) {
			return idToTeam.get( memberId );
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
