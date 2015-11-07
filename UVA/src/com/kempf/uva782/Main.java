package com.kempf.uva782;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.ArrayList;
import java.util.List;
import java.util.Stack;
import java.util.StringTokenizer;

class Main {
	private StringBuilder buffer = new StringBuilder( 16384 );
	private boolean[][] seen;
	private List<String> contour = new ArrayList<String>();
	private String demarcation;
	private int maxC;
	private char[][] copy;

	void solve() throws IOException {
		InputReader reader = new InputReader( System.in );
		int cases = reader.nextInt();

		for ( int i = 0; i < cases; ++i ) {
			contour.clear();

			while ( true ) {
				String next = reader.readln();

				if ( next == null || "null".equals( next ) ) {
					break;
				}

				if ( next.contains( "_" ) ) {
					++maxC;
					demarcation = next;
					contour( grid() );
					contour.clear();
					break;
				} else {
					contour.add( next );

					if ( next.length() > maxC ) {
						maxC = next.length();
					}
				}
			}
		}

		System.out.print( buffer );
	}

	private char[][] grid() {
		char[][] grid = new char[ contour.size() ][ maxC ];
		copy = new char[ grid.length ][ maxC ];

		for ( int r = 0; r < grid.length; ++r ) {
			String next = contour.get( r );

			for ( int c = 0, lim = next.length(); c < lim; ++c ) {
				grid[r][c] = next.charAt( c );
			}

			System.arraycopy( grid[r], 0, copy[r], 0, maxC );
		}

		return grid;
	}

	private void contour( char[][] grid ) {
		int R = grid.length;
		int C = maxC;
		seen = new boolean[ R ][ C ];

		for ( int r = 0; r < R; ++r ) {
			for ( int c = 0; c < C; ++c ) {
				if ( grid[r][c] == '*' ) {
					grid[r][c] = ' ';
					fill( grid, new Coord( r, c ), R, C, Coord.SurroundType.HorizontalVertical );
					contour( grid, new Coord( r, c ), R, C, Coord.SurroundType.HorizontalVertical );
					print( grid, R, C );
				}
			}
		}
	}

	private void print( char[][] grid, int R, int C ) {
		int[] highCs = highestVisibleCharCol( grid );

		for ( int r = 0; r < R; ++r ) {
			for ( int c = 0; c < C; ++c ) {
				if ( c > highCs[r] ) {
					break;
				}

				buffer.append( grid[r][c] );
			}
			
			buffer.append( '\n' );
		}

		buffer.append( demarcation ).append( '\n' );
	}

	private int[] highestVisibleCharCol( char[][] grid ) {
		int[] cols = new int[ grid.length ];

		for ( int r = 0; r < grid.length; ++r ) {
			int highC = -1;

			for ( int c = 0; c < maxC; ++c ) {
				if ( grid[r][c] != ' ' && grid[r][c] != 0 ) {
					highC = c;
				}
			}

			cols[r] = highC;
		}

		return cols;
	}

	private void contour( char[][] grid, Coord start, int R, int C, Coord.SurroundType type ) {
		Stack<Coord> flood = new Stack<Coord>();
		flood.push( start );
		seen = new boolean[ R ][ C ];

		while ( !flood.isEmpty() ) {
			Coord next = flood.pop();

			if ( seen[next.r][next.c] ) {
				continue;
			}

			if ( grid[next.r][next.c] == '#' ) {
				List<Coord> around = next.surrounds( R, C, type );
				boolean wipe = true;

				for ( Coord sur : around ) {
					if ( grid[sur.r][sur.c] != ' ' && grid[sur.r][sur.c] != '#' ) {
						wipe = false;
					}
				}

				if ( wipe ) {
					grid[next.r][next.c] = ' ';
				}

				seen[next.r][next.c] = true;
				flood.addAll( around );
			}
		}
	}

	private void fill( char[][] grid, Coord start, int R, int C, Coord.SurroundType type ) {
		Stack<Coord> flood = new Stack<Coord>();
		flood.push( start );

		while ( !flood.isEmpty() ) {
			Coord next = flood.pop();

			if ( seen[next.r][next.c] ) {
				continue;
			}

			if ( grid[next.r][next.c] == ' ' || grid[next.r][next.c] == 0 ) {
				grid[next.r][next.c] = '#';
				seen[next.r][next.c] = true;
				flood.addAll( next.surrounds( R, C, type ) );
			}
		}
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
		Main solver = new Main();

		try {
			solver.solve();
		} catch ( Throwable t ) {
			t.printStackTrace();
		}
	}

}
