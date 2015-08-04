package com.kempf.uva10249;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.Arrays;
import java.util.Comparator;
import java.util.StringTokenizer;

class Main {

	void solve() throws IOException {
		InputReader reader = new InputReader( System.in );
		while ( true ) {
			int numTeams = reader.nextInt();
			int numTables = reader.nextInt();

			if ( numTeams == 0 && numTables == 0 ) {
				break;
			}

			Team[] teams = new Team[ numTeams ];
			for ( int i = 0; i < numTeams; ++i ) {
				teams[i] = new Team( reader.nextInt(), i + 1 );
			}

			Table[] tables = new Table[ numTables ];
			for ( int i = 0; i < numTables; ++i ) {
				tables[i] = new Table( reader.nextInt(), i + 1 );
			}

			solve( teams, tables );
		}
	}

	private void solve( Team[] teams, Table[] tables ) {
		Arrays.sort( tables );

		for ( Table table : tables ) {
			Arrays.sort( teams );
			for ( int i = 0; i < teams.length && !table.full(); ++i ) {
				if ( !teams[i].allSeated() ) {
					table.seat();
					teams[i].seat( table.idx );
				}
			}
		}

		if ( allSeated( teams ) ) {
			System.out.println( 1 );
			Arrays.sort( teams, new TeamIdxComparator() );

			for ( Team team : teams ) {
				System.out.println( team.appendOrder() );
			}
		} else {
			System.out.println( 0 );
		}
	}

	private boolean allSeated( Team[] teams ) {
		for ( Team team : teams ) {
			if ( !team.allSeated() ) {
				return false;
			}
		}

		return true;
	}

	private static class TeamIdxComparator implements Comparator<Team> {

		@Override
		public int compare( Team o1, Team o2 ) {
			return o1.idx - o2.idx;
		}

	}

	private static class Team implements Comparable<Team> {
		private int unseated;
		private int idx;
		private int[] tables;
		private int tidx;

		public Team( int unseated, int idx ) {
			this.unseated = unseated;
			this.idx = idx;
			tables = new int[ unseated ];
		}

		public String appendOrder() {
			StringBuilder buffer = new StringBuilder( 128 );

			for ( int i = 0; i < tables.length; ++i ) {
				if ( i > 0 ) {
					buffer.append( ' ' );
				}

				buffer.append( tables[i] );
			}

			return buffer.toString();
		}

		public void seat( int table ) {
			--unseated;
			tables[tidx++] = table;
		}

		public boolean allSeated() {
			return unseated == 0;
		}

		@Override
		public int compareTo( Team o ) {
			return o.unseated - unseated;
		}

	}

	private static class Table implements Comparable<Table> {
		private int cap;
		private int idx;

		public Table( int cap, int idx ) {
			this.cap = cap;
			this.idx = idx;
		}

		public void seat() {
			--cap;
		}

		public boolean full() {
			return cap == 0;
		}

		@Override
		public int compareTo( Table o ) {
			return o.cap - cap;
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
