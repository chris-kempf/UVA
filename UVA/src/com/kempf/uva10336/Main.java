package com.kempf.uva10336;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Stack;
import java.util.StringTokenizer;

class Main {
	private StringBuilder buffer = new StringBuilder( 16384 );
	private boolean[][] seen;

	void solve() throws IOException {
		InputReader reader = new InputReader( System.in );
		int cases = reader.nextInt();

		for ( int i = 1; i <= cases; ++i ) {
			int R = reader.nextInt();
			int C = reader.nextInt();

			seen = new boolean[ R ][ C ];
			buffer.append( "World #" ).append( i ).append( '\n' );
			char[][] grid = new char[ R ][];
			for ( int r = 0; r < R; ++r ) {
				grid[r] = reader.next().toCharArray();
			}

			Map<Character, LanguageCount> count = new HashMap<Character, LanguageCount>();
			for ( int r = 0; r < R; ++r ) {
				for ( int c = 0; c < C; ++c ) {
					if ( !seen[r][c] ) {
						char lan = grid[r][c];
						LanguageCount lanCount = count.get( lan );

						if ( lanCount == null ) {
							lanCount = new LanguageCount( lan );
							count.put( lan, lanCount );
						}

						++lanCount.count;
						floodLanguage( grid, new Coord( r, c ), R, C );
					}
				}
			}

			List<LanguageCount> lcs = new ArrayList<LanguageCount>( count.values() );
			Collections.sort( lcs );
			for ( LanguageCount lc : lcs ) {
				buffer.append( lc.lan ).append( ": " ).append( lc.count ).append( '\n' );
			}
		}

		System.out.print( buffer );
	}

	private void floodLanguage( char[][] grid, Coord start, int R, int C ) {
		Stack<Coord> flood = new Stack<Coord>();
		flood.push( start );

		char language = grid[start.r][start.c];
		while ( !flood.isEmpty() ) {
			Coord next = flood.pop();

			if ( seen[next.r][next.c] ) {
				continue;
			}

			if ( grid[next.r][next.c] == language ) {
				seen[next.r][next.c] = true;
				flood.addAll( next.surrounds( R, C ) );
			}
		}
	}

	private static class LanguageCount implements Comparable<LanguageCount> {
		private char lan;
		private int count;

		public LanguageCount( char lan ) {
			this.lan = lan;
		}

		@Override
		public int compareTo( LanguageCount o ) {
			int dif = o.count - count;

			if ( dif != 0 ) {
				return dif;
			}

			return lan - o.lan;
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
