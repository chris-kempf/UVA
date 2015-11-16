package com.kempf.uva1193;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.StringTokenizer;

class Main {
	private static double EPS = 1e-9;
	private StringBuilder buffer = new StringBuilder( 16384 );

	void solve() throws IOException {
		InputReader reader = new InputReader( System.in );
		int caseid = 1;

		while ( true ) {
			int islands = reader.nextInt();
			int d = reader.nextInt();

			if ( islands == 0 && d == 0 ) {
				break;
			}

			List<Island> islandList = new ArrayList<Island>();
			for ( int i = 0; i < islands; ++i ) {
				islandList.add( new Island( reader.nextDouble(), reader.nextDouble() ) );
			}

			Collections.sort( islandList );
			buffer.append( "Case " ).append( caseid++ ).append( ": " );
			installRadar( islandList, d );
		}

		System.out.print( buffer );
	}

	private void installRadar( List<Island> islands, double d ) {
		double stationx = -1e60;
		int stationCount = 0;
		double rsq = d * d;

		for ( Island island : islands ) {
			if ( !stationCovers( stationx, island, d ) ) {
				if ( island.y > d ) {
					buffer.append( -1 ).append( '\n' );
					return;
				} else {
					stationx = island.x + Math.sqrt( rsq - island.y * island.y );
					++stationCount;
				}
			}
		}

		buffer.append( stationCount ).append( '\n' );
	}

	private boolean stationCovers( double station, Island island, double d ) {
		double dist = Math.sqrt( ( station - island.x ) * ( station - island.x ) + island.y * island.y );
		return dist < d || eq( dist, d, EPS );
	}

	public static boolean eq( double x1, double x2, double EPS ) {
		return Math.abs( x1 - x2 ) < EPS;
	}

	private static class Island implements Comparable<Island> {
		private double x;
		private double y;

		public Island( double x, double y ) {
			this.x = x;
			this.y = y;
		}

		@Override
		public int compareTo( Island o ) {
			return Double.compare( x, o.x );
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
