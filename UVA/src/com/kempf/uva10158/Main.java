package com.kempf.uva10158;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.Arrays;
import java.util.HashSet;
import java.util.Set;
import java.util.StringTokenizer;

public class Main {

	void solve() throws IOException {
		FastIntInputReader reader = new FastIntInputReader( System.in );
		StringBuilder buffer = new StringBuilder( 8096 );
		int people = reader.nextInt();
		Negotiator negs = new SetNegotiator();

		while ( true ) {
			int c = reader.nextInt();
			int p = reader.nextInt();
			int q = reader.nextInt();

			if ( c == 0 && p == 0 && q == 0 ) {
				break;
			}

			int sf = 0;
			switch ( c ) {
				case 1 :
					sf = negs.setFriends( p, q );

					if ( sf == -1 ) {
						buffer.append( -1 ).append( '\n' );
					}

					break;
				case 2 :
					sf = negs.setEnemies( p, q );

					if ( sf == -1 ) {
						buffer.append( -1 ).append( '\n' );
					}

					break;
				case 3 :
					buffer.append( negs.areFriends( p, q ) ).append( '\n' );

					break;
				case 4 :
					buffer.append( negs.areEnemies( p, q ) ).append( '\n' );
			}
		}

		System.out.print( buffer );
	}

	private static class SetNegotiator implements Negotiator {
		private Set<Integer> friends = new HashSet<Integer>();
		private Set<Integer> enemies = new HashSet<Integer>();

		@Override
		public int setFriends( int x, int y ) {
			if ( enemies.contains( x ) && enemies.contains( y ) ) {
				return -1;
			}

			friends.add( x );
			friends.add( y );
			return 0;
		}

		@Override
		public int setEnemies( int x, int y ) {
			if ( friends.contains( x ) && friends.contains( y ) ) {
				return -1;
			}

			enemies.add( x );
			enemies.add( y );
			return 0;
		}

		@Override
		public int areFriends( int x, int y ) {
			// TODO Auto-generated method stub
			return 0;
		}

		@Override
		public int areEnemies( int x, int y ) {
			// TODO Auto-generated method stub
			return 0;
		}

	}

	private static class Person {
		private Set<Integer> friends = new HashSet<Integer>();
		private Set<Integer> enemies = new HashSet<Integer>();

	}

	private static interface Negotiator {

		public int setFriends( int x, int y );

		public int setEnemies( int x, int y );

		public int areFriends( int x, int y );

		public int areEnemies( int x, int y );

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
