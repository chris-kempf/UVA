package com.kempf.uva10961;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.StringTokenizer;

class CopyOfMain {

	void solve() throws IOException {
		InputReader reader = new InputReader( System.in );
		StringBuilder buffer = new StringBuilder( 16384 );
		int cases = reader.nextInt();

		for ( int i = 0; i < cases; ++i ) {
			Location gioStart = new Location( reader.nextInt(), reader.nextInt() );
			Location lepStart = new Location( reader.nextInt(), reader.nextInt() );

			Path lepPath = loadPath( lepStart, reader );
			Path other = loadPath( gioStart, reader );
		}
	}

	private Path loadPath( Location start, InputReader reader ) {
		int stops = reader.nextInt();
		Path path = new Path( start, stops );
		int time = 0;

		for ( int idx = 1; idx <= stops; ++idx ) {
			Location next = new Location( reader.nextInt(), reader.nextInt() );
			Location prev = path.locs[idx - 1];

			time += prev.distance( next );
			next.time = time;

			prev.bearing = Bearing.bearing( prev, next );
			path.locs[idx] = next;
		}

		return path;
	}

	protected static class Path {
		private Location[] locs;

		public Path( Location start, int numLocs ) {
			locs = new Location[ numLocs + 1 ];
			locs[0] = start;
		}

		public boolean collides( Path other ) {
			int time = 0;
			Bearing bearing = Bearing.None;

			for ( int i = 0; i < locs.length; ++i ) {

			}

			return false;
		}
	}

	protected static class Location {
		private int time;
		private int row;
		private int col;
		private Bearing bearing;

		public Location( int row, int col ) {
			this.row = row;
			this.col = col;
		}

		public int distance( Location other ) {
			if ( col - other.col == 0 ) {
				return Math.abs( row - other.row );
			} else {
				return Math.abs( col - other.col );
			}
		}

	}

	protected static enum Bearing {
		North,
		West,
		South,
		East,
		None;

		public static Bearing bearing( Location start, Location end ) {
			if ( start.row != end.row ) {
				if ( start.row - end.row < 0 ) {
					return Bearing.South;
				} else {
					return Bearing.North;
				}
			} else if ( start.col != end.col ) {
				if ( start.col - end.col < 0 ) {
					return Bearing.East;
				} else {
					return Bearing.West;
				}
			} else {
				return Bearing.None;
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
		CopyOfMain solver = new CopyOfMain();

		try {
			solver.solve();
		} catch ( Throwable t ) {
			t.printStackTrace();
		}
	}

}
