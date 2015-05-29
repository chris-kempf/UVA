package com.kempf.uva11804;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;
import java.util.StringTokenizer;

class Main {

	void solve() throws IOException {
		InputReader reader = new InputReader( System.in );
		int cases = reader.nextInt();
		List<Player> players = new ArrayList<Player>( 10 );
		List<Player> attackers = new ArrayList<Player>( 10 );
		List<Player> defenders = new ArrayList<Player>( 10 );

		for ( int i = 1; i <= cases; ++i ) {
			players.clear();
			attackers.clear();
			defenders.clear();

			for ( int j = 0; j < 10; ++j ) {
				players.add( new Player( reader ) );
			}

			Collections.sort( players );

			for ( int j = 0; j < 10; ++j ) {
				if ( j < 5 ) {
					attackers.add( players.get( j ) );
				} else {
					defenders.add( players.get( j ) );
				}
			}

			System.out.println( "Case " + i + ":" );
			System.out.print( new Formation( attackers, defenders ) );
		}
	}

	private static class PlayerNameComp implements Comparator<Player> {

		@Override
		public int compare( Player o1, Player o2 ) {
			return o1.name.compareTo( o2.name );
		}

	}

	private static class Formation {
		private static final PlayerNameComp comp = new PlayerNameComp();

		private List<Player> attack = new ArrayList<Player>();
		private List<Player> defend = new ArrayList<Player>();

		public Formation( List<Player> attack, List<Player> defend ) {
			this.attack = attack;
			this.defend = defend;

			Collections.sort( attack, comp );
			Collections.sort( defend, comp );
		}

		@Override
		public String toString() {
			StringBuilder buffer = new StringBuilder( 256 );

			appendNames( attack, buffer );
			appendNames( defend, buffer );

			return buffer.toString();
		}

		private void appendNames( List<Player> players, StringBuilder buffer ) {
			buffer.append( '(' );

			for ( int i = 0; i < 5; ++i ) {
				if ( i == 0 ) {
					buffer.append( players.get( i ).name );
				} else {
					buffer.append( ", " ).append( players.get( i ).name );
				}
			}

			buffer.append( ")\n" );
		}

	}

	private static class Player implements Comparable<Player> {
		private String name;
		private int attack;
		private int defend;

		public Player( InputReader reader ) {
			name = reader.next();
			attack = reader.nextInt();
			defend = reader.nextInt();
		}

		@Override
		public int compareTo( Player o ) {
			int dif = o.attack - attack;

			if ( dif != 0 ) {
				return dif;
			}

			dif = defend - o.defend;

			if ( dif != 0 ) {
				return dif;
			}

			return name.compareTo( o.name );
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
