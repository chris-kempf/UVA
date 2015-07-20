package com.kempf.uva10010;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.ArrayList;
import java.util.List;
import java.util.StringTokenizer;

class Main {
	private static final int[] dr = new int[] { -1, 0, 1, 1, 1, 0, -1, -1 };
	private static final int[] dc = new int[] { -1, -1, -1, 0, 1, 1, 1, 0 };

	@SuppressWarnings({ "unchecked", "rawtypes" })
	void solve() throws IOException {
		InputReader reader = new InputReader( System.in );
		int T = reader.nextInt();
		List[] coordsByStart = initList();
		StringBuilder buffer = new StringBuilder( 8192 );
		StringBuilder wordBuffer = new StringBuilder( 64 );

		for ( int i = 0; i < T; ++i ) {
			if ( i > 0 ) {
				buffer.append( '\n' );
			}

			clear( coordsByStart );
			int r = reader.nextInt();
			int c = reader.nextInt();

			char[][] grid = new char[ r ][];
			for ( int j = 0; j < r; ++j ) {
				grid[j] = reader.next().toLowerCase().toCharArray();

				for ( int k = 0; k < c; ++k ) {
					char next = grid[j][k];
					coordsByStart[next - 'a'].add( new Coord( j, k ) );
				}
			}

			int q = reader.nextInt();
			for ( int j = 0; j < q; ++j ) {
				String word = reader.next().toLowerCase();
				find( r, c, word, grid, coordsByStart[word.charAt( 0 ) - 'a'], wordBuffer ).appendToBuffer( buffer );
			}
		}

		System.out.print( buffer );
	}

	private Coord find( int r, int c, String word, char[][] grid, List<Coord> starts, StringBuilder wordBuffer ) {
		int len = word.length();

		for ( Coord start : starts ) {
			for ( int del = 0; del < dr.length; ++del ) {
				wordBuffer.setLength( 0 );

				for ( int i = 0; i < len; ++i ) {
					int nr = start.r + i * dr[del];
					int nc = start.c + i * dc[del];

					if ( nr >= 0 && nr < r && nc >= 0 && nc < c ) {
						wordBuffer.append( grid[nr][nc] );
					}
				}

				if ( word.equals( wordBuffer.toString() ) ) {
					return start;
				}
			}
		}

		return null;
	}

	@SuppressWarnings("rawtypes")
	private void clear( List[] list ) {
		for ( int i = 0; i < list.length; ++i ) {
			list[i].clear();
		}
	}

	@SuppressWarnings("rawtypes")
	private List[] initList() {
		List[] coordsByStart = new List[ 26 ];

		for ( int i = 0; i < coordsByStart.length; ++i ) {
			coordsByStart[i] = new ArrayList<Coord>();
		}

		return coordsByStart;
	}

	private static class Coord {
		private int r;
		private int c;

		public Coord( int r, int c ) {
			this.r = r;
			this.c = c;
		}

		public void appendToBuffer( StringBuilder buffer ) {
			buffer.append( r + 1 ).append( ' ' ).append( c + 1 ).append( '\n' );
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
		Main solver = new Main();

		try {
			solver.solve();
		} catch ( Throwable t ) {
			t.printStackTrace();
		}
	}

}
