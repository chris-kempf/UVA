package com.kempf.uva10371;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.HashMap;
import java.util.Map;
import java.util.StringTokenizer;

class Main {

	void solve() throws IOException {
		InputReader reader = new InputReader( System.in );
		int cases = reader.nextInt();
		StringBuilder buffer = new StringBuilder( 16384 );

		for ( int i = 0; i < cases; ++i ) {
			StringTokenizer tokes = new StringTokenizer( reader.readln() );
			Time time = null;

			if ( tokes.countTokens() == 4 ) {
				time = new Time( tokes.nextToken(), tokes.nextToken() );
			} else if ( tokes.countTokens() == 3 ) {
				String moniker = tokes.nextToken();

				if ( "noon".equals( moniker ) ) {
					time = new Time( TimeManager.MH * 12 );
				} else {
					time = new Time( 0 );
				}
			}

			buffer.append( time.convert( tokes.nextToken(), tokes.nextToken() ) ).append( '\n' );
		}

		System.out.print( buffer );
	}

	private static class Time {
		private static TimeManager manager = new TimeManager();
		private int mins;

		public Time( int mins ) {
			this.mins = mins;
		}

		public Time( String time, String ampm ) {
			String[] timeChunks = time.split( ":" );
			int h = Integer.parseInt( timeChunks[0] );

			if ( timeChunks.length >= 1 ) {
				mins = h * 60;
			}

			if ( timeChunks.length >= 2 ) {
				mins += Integer.parseInt( timeChunks[1] );
			}

			if ( "p.m.".equals( ampm ) && h != 12 ) {
				mins += TimeManager.NOON;
			}

			if ( "a.m.".equals( ampm ) && h == 12 ) {
				mins -= TimeManager.NOON;
			}
		}

		public String convert( String from, String to ) {
			int off = manager.zoneToOffset.get( from );
			mins += off * -1;
			adjustMins();

			int toOff = manager.zoneToOffset.get( to );
			mins += toOff;
			adjustMins();

			if ( mins == 0 ) {
				return "midnight";
			}

			if ( mins == TimeManager.NOON ) {
				return "noon";
			}

			String ampm = "a.m.";
			if ( mins > TimeManager.NOON ) {
				ampm = "p.m.";
				mins -= TimeManager.NOON;
			}

			int h = mins / 60;
			int m = mins % 60;

			return String.format( "%d:%02d %s", h == 0 ? 12 : h, m, ampm );
		}

		private void adjustMins() {
			if ( mins >= TimeManager.MD ) {
				mins -= TimeManager.MD;
			}

			if ( mins < 0 ) {
				mins += TimeManager.MD;
			}
		}

	}

	private static class TimeManager {
		protected static final int MH = 60;
		protected static final int MD = 60 * 24;
		private static final int HALF = 30;
		private static final int NOON = 12 * 60;

		private Map<String, Integer> zoneToOffset = new HashMap<String, Integer>();

		public TimeManager() {
			init();
		}

		private void init() {
			zoneToOffset.put( "UTC", 0 );
			zoneToOffset.put( "GMT", 0 );
			zoneToOffset.put( "BST", MH * 1 );
			zoneToOffset.put( "IST", MH * 1 );

			zoneToOffset.put( "WET", 0 );
			zoneToOffset.put( "WEST", MH * 1 );
			zoneToOffset.put( "CET", MH * 1 );
			zoneToOffset.put( "CEST", MH * 2 );
			zoneToOffset.put( "EET", MH * 2 );

			zoneToOffset.put( "EEST", MH * 3 );
			zoneToOffset.put( "MSK", MH * 3 );
			zoneToOffset.put( "MSD", MH * 4 );
			zoneToOffset.put( "AST", MH * -4 );
			zoneToOffset.put( "ADT", MH * -3 );

			zoneToOffset.put( "NST", MH * -3 - HALF );
			zoneToOffset.put( "NDT", MH * -2 - HALF );
			zoneToOffset.put( "EST", MH * -5 );
			zoneToOffset.put( "EDT", MH * -4 );
			zoneToOffset.put( "CST", MH * -6 );

			zoneToOffset.put( "CDT", MH * -5 );
			zoneToOffset.put( "MST", MH * -7 );
			zoneToOffset.put( "MDT", MH * -6 );
			zoneToOffset.put( "PST", MH * -8 );
			zoneToOffset.put( "PDT", MH * -7 );

			zoneToOffset.put( "HST", MH * -10 );
			zoneToOffset.put( "AKST", MH * -9 );
			zoneToOffset.put( "AKDT", MH * -8 );
			zoneToOffset.put( "AEST", MH * 10 );
			zoneToOffset.put( "AEDT", MH * 11 );

			zoneToOffset.put( "ACST", MH * 9 + HALF );
			zoneToOffset.put( "ACDT", MH * 10 + HALF );
			zoneToOffset.put( "AWST", MH * 8 );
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
