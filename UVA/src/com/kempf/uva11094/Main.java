package com.kempf.uva11094;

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

	void solve() throws IOException {
		InputReader reader = new InputReader( System.in );

		while ( true ) {
			int M = reader.nextInt();

			if ( M == -1 ) {
				break;
			}

			int N = reader.nextInt();
			char[][] grid = new char[ M ][];
			for ( int r = 0; r < M; ++r ) {
				grid[r] = reader.next().toCharArray();
			}

			int x = reader.nextInt();
			int y = reader.nextInt();

			int cont = 0;
			for ( int r = 0; r < M; ++r ) {
				for ( int c = 0; c < N; ++c ) {
					if ( grid[r][c] == 'l' ) {
						int sz = flood( grid, new Coord( r, c ), M, N, x, y );

						if ( sz > cont ) {
							cont = sz;
						}
					}
				}
			}

			buffer.append( cont ).append( '\n' );
		}

		System.out.print( buffer );
	}

	private int flood( char[][] grid, Coord start, int R, int C, int x, int y ) {
		Stack<Coord> flood = new Stack<Coord>();
		flood.push( start );
		int sz = 0;
		boolean kingsCont = false;

		while ( !flood.isEmpty() ) {
			Coord next = flood.pop();

			if ( grid[next.r][next.c] == 'l' ) {
				grid[next.r][next.c] = '.';
				++sz;
				flood.addAll( next.surrounds( R, C ) );

				if ( next.r == x && next.c == y ) {
					kingsCont = true;
				}
			}
		}

		if ( kingsCont ) {
			return 0;
		}

		return sz;
	}

	private static class Coord {
		private static int[] dr = new int[] { -1, 0, 1, 0 };
		private static int[] dc = new int[] { 0, -1, 0, 1 };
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
				} else if ( nr == -1 && nc >= 0 && nc < C ) {
					cs.add( new Coord( R - 1, nc ) );
				} else if ( nr == R && nc >= 0 && nc < C ) {
					cs.add( new Coord( 0, nc ) );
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
