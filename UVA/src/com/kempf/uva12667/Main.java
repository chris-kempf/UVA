package com.kempf.uva12667;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.StringTokenizer;

class Main {
	private StringBuilder buffer = new StringBuilder( 16384 );

	void solve() throws IOException {
		InputReader reader = new InputReader( System.in );
		int probs = reader.nextInt();
		int teams = reader.nextInt();
		int subs = reader.nextInt();

		List<Sub> ss = new ArrayList<Sub>();
		for ( int s = 0; s < subs; ++s ) {
			int time = reader.nextInt();
			int team = reader.nextInt();
			char prob = reader.next().charAt( 0 );
			boolean yes = reader.next().equalsIgnoreCase( "Yes" );

			if ( yes ) {
				ss.add( new Sub( prob, team, time, s ) );
			}
		}

		Collections.sort( ss );
		List<Integer>[] solved = new List[ probs ];
		for ( int p = 0; p < probs; ++p ) {
			solved[p] = new ArrayList<Integer>();
		}
		int[] times = new int[ probs ];

		for ( Sub s : ss ) {
			int pidx = s.problem - 'A';
			if ( !solved[pidx].contains( s.team ) ) {
				solved[pidx].add( s.team );
				times[pidx] = s.time;
			}
		}

		for ( int p = 0; p < probs; ++p ) {
			char prob = (char) ( 'A' + p );
			buffer.append( prob ).append( ' ' );

			if ( solved[p].isEmpty() ) {
				buffer.append( "- -" );
			} else {
				buffer.append( times[p] ).append( ' ' ).append( solved[p].get( solved[p].size() - 1 ) );
			}
			
			buffer.append( '\n' );
		}
		
		System.out.print( buffer );
	}

	private static class Sub implements Comparable<Sub> {
		private char problem;
		private int team;
		private int time;
		private int id;

		public Sub( char problem, int team, int time, int id ) {
			this.problem = problem;
			this.team = team;
			this.time = time;
			this.id = id;
		}

		@Override
		public int compareTo( Sub o ) {
			int d = time - o.time;

			if ( d != 0 ) {
				return d;
			}

			return id - o.id;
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
