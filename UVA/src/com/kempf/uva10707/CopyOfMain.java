package com.kempf.uva10707;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import java.util.Stack;
import java.util.StringTokenizer;

class CopyOfMain {
	private StringBuilder buffer = new StringBuilder( 16384 );
	private boolean[][] seen;

	void solve() throws IOException {
		InputReader reader = new InputReader( System.in );
		int cases = reader.nextInt();

		for ( int i = 1; i <= cases; ++i ) {
			int R = reader.nextInt();
			int C = reader.nextInt();

			char[][] grid = new char[ R ][ C ];
			Set<Coord> coords = fill( grid, reader.readln() );
			debug( grid, R, C );
			List<Integer> nim1 = nimrod( coords, grid, R, C );

			grid = new char[ R ][ C ];
			coords = fill( grid, reader.readln() );
			System.out.println();
			debug( grid, R, C );
			List<Integer> nim2 = nimrod( coords, grid, R, C );

			if ( nim2.equals( nim1 ) ) {
				buffer.append( "YES\n" );
			} else {
				buffer.append( "NO\n" );
			}
		}

		System.out.print( buffer );
	}

	private void debug( char[][] grid, int R, int C ) {
		for ( int i = 0; i < R; ++i ) {
			for ( int j = 0; j < C; ++j ) {
				System.out.print( grid[i][j] == 0 ? '0' : '1' );
			}

			System.out.println();
		}
	}

	private Set<Coord> fill( char[][] grid, String coords ) {
		Set<Coord> cs = new HashSet<Coord>();
		String[] chunks = coords.split( " " );

		for ( int i = 0; i < chunks.length; i += 2 ) {
			Coord next = new Coord( Integer.parseInt( chunks[i] ), Integer.parseInt( chunks[i + 1] ) );
			grid[next.r][next.c] = '1';
			cs.add( next );
		}

		return cs;
	}

	private List<Integer> nimrod( Set<Coord> coords, char[][] grid, int R, int C ) {
		seen = new boolean[ R ][ C ];
		List<Integer> szs = new ArrayList<Integer>();

		for ( Coord coord : coords ) {
			if ( !seen[coord.r][coord.c] ) {
				szs.add( flood( grid, coord, R, C, Coord.SurroundType.HorizontalVertical ) );
			}
		}

		Collections.sort( szs );
		return szs;
	}

	private int flood( char[][] grid, Coord start, int R, int C, Coord.SurroundType type ) {
		Stack<Coord> flood = new Stack<Coord>();
		flood.push( start );
		char targ = grid[start.r][start.c];
		int sz = 0;

		while ( !flood.isEmpty() ) {
			Coord next = flood.pop();

			if ( seen[next.r][next.c] ) {
				continue;
			}

			if ( grid[next.r][next.c] == targ ) {
				seen[next.r][next.c] = true;
				++sz;
				flood.addAll( next.surrounds( R, C, type ) );
			}
		}

		return sz;
	}

	private static class Coord {
		public static enum SurroundType {
			HorizontalVertical,
			HorizontalVerticalDiagonal;
		}

		private static final int[] drhv = new int[] { -1, 0, 1, 0 };
		private static final int[] dchv = new int[] { 0, -1, 0, 1 };
		private static final int[] drhvd = new int[] { -1, -1, 0, 1, 1, 1, 0, -1 };
		private static final int[] dchvd = new int[] { 0, -1, -1, -1, 0, 1, 1, 1, };
		private int r;
		private int c;

		public Coord( int r, int c ) {
			this.r = r;
			this.c = c;
		}

		public List<Coord> surrounds( int R, int C, SurroundType type ) {
			int[] dr = drhv;
			int dc[] = dchv;

			if ( type == SurroundType.HorizontalVerticalDiagonal ) {
				dr = drhvd;
				dc = dchvd;
			}

			List<Coord> cs = new ArrayList<Coord>();
			for ( int i = 0; i < dr.length; ++i ) {
				int nr = r + dr[i];
				int nc = c + dc[i];

				if ( nr >= 0 && nr < R && nc >= 0 && nc < C ) {
					cs.add( new Coord( nr, nc ) );
				}
			}

			return cs;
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
		CopyOfMain solver = new CopyOfMain();

		try {
			solver.solve();
		} catch ( Throwable t ) {
			t.printStackTrace();
		}
	}

}
