package com.kempf.uva469;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.ArrayList;
import java.util.List;
import java.util.Stack;
import java.util.StringTokenizer;

public class Main {
	private StringBuilder buffer = new StringBuilder( 16384 );

	void solve() throws IOException {
		InputReader reader = new InputReader( System.in );
		int cases = reader.nextInt();
		reader.readln();
		List<String> wetlands = new ArrayList<String>();
		char[][] grid = null;

		for ( int i = 0; i < cases; ++i ) {
			if ( i > 0 ) {
				buffer.append( '\n' );
			}
			
			wetlands.clear();
			String next = null;

			while ( true ) {
				next = reader.readln();

				if ( Character.isDigit( next.charAt( 0 ) ) ) {
					grid = grid( wetlands );
					break;
				} else {
					wetlands.add( next );
				}
			}

			int R = grid.length;
			int C = grid[0].length;
			process( next, grid, R, C );

			while ( true ) {
				next = reader.readln();

				if ( next == null || next.isEmpty() ) {
					break;
				}

				process( next, grid, R, C );
			}
		}

		System.out.print( buffer );
	}

	private void process( String xy, char[][] grid, int R, int C ) {
		String[] coords = xy.split( " " );
		buffer.append( flood( grid, new Coord( Integer.parseInt( coords[0] ) - 1, Integer.parseInt( coords[1] ) - 1 ), R, C ) ).append( '\n' );
	}

	private char[][] grid( List<String> wetlands ) {
		char[][] grid = new char[ wetlands.size() ][];
		int idx = 0;

		for ( String row : wetlands ) {
			grid[idx++] = row.toCharArray();
		}

		return grid;
	}

	private int flood( char[][] grid, Coord start, int R, int C ) {
		boolean[][] seen = new boolean[ R ][ C ];
		Stack<Coord> flood = new Stack<Coord>();
		flood.push( start );
		int area = 0;

		while ( !flood.isEmpty() ) {
			Coord next = flood.pop();

			if ( grid[next.r][next.c] == 'W' && !seen[next.r][next.c] ) {
				seen[next.r][next.c] = true;
				++area;
				flood.addAll( next.surrounds( R, C ) );
			}
		}

		return area;
	}

	private static class Coord {
		private static final int[] dr = new int[] { -1, -1, 0, 1, 1, 1, 0, -1 };
		private static final int[] dc = new int[] { 0, -1, -1, -1, 0, 1, 1, 1 };
		private int r;
		private int c;

		public Coord( int r, int c ) {
			this.r = r;
			this.c = c;
		}

		public List<Coord> surrounds( int R, int C ) {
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
		Main solver = new Main();

		try {
			solver.solve();
		} catch ( Throwable t ) {
			t.printStackTrace();
		}
	}
}
