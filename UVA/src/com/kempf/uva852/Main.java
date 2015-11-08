package com.kempf.uva852;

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
	private static final int R = 9;
	private static final int C = 9;
	private static final Coord.SurroundType TYPE = Coord.SurroundType.HorizontalVertical;

	private StringBuilder buffer = new StringBuilder( 16384 );
	private boolean[][] seen;
	private char[][] grid;

	void solve() throws IOException {
		InputReader reader = new InputReader( System.in );
		int cases = reader.nextInt();

		for ( int i = 0; i < cases; ++i ) {
			grid = new char[ R ][];

			for ( int r = 0; r < R; ++r ) {
				grid[r] = reader.next().toCharArray();
			}

			go();
		}

		System.out.print( buffer );
	}

	private void go() {
		fillSegments( floodByColor() );

		int white = 0;
		int black = 0;

		for ( int r = 0; r < R; ++r ) {
			for ( int c = 0; c < C; ++c ) {
				if ( grid[r][c] == 'X' ) {
					++black;
				} else if ( grid[r][c] == 'O' ) {
					++white;
				}
			}
		}

		buffer.append( "Black " ).append( black ).append( " White " ).append( white ).append( '\n' );
	}

	private void debug() {
		for ( int r = 0; r < R; ++r ) {
			for ( int c = 0; c < C; ++c ) {
				System.out.print( grid[r][c] );
			}

			System.out.println();
		}
	}

	private void fillSegments( List<EnclosedSegment> segs ) {
		seen = new boolean[ R ][ C ];
		for ( EnclosedSegment seg : segs ) {
			flood( seg.coord, seg.color.fillColor );
		}
	}

	private List<EnclosedSegment> floodByColor() {
		seen = new boolean[ R ][ C ];
		List<EnclosedSegment> segs = new ArrayList<EnclosedSegment>();

		for ( int r = 0; r < R; ++r ) {
			for ( int c = 0; c < C; ++c ) {
				if ( !seen[r][c] && grid[r][c] == '.' ) {
					Coord coord = new Coord( r, c );
					segs.add( new EnclosedSegment( coord, checkEmptyBlock( coord ) ) );
				}
			}
		}

		return segs;
	}

	private FloodedSpots checkEmptyBlock( Coord start ) {
		Set<Coord> visitedColored = new HashSet<Coord>();
		Stack<Coord> flood = new Stack<Coord>();
		flood.push( start );
		char targ = 0;
		boolean enclosed = true;

		while ( !flood.isEmpty() ) {
			Coord next = flood.pop();

			if ( seen[next.r][next.c] || visitedColored.contains( next ) ) {
				continue;
			}

			if ( grid[next.r][next.c] == '.' ) {
				seen[next.r][next.c] = true;
				flood.addAll( next.surrounds( R, C, TYPE ) );
			} else {
				visitedColored.add( next );

				if ( targ == 0 ) {
					targ = grid[next.r][next.c];
				} else if ( targ != grid[next.r][next.c] ) {
					enclosed = false;
				}
			}
		}

		if ( targ == 0 ) {
			return FloodedSpots.Mulatto;
		}

		if ( enclosed ) {
			if ( targ == 'X' ) {
				return FloodedSpots.Black;
			} else {
				return FloodedSpots.White;
			}
		}

		return FloodedSpots.Mulatto;
	}

	private void flood( Coord start, char color ) {
		Stack<Coord> flood = new Stack<Coord>();
		flood.push( start );

		while ( !flood.isEmpty() ) {
			Coord next = flood.pop();

			if ( seen[next.r][next.c] ) {
				continue;
			}

			if ( grid[next.r][next.c] == '.' ) {
				grid[next.r][next.c] = color;
				seen[next.r][next.c] = true;
				flood.addAll( next.surrounds( R, C, TYPE ) );
			}
		}
	}

	private static class EnclosedSegment {
		private Coord coord;
		private FloodedSpots color;

		public EnclosedSegment( Coord coord, FloodedSpots color ) {
			this.coord = coord;
			this.color = color;
		}

	}

	private static enum FloodedSpots {
		White(
				'O' ),
		Black(
				'X' ),
		Mulatto(
				'.' );

		private char fillColor;

		private FloodedSpots( char fillColor ) {
			this.fillColor = fillColor;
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
