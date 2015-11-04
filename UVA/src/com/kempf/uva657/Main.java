package com.kempf.uva657;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Stack;
import java.util.StringTokenizer;

class Main {
	private StringBuilder buffer = new StringBuilder( 16384 );
	private boolean[][] seen;

	void solve() throws IOException {
		InputReader reader = new InputReader( System.in );
		int throwid = 1;
		List<Integer> throwVals = new ArrayList<Integer>();

		while ( true ) {
			int C = reader.nextInt();
			int R = reader.nextInt();

			if ( C == 0 && R == 0 ) {
				break;
			}

			seen = new boolean[ R ][ C ];
			throwVals.clear();
			buffer.append( "Throw " ).append( throwid++ ).append( '\n' );
			char[][] grid = new char[ R ][];
			for ( int r = 0; r < R; ++r ) {
				grid[r] = reader.next().toCharArray();
			}

			for ( int r = 0; r < R; ++r ) {
				for ( int c = 0; c < C; ++c ) {
					if ( !seen[r][c] && ( grid[r][c] == '*' || grid[r][c] == 'X' ) ) {
						throwVals.add( floodDie( grid, new Coord( r, c ), R, C ) );
					}
				}
			}

			Collections.sort( throwVals );
			for ( int i = 0, limit = throwVals.size(); i < limit; ++i ) {
				if ( i > 0 ) {
					buffer.append( ' ' );
				}

				buffer.append( throwVals.get( i ) );
			}

			buffer.append( "\n\n" );
		}

		System.out.print( buffer );
	}

	private int floodDie( char[][] grid, Coord start, int R, int C ) {
		Stack<Coord> flood = new Stack<Coord>();
		flood.push( start );
		int pips = 0;

		while ( !flood.isEmpty() ) {
			Coord next = flood.pop();

			if ( seen[next.r][next.c] ) {
				continue;
			}

			if ( grid[next.r][next.c] == '*' ) {
				seen[next.r][next.c] = true;
				flood.addAll( next.surrounds( R, C ) );
			} else if ( grid[next.r][next.c] == 'X' ) {
				++pips;
				flood.addAll( next.surrounds( R, C ) );
				floodPips( grid, next, R, C, flood );
			}
		}

		return pips;
	}

	private void floodPips( char[][] grid, Coord start, int R, int C, Stack<Coord> mainFlood ) {
		Stack<Coord> flood = new Stack<Coord>();
		flood.push( start );

		while ( !flood.isEmpty() ) {
			Coord next = flood.pop();
			if ( seen[next.r][next.c] ) {
				continue;
			}

			if ( grid[next.r][next.c] == 'X' ) {
				seen[next.r][next.c] = true;
				flood.addAll( next.surrounds( R, C ) );
			} else if ( grid[next.r][next.c] == '*' ) {
				mainFlood.add( next );
			}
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
