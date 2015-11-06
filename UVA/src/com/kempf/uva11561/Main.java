package com.kempf.uva11561;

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

	void solve() throws IOException {
		InputReader reader = new InputReader( System.in );

		while ( true ) {
			int C = reader.nextInt();

			if ( C == -1 ) {
				break;
			}

			int R = reader.nextInt();
			seen = new boolean[ R ][ C ];
			char[][] grid = new char[ R ][];
			for ( int r = 0; r < R; ++r ) {
				grid[r] = reader.next().toCharArray();
			}

			for ( int r = 0; r < R; ++r ) {
				for ( int c = 0; c < C; ++c ) {
					if ( grid[r][c] == 'P' ) {
						buffer.append( mine( grid, new Coord( r, c ), R, C ) ).append( '\n' );
					}
				}
			}
		}

		System.out.print( buffer );
	}

	private int mine( char[][] grid, Coord start, int R, int C ) {
		Stack<Coord> flood = new Stack<Coord>();
		flood.push( start );
		int sz = 0;

		while ( !flood.isEmpty() ) {
			Coord next = flood.pop();

			if ( seen[next.r][next.c] ) {
				continue;
			}

			char targ = grid[next.r][next.c];
			if ( targ == '.' || targ == 'P' ) {
				seen[next.r][next.c] = true;
				generateMoves( grid, next, flood, R, C );
			} else if ( targ == 'G' ) {
				seen[next.r][next.c] = true;
				++sz;
				generateMoves( grid, next, flood, R, C );
			} else if ( targ == '#' || targ == 'T' ) {
				seen[next.r][next.c] = true;
			}
		}

		return sz;
	}

	private void generateMoves( char[][] grid, Coord cur, Stack<Coord> coords, int R, int C ) {
		List<Coord> surrounding = cur.surrounds( R, C );
		boolean safe = true;

		for ( Coord c : surrounding ) {
			if ( grid[c.r][c.c] == 'T' ) {
				safe = false;
				break;
			}
		}

		if ( safe ) {
			coords.addAll( surrounding );
		}
	}

	private static class Pothole implements Comparable<Pothole> {
		private char name;
		private int size;

		public Pothole( char name, int size ) {
			this.name = name;
			this.size = size;
		}

		@Override
		public int compareTo( Pothole o ) {
			int dif = o.size - size;

			if ( dif != 0 ) {
				return dif;
			}

			return name - o.name;
		}
	}

	private static class Coord {
		private static final int[] dr = new int[] { -1, 0, 1, 0 };
		private static final int[] dc = new int[] { 0, -1, 0, 1 };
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
