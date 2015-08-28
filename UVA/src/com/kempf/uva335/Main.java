package com.kempf.uva335;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.StringTokenizer;

class Main {

	void solve() throws IOException {
		InputReader reader = new InputReader( System.in );
		MailSystem system = loadSystem( reader );
		StringBuilder buffer = new StringBuilder( 16384 );
		boolean delivered = false;

		while ( !delivered ) {
			String ins = reader.readln().trim();
			char insc = ins.charAt( 0 );
			String machine = "";

			if ( insc == 'A' || insc == 'U' || insc == 'D' ) {
				StringTokenizer tokes = new StringTokenizer( ins );
				tokes.nextToken();
				machine = tokes.nextToken();
			}

			switch ( insc ) {
				case 'A' :
					buffer.append( machine ).append( " =>" ).append( system.route( machine ) ).append( '\n' );
					break;
				case 'U' :
					system.destsUp.put( machine, true );
					break;
				case 'D' :
					system.destsUp.put( machine, false );
					break;
				case 'X' :
					delivered = true;
			}
		}

		System.out.print( buffer );
	}

	private MailSystem loadSystem( InputReader reader ) throws IOException {
		int MX = reader.nextInt();
		MailSystem system = new MailSystem();
		String from = null;

		for ( int i = 0; i < MX; ++i ) {
			String record = reader.readln();
			StringTokenizer tokes = new StringTokenizer( record );

			if ( tokes.countTokens() == 3 ) {
				from = tokes.nextToken();
			}

			int pref = Integer.parseInt( tokes.nextToken() );
			String dest = tokes.nextToken();
			system.addRoute( from, pref, dest );
		}

		system.prepareForMail();
		return system;
	}

	private static class MailSystem {
		private Map<String, MXRecord> nameToMX = new HashMap<String, MXRecord>();
		private List<MXRecord> wcs = new ArrayList<MXRecord>();
		private Map<String, Boolean> destsUp = new HashMap<String, Boolean>();

		public void addRoute( String from, int pref, String dest ) {
			getRecord( from ).addRoute( pref, dest );
			destsUp.put( dest, true );
		}

		public void prepareForMail() {
			for ( MXRecord record : nameToMX.values() ) {
				record.prepareForMail();
			}
		}

		public String route( String from ) {
			List<MXRecord> matched = match( from );

			if ( matched.isEmpty() ) {
				return "";
			}

			for ( MXRecord record : matched ) {
				for ( Route route : record.routes ) {
					if ( destsUp.get( route.machine ) ) {
						return " " + route.machine;
					}
				}
			}

			return "";
		}

		private List<MXRecord> match( String from ) {
			List<MXRecord> matches = new ArrayList<MXRecord>();
			for ( MXRecord record : wcs ) {
				if ( record.machine.canRoute( from ) ) {
					matches.add( record );
				}
			}

			Collections.sort( matches );
			return matches;
		}

		private MXRecord getRecord( String name ) {
			MXRecord record = nameToMX.get( name );

			if ( record == null ) {
				record = new MXRecord( name );
				nameToMX.put( name, record );
				wcs.add( record );
			}

			return record;
		}
	}

	protected static class MachineName {
		private String routingName;
		private boolean haswc;

		public MachineName( String name ) {
			this.routingName = name;

			if ( name.startsWith( "*" ) ) {
				routingName = name.substring( 1 );
				haswc = true;
			}
		}

		public boolean canRoute( String other ) {
			return other.endsWith( routingName );
		}

	}

	private static class MXRecord implements Comparable<MXRecord> {
		private MachineName machine;
		private List<Route> routes = new ArrayList<Route>();

		public MXRecord( String machine ) {
			this.machine = new MachineName( machine );
		}

		public void addRoute( int pref, String destMachine ) {
			routes.add( new Route( pref, destMachine ) );
		}

		public void prepareForMail() {
			Collections.sort( routes );
		}

		@Override
		public int compareTo( MXRecord o ) {
			return o.machine.routingName.length() - machine.routingName.length();
		}

	}

	private static class Route implements Comparable<Route> {
		private int pref;
		private String machine;

		public Route( int pref, String machine ) {
			this.pref = pref;
			this.machine = machine;
		}

		@Override
		public int compareTo( Route o ) {
			return pref - o.pref;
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
