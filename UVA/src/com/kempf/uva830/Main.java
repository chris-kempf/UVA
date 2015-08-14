package com.kempf.uva830;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.Collection;
import java.util.HashSet;
import java.util.LinkedList;
import java.util.Queue;
import java.util.Set;
import java.util.StringTokenizer;

class Main {
	private static final char EMPTY = '.';

	void solve() throws IOException {
		InputReader reader = new InputReader( System.in );
		int cases = reader.nextInt();
		StringBuilder buffer = new StringBuilder( 8096 );

		for ( int i = 0; i < cases; ++i ) {
			if ( i > 0 ) {
				buffer.append( '\n' );
			}

			int r = reader.nextInt();
			int c = reader.nextInt();
			char[][] grid = new char[ r ][];

			for ( int j = 0; j < r; ++j ) {
				grid[j] = reader.next().toCharArray();
			}

			classify( r, c, grid, buffer );
		}

		System.out.print( buffer );
	}

	private void classify( int rows, int cols, char[][] grid, StringBuilder buffer ) {
		boolean[][] visited = new boolean[ rows ][ cols ];
		Set<Coord> body = new HashSet<Coord>();
		int[] counts = new int[ SeaAnimalType.values().length ];

		for ( int sr = 0; sr < rows; ++sr ) {
			for ( int sc = 0; sc < cols; ++sc ) {
				if ( grid[sr][sc] != EMPTY && !visited[sr][sc] ) {
					body.clear();
					flood( grid, sr, sc, rows, cols, grid[sr][sc], visited, body );
					++counts[classify( body ).ordinal()];
				}
			}
		}

		for ( int i = 0; i < counts.length; ++i ) {
			if ( i > 0 ) {
				buffer.append( ' ' );
			}

			buffer.append( counts[i] );
		}

		buffer.append( '\n' );
	}

	private void flood( char[][] grid, int sr, int sc, int rows, int cols, char targ, boolean[][] visited, Set<Coord> body ) {
		Coord start = new Coord( sr, sc );
		Queue<Coord> bfs = new LinkedList<Coord>();
		bfs.add( start );
		body.add( start );

		while ( !bfs.isEmpty() ) {
			Coord next = bfs.remove();

			if ( !visited[next.r][next.c] && grid[next.r][next.c] == targ ) {
				body.add( next );
				next.neighboring( rows, cols, bfs );
				visited[next.r][next.c] = true;
			}
		}
	}

	public SeaAnimalType classify( Set<Coord> body ) {
		int ulr = Integer.MAX_VALUE;
		int ulc = Integer.MAX_VALUE;
		int lrr = Integer.MIN_VALUE;
		int lrc = Integer.MIN_VALUE;

		for ( Coord coord : body ) {
			if ( coord.r > lrr ) {
				lrr = coord.r;
			}

			if ( coord.r < ulr ) {
				ulr = coord.r;
			}

			if ( coord.c > lrc ) {
				lrc = coord.c;
			}

			if ( coord.c < ulc ) {
				ulc = coord.c;
			}
		}

		int len = lrc - ulc + 1;
		int width = lrr - ulr + 1;

		if ( width > len ) {
			int temp = width;
			width = len;
			len = temp;
		}

		if ( width == 1 && len == 1 ) {
			return SeaAnimalType.Sardine;
		}

		int area = width * len;
		if ( area != body.size() ) {
			return SeaAnimalType.Shark;
		}

		if ( width == 1 && len == 2 ) {
			return SeaAnimalType.Mackeral;
		}

		if ( width == 1 ) {
			return SeaAnimalType.Salmon;
		}

		if ( width == len ) {
			return SeaAnimalType.Turtle;
		}

		if ( width == 2 ) {
			return SeaAnimalType.Grouper;
		}

		if ( width == 3 ) {
			return SeaAnimalType.Dolphin;
		}

		return SeaAnimalType.Whale;
	}

	private static enum SeaAnimalType {
		Sardine,
		Mackeral,
		Salmon,
		Grouper,
		Turtle,
		Dolphin,
		Whale,
		Shark;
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

		public void neighboring( int rows, int cols, Collection<Coord> neighbors ) {
			for ( int didx = 0; didx < dr.length; ++didx ) {
				int nr = r + dr[didx];
				int nc = c + dc[didx];

				if ( nr >= 0 && nr < rows && nc >= 0 && nc < cols ) {
					neighbors.add( new Coord( nr, nc ) );
				}
			}
		}

		@Override
		public int hashCode() {
			final int prime = 31;
			int result = 1;
			result = prime * result + c;
			result = prime * result + r;
			return result;
		}

		@Override
		public boolean equals( Object obj ) {
			if ( this == obj )
				return true;
			if ( obj == null )
				return false;
			if ( getClass() != obj.getClass() )
				return false;
			Coord other = (Coord) obj;
			if ( c != other.c )
				return false;
			if ( r != other.r )
				return false;
			return true;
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
