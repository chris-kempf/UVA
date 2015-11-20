package com.kempf.uva11831;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.StringTokenizer;

class Main {
	private StringBuilder buffer = new StringBuilder( 16384 );
	private char[][] grid;
	private Coord loc;
	private Dir heading;
	private int stickers;
	private int rows;
	private int cols;

	void solve() throws IOException {
		InputReader reader = new InputReader( System.in );

		while ( true ) {
			rows = reader.nextInt();
			cols = reader.nextInt();
			int ins = reader.nextInt();

			if ( rows == 0 && cols == 0 && ins == 0 ) {
				break;
			}

			stickers = 0;
			grid = new char[ rows ][];
			for ( int r = 0; r < rows; ++r ) {
				grid[r] = reader.next().toCharArray();

				for ( int c = 0; c < cols; ++c ) {
					if ( Character.isAlphabetic( grid[r][c] ) ) {
						loc = new Coord( r, c );
						heading = Dir.valueOf( String.valueOf( grid[r][c] ) );
					}
				}
			}

			collect( reader.readln() );
			buffer.append( stickers ).append( '\n' );
		}

		System.out.print( buffer );
	}

	private void collect( String moves ) {
		for ( int midx = 0, lim = moves.length(); midx < lim; ++midx ) {
			switch ( moves.charAt( midx ) ) {
				case 'F' :
					forward();
					break;
				case 'D' :
					heading = heading.turnRight();
					break;
				case 'E' :
					heading = heading.turnLeft();
					break;
			}
		}
	}

	private void forward() {
		Coord next = Dir.move( loc, heading );

		if ( onBoard( next ) && grid[next.r][next.c] != '#' ) {
			loc = next;

			if ( grid[next.r][next.c] == '*' ) {
				++stickers;
				grid[next.r][next.c] = '.';
			}
		}
	}

	private boolean onBoard( Coord coord ) {
		return coord.r >= 0 && coord.r < rows && coord.c >= 0 && coord.c < cols;
	}

	private static enum Dir {
		N(
				-1,
				0 ) {
			@Override
			public Dir turnLeft() {
				return O;
			}

			@Override
			public Dir turnRight() {
				return L;
			}
		},
		L(
				0,
				1 ) {
			@Override
			public Dir turnLeft() {
				return N;
			}

			@Override
			public Dir turnRight() {
				return S;
			}
		},
		S(
				1,
				0 ) {
			@Override
			public Dir turnLeft() {
				return L;
			}

			@Override
			public Dir turnRight() {
				return O;
			}
		},
		O(
				0,
				-1 ) {
			@Override
			public Dir turnLeft() {
				return S;
			}

			@Override
			public Dir turnRight() {
				return N;
			}
		};

		public abstract Dir turnLeft();

		public abstract Dir turnRight();

		public static Coord move( Coord start, Dir dir ) {
			return new Coord( start.r + dir.dr, start.c + dir.dc );
		}

		private int dr;
		private int dc;

		private Dir( int dr, int dc ) {
			this.dr = dr;
			this.dc = dc;
		}
	}

	private static class Coord {
		private int r;
		private int c;

		public Coord( int r, int c ) {
			this.r = r;
			this.c = c;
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
