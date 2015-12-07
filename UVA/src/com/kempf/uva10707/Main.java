package com.kempf.uva10707;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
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

			char[][] grid = new char[ R ][ C ];
			Set<Coord> coords = loadCoords( grid, reader.readln() );
			List<Component> nim1 = loadComponents( coords, grid, R, C );

			grid = new char[ R ][ C ];
			coords = loadCoords( grid, reader.readln() );
			List<Component> nim2 = loadComponents( coords, grid, R, C );

			if ( sameGame( nim1, nim2 ) ) {
				buffer.append( "YES\n" );
			} else {
				buffer.append( "NO\n" );
			}
		}

		System.out.print( buffer );
	}

	private boolean sameGame( List<Component> nim1, List<Component> nim2 ) {
		if ( nim1.size() != nim2.size() ) {
			return false;
		}

		int sz = nim1.size();
		boolean[] same = new boolean[ sz ];

		for ( int i = 0; i < sz; ++i ) {
			boolean matched = false;
			Component ic = nim1.get( i );

			for ( int j = 0; j < sz && !matched; ++j ) {
				if ( !same[j] ) {
					if ( matched( ic, nim2.get( j ) ) ) {
						matched = true;
						same[j] = true;
						break;
					}
				}
			}

			if ( !matched ) {
				return false;
			}
		}

		return true;
	}

	private boolean matched( Component a, Component b ) {
		if ( !a.sameSize( b ) ) {
			return false;
		}

		char[][] acan = a.canonical();
		boolean matched = match( acan, b.canonical() );

		if ( matched ) {
			return matched;
		}

		return match( acan, b.canonicalFlipped() );
	}

	private boolean match( char[][] acan, char[][] bcan ) {
		for ( int i = 0; i < 4; ++i ) {
			if ( eq( acan, bcan ) ) {
				return true;
			}

			bcan = rotate90( bcan );
		}

		return false;
	}

	private Set<Coord> loadCoords( char[][] grid, String coords ) {
		Set<Coord> cs = new HashSet<Coord>();
		String[] chunks = coords.split( " " );

		for ( int i = 0; i < chunks.length; i += 2 ) {
			Coord next = new Coord( Integer.parseInt( chunks[i] ), Integer.parseInt( chunks[i + 1] ) );
			grid[next.r][next.c] = '1';
			cs.add( next );
		}

		return cs;
	}

	private boolean eq( char[][] a, char[][] b ) {
		for ( int r = 0; r < a.length; ++r ) {
			for ( int c = 0; c < a.length; ++c ) {
				if ( a[r][c] != b[r][c] ) {
					return false;
				}
			}
		}

		return true;
	}

	protected char[][] rotate90( char[][] chars ) {
		int size = chars.length;
		char[][] rot = new char[ size ][ size ];
		int curCol = size - 1;

		for ( int r = 0; r < size; ++r ) {
			for ( int c = 0; c < size; ++c ) {
				rot[c][curCol] = chars[r][c];
			}

			--curCol;
		}

		return rot;
	}

	private List<Component> loadComponents( Set<Coord> coords, char[][] grid, int R, int C ) {
		seen = new boolean[ R ][ C ];
		List<Component> szs = new ArrayList<Component>();

		for ( Coord coord : coords ) {
			if ( !seen[coord.r][coord.c] ) {
				szs.add( flood( grid, coord, R, C, Coord.SurroundType.HorizontalVertical ) );
			}
		}

		return szs;
	}

	private Component flood( char[][] grid, Coord start, int R, int C, Coord.SurroundType type ) {
		Stack<Coord> flood = new Stack<Coord>();
		flood.push( start );
		Component component = new Component();
		char targ = grid[start.r][start.c];

		while ( !flood.isEmpty() ) {
			Coord next = flood.pop();

			if ( seen[next.r][next.c] ) {
				continue;
			}

			if ( grid[next.r][next.c] == targ ) {
				component.add( next );
				seen[next.r][next.c] = true;
				flood.addAll( next.surrounds( R, C, type ) );
			}
		}

		component.calcCanonicals();
		return component;
	}

	private static class Component {
		private Set<Coord> coords = new HashSet<Coord>();
		private int upperLeftR = Integer.MAX_VALUE;
		private int upperLeftC = Integer.MAX_VALUE;
		private int lowerRightR = Integer.MIN_VALUE;
		private int lowerRightC = Integer.MIN_VALUE;
		private Set<Coord> canonical = new HashSet<Coord>();
		private int dim;

		public void add( Coord coord ) {
			coords.add( coord );
		}

		public char[][] canonicalFlipped() {
			calcCanonicals();

			char[][] can = canonical();
			int lr = can.length - 1;
			for ( int r = 0; r < can.length / 2; ++r ) {
				char[] row = can[r];
				char[] copy = new char[ row.length ];
				System.arraycopy( row, 0, copy, 0, row.length );

				System.arraycopy( can[lr], 0, row, 0, row.length );
				System.arraycopy( copy, 0, can[lr], 0, row.length );
			}

			return can;
		}

		public boolean sameSize( Component other ) {
			calcCanonicals();
			return dim == other.dim;
		}

		public char[][] canonical() {
			return canonicalGrid( canonical );
		}

		public void calcCanonicals() {
			if ( upperLeftR != Integer.MAX_VALUE ) {
				return;
			}

			for ( Coord coord : coords ) {
				if ( coord.r < upperLeftR ) {
					upperLeftR = coord.r;
				}

				if ( coord.c < upperLeftC ) {
					upperLeftC = coord.c;
				}

				if ( coord.r > lowerRightR ) {
					lowerRightR = coord.r;
				}

				if ( coord.c > lowerRightC ) {
					lowerRightC = coord.c;
				}
			}

			int r = lowerRightR - upperLeftR + 1;
			int c = lowerRightC - upperLeftC + 1;
			dim = Math.max( r, c );

			calcCanonicalCoords();
		}

		private void calcCanonicalCoords() {
			for ( Coord coord : coords ) {
				int nr = coord.r - upperLeftR;
				int nc = coord.c - upperLeftC;

				canonical.add( new Coord( nr, nc ) );
			}
		}

		private char[][] canonicalGrid( Set<Coord> coords ) {
			char[][] grid = new char[ dim ][ dim ];

			for ( Coord coord : coords ) {
				grid[coord.r][coord.c] = '1';
			}

			return grid;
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
