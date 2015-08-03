package com.kempf.uva570;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.Map;
import java.util.StringTokenizer;
import java.util.TreeMap;

class Main {

	void solve() throws IOException {
		InputReader reader = new InputReader( System.in );
		PlayerManager manager = new PlayerManager();
		String event;
		StringBuilder buffer = new StringBuilder( 16384 );

		while ( ( event = reader.next() ) != null ) {
			if ( "done".equals( event ) ) {
				break;
			}

			Play play = Play.valueOf( event );

			switch ( play ) {
				case C :
					++manager.games;
					checkin( manager, reader );
					break;
				case H :
					++manager.get( reader.next() ).hits;
					break;
				case K :
					++manager.get( reader.next() ).kills;
					break;
				case E :
					++manager.get( reader.next() ).errs;
					break;
				case B :
					++manager.get( reader.next() ).blocks;
					break;
				case D :
					++manager.get( reader.next() ).digs;
					break;
				case R :
					manager.report( buffer );
					break;
			}
		}

		System.out.print( buffer );
	}

	private void checkin( PlayerManager manager, InputReader reader ) {
		int players = reader.nextInt();

		for ( int i = 0; i < players; ++i ) {
			manager.checkin( reader.next() );
		}
	}

	private static class PlayerManager {
		private static final String REPORT_H1 = "Player  Hit Pct    KPG      BPG      DPG\n";
		private static final String REPORT_H2 = "-----------------------------------------\n";

		private Map<String, Player> nameToPlayer = new TreeMap<String, Player>();
		private int games;

		public void report( StringBuilder buffer ) {
			buffer.append( REPORT_H1 );
			buffer.append( REPORT_H2 );
			Player team = new Player();

			for ( String name : nameToPlayer.keySet() ) {
				Player player = nameToPlayer.get( name );
				player.report( name, buffer );
				team.combine( player );
			}

			team.games = games;
			team.report( "team", buffer );
			buffer.append( '\n' );
			clear();
		}

		public void checkin( String name ) {
			Player p = get( name );

			if ( p == null ) {
				nameToPlayer.put( name, new Player() );
			} else {
				++p.games;
			}
		}

		public Player get( String name ) {
			return nameToPlayer.get( name );
		}

		public void clear() {
			nameToPlayer.clear();
			games = 0;
		}
	}

	private static class Player {
		private int hits;
		private int kills;
		private int errs;
		private int blocks;
		private int digs;
		private int games = 1;

		public void combine( Player other ) {
			hits += other.hits;
			kills += other.kills;
			errs += other.errs;
			blocks += other.blocks;
			digs += other.digs;
		}

		public void report( String name, StringBuilder buffer ) {
			String ksp = (int) KPG() < 10 ? "    " : "   ";
			String bsp = (int) BPG() < 10 ? "    " : "   ";
			String dsp = (int) DPG() < 10 ? "    " : "   ";
			buffer.append( String.format( "%-8s%+.3f%s%2.3f%s%2.3f%s%2.3f\n", name, hitPerc(), ksp, KPG(), bsp, BPG(), dsp, DPG() ) );
		}

		public double hitPerc() {
			double numerator = kills - errs;
			double denominator = kills + errs + hits;

			if ( kills + errs + hits == 0 ) {
				return 0.0;
			}

			return numerator / denominator;
		}

		public double KPG() {
			return (double) kills / (double) games;
		}

		public double BPG() {
			return (double) blocks / (double) games;
		}

		public double DPG() {
			return (double) digs / (double) games;
		}

	}

	protected static enum Play {
		C,
		H,
		K,
		E,
		B,
		D,
		R;

		public static Play parse( String p ) {
			switch ( p.charAt( 0 ) ) {
				case 'C' :
					return C;
				case 'H' :
					return H;
				case 'K' :
					return K;
				case 'E' :
					return E;
				case 'B' :
					return B;
				case 'D' :
					return D;
				default:
					return R;
			}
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

	static class FastIntInputReader {
		private BufferedReader reader;
		private int idx;
		private String next;
		private int len;

		public FastIntInputReader( InputStream stream ) {
			reader = new BufferedReader( new InputStreamReader( stream ) );
		}

		public void next() throws IOException {
			next = reader.readLine().trim();
			idx = 0;
			len = next.length();
		}

		public int nextInt() throws IOException {
			if ( next == null || idx >= len ) {
				next();
			}

			while ( idx < len && next.charAt( idx ) == ' ' ) {
				++idx;
			}

			int num = 0;
			char ch;
			boolean neg = false;
			while ( idx < len && ( ch = next.charAt( idx ) ) != ' ' ) {
				if ( ch == '-' ) {
					neg = true;
				} else {
					num *= 10;
					num += ch - 48;
				}

				++idx;
			}

			return neg ? -num : num;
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
