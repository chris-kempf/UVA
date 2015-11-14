package com.kempf.uva12321;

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
		FastIntInputReader reader = new FastIntInputReader( System.in );
		List<Station> stations = new ArrayList<Station>();

		while ( true ) {
			int road = reader.nextInt();
			int gas = reader.nextInt();

			if ( road == 0 && gas == 0 ) {
				break;
			}

			stations.clear();
			for ( int i = 0; i < gas; ++i ) {
				stations.add( new Station( reader.nextInt(), reader.nextInt() ) );
			}

			Collections.sort( stations );
			buffer.append( extraStations( stations, road ) ).append( '\n' );
		}

		System.out.print( buffer );
	}

	private int extraStations( List<Station> stations, int roadLen ) {
		int totalStations = stations.size();
		int x = 0;
		List<Station> kept = new ArrayList<Station>();
		int idx = 0;
		boolean advanced = true;

		while ( x < roadLen && advanced && idx < totalStations ) {
			advanced = false;
			int farthestEast = 0;

			for ( int i = idx; i < totalStations; ++i ) {
				Station next = stations.get( i );

				if ( next.leftx <= x && next.rightx > farthestEast ) {
					idx = i;
					farthestEast = next.rightx;
					advanced = true;
				}
			}

			if ( advanced ) {
				Station station = stations.get( idx );
				kept.add( station );
				x = farthestEast;
				++idx;
			}
		}

		if ( advanced && x >= roadLen ) {
			return totalStations - kept.size();
		}

		return -1;
	}

	private static class Station implements Comparable<Station> {
		public int leftx;
		private int rightx;

		public Station( int x, int radius ) {

			leftx = x - radius;
			rightx = x + radius;
		}

		@Override
		public int compareTo( Station o ) {
			return leftx - o.leftx;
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
