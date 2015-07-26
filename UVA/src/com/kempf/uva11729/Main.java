package com.kempf.uva11729;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.StringTokenizer;

class Main {

	void solve() throws IOException {
		InputReader reader = new InputReader( System.in );
		int S;
		List<Soldier> soldiers = new ArrayList<Soldier>();
		int caseId = 1;

		while ( ( S = reader.nextInt() ) != 0 ) {
			soldiers.clear();

			for ( int i = 0; i < S; ++i ) {
				soldiers.add( new Soldier( reader.nextInt(), reader.nextInt() ) );
			}

			Collections.sort( soldiers );
			int time = 0;
			int end = 0;
			for ( int i = 0; i < S; ++i ) {
				Soldier soldier = soldiers.get( i );
				int curEnd = soldier.endTime( time );

				if ( curEnd > end ) {
					end = curEnd;
				}

				time += soldier.brief;
			}

			System.out.println( String.format( "Case %d: %d", caseId++, end ) );
		}
	}

	private static class Soldier implements Comparable<Soldier> {
		private int brief;
		private int time;

		public Soldier( int brief, int time ) {
			this.brief = brief;
			this.time = time;
		}

		@Override
		public int compareTo( Soldier o ) {
			return o.time - time;
		}

		public int endTime( int start ) {
			return start + brief + time;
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
