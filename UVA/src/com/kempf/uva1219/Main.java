package com.kempf.uva1219;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.StringTokenizer;

class Main {
	private static final Comparator<Player> cap = new CaptainComparator();
	private StringBuilder buffer = new StringBuilder( 16384 );

	void solve() throws IOException {
		InputReader reader = new InputReader( System.in );

		while ( true ) {
			String first = reader.readln().trim();
			if ( "0".equals( first ) ) {
				break;
			}
	
			Manager manager = new Manager();
			manager.addPlayer( loadPlayerCard( first ) );
			for ( int i = 1; i < 22; ++i ) {
				manager.addPlayer( loadPlayerCard( reader.readln().trim() ) );
			}

			String d = reader.readln().trim();
			String[] dc = d.split( "-" );
			buildTeam( manager, new int[] { Integer.parseInt( dc[0] ), Integer.parseInt( dc[1] ), Integer.parseInt( dc[2] ) } );
			buffer.append( '\n' );
		}

		System.out.print( buffer );
	}

	private void buildTeam( Manager manager, int[] desired ) {
		List<Player> all = new ArrayList<Player>();

		List<Player> goal = manager.getPlayersForRole( Role.G, 1 );
		all.addAll( goal );
		List<Player> def = manager.getPlayersForRole( Role.D, desired[Role.D.ordinal()] );
		all.addAll( def );
		List<Player> mid = manager.getPlayersForRole( Role.M, desired[Role.M.ordinal()] );
		all.addAll( mid );
		List<Player> str = manager.getPlayersForRole( Role.S, desired[Role.S.ordinal()] );
		all.addAll( str );

		if ( all.size() != 11 ) {
			buffer.append( "IMPOSSIBLE TO ARRANGE\n" );
		} else {
			Collections.sort( all, cap );
			Player captain = all.get( 0 );
			goal.remove( captain );
			def.remove( captain );
			mid.remove( captain );
			str.remove( captain );

			append( Collections.singletonList( captain ) );
			append( goal );
			append( def );
			append( mid );
			append( str );
		}
	}

	private void append( List<Player> ps ) {
		for ( Player p : ps ) {
			p.append( buffer );
		}
	}

	private Player loadPlayerCard( String line ) {
		String[] p = line.split( "\\s+" );
		int num = Integer.parseInt( p[0] );
		String name = p[1];
		Role role = Role.valueOf( p[2] );
		Player player = new Player( num, name, role );

		for ( int i = 3; i < p.length; ++i ) {
			player.addTenure( Seasons.parse( p[i] ) );
		}

		return player;
	}

	private static class CaptainComparator implements Comparator<Player> {

		@Override
		public int compare( Player a, Player b ) {
			int ydif = b.tenure.totalSeasons - a.tenure.totalSeasons;
			if ( ydif != 0 ) {
				return ydif;
			}

//			int tdiff = b.tenure.tenureSpread - a.tenure.tenureSpread;
//			if ( tdiff != 0 ) {
//				return tdiff;
//			}

			return b.num - a.num;
		}

	}

	private static class Manager {
		private Map<Role, List<Player>> roleToPlayers = new HashMap<Role, List<Player>>();

		public void addPlayer( Player p ) {
			getRoleList( p.role ).add( p );
		}

		public List<Player> getPlayersForRole( Role role, int num ) {
			List<Player> chosen = new ArrayList<Player>();
			List<Player> ps = getRoleList( role );

			if ( ps.size() < num ) {
				return chosen;
			}

			Collections.sort( ps );
			for ( int i = 0; i < num; ++i ) {
				chosen.add( ps.get( i ) );
			}

			return chosen;
		}

		public List<Player> getRoleList( Role role ) {
			List<Player> p = roleToPlayers.get( role );

			if ( p == null ) {
				p = new ArrayList<Player>();
				roleToPlayers.put( role, p );
			}

			return p;
		}
	}

	private static class Player implements Comparable<Player> {
		private int num;
		private String name;
		private Role role;
		private TeamHistory tenure = new TeamHistory();

		public Player( int num, String name, Role role ) {
			this.num = num;
			this.name = name;
			this.role = role;
		}

		public void append( StringBuilder buf ) {
			buf.append( num ).append( ' ' ).append( name ).append( ' ' ).append( role ).append( '\n' );
		}

		public void addTenure( Seasons s ) {
			tenure.addTenure( s );
		}

		@Override
		public int compareTo( Player o ) {
			return num - o.num;
		}

	}

	private static class TeamHistory implements Comparable<TeamHistory> {
		private List<Seasons> seasons = new ArrayList<Seasons>();
		private int totalSeasons;
		private int tenureSpread;

		public void addTenure( Seasons s ) {
			seasons.add( s );
			totalSeasons += s.getTenure();
			Collections.sort( seasons );
			tenureSpread = seasons.get( seasons.size() - 1 ).end - seasons.get( 0 ).start;
		}

		@Override
		public int compareTo( TeamHistory o ) {
			return o.totalSeasons - totalSeasons;
		}

	}

	private static class Seasons implements Comparable<Seasons> {

		public static Seasons parse( String str ) {
			String[] se = str.split( "-" );
			return new Seasons( Integer.parseInt( se[0] ), Integer.parseInt( se[1] ) );
		}

		private int start;
		private int end;
		private int tenure;

		public Seasons( int start, int end ) {
			this.start = start;
			this.end = end;

			int y = start;
			while ( y <= end ) {
				++y;
				++tenure;
			}
		}

		public int getTenure() {
			return tenure;
		}

		@Override
		public int compareTo( Seasons o ) {
			return start - o.start;
		}

	}

	private static enum Role {
		D, M, S, G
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

		public double nextDouble() {
			String next = next();

			if ( next == null ) {
				return -1;
			}

			return Double.parseDouble( next );
		}

		public long nextLong() {
			String next = next();

			if ( next == null ) {
				return -1;
			}

			return Long.parseLong( next );
		}

		public int nextInt() {
			String next = next();

			if ( next == null ) {
				return -1;
			}

			return Integer.parseInt( next );
		}
	}

	public static void main( String args[] ) throws IOException {
		new Main().solve();
	}

}
