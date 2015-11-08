package com.kempf.uva776;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.ArrayList;
import java.util.List;
import java.util.Stack;
import java.util.StringTokenizer;

class Main {
	private static String[] spaces = new String[] { "", " ", "  ", "   ", "    ", "     ", "      ", "       " };

	private StringBuilder buffer = new StringBuilder( 16384 );
	private boolean[][] seen;
	private int[][] monkeys;

	void solve() throws IOException {
		InputReader reader = new InputReader( System.in );
		List<String> forrest = new ArrayList<String>();

		while ( true ) {
			String next = reader.readln();

			if ( next == null || "null".equals( next ) ) {
				monkeyize( forrest );
				break;
			} else {
				next = next.trim();

				if ( "%".equals( next ) ) {
					monkeyize( forrest );
					forrest.clear();
				} else {
					forrest.add( next );
				}
			}
		}

		System.out.print( buffer );
	}

	private void monkeyize( List<String> forrest ) {
		if ( !forrest.isEmpty() ) {
			assignMonkeys( trees( forrest ) );
		}
	}

	private char[][] trees( List<String> forrest ) {
		char[][] grid = new char[ forrest.size() ][];

		for ( int r = 0; r < grid.length; ++r ) {
			int idx = 0;
			String[] chunks = forrest.get( r ).split( " " );
			grid[r] = new char[ chunks.length ];

			for ( String c : chunks ) {
				grid[r][idx++] = c.charAt( 0 );
			}
		}

		return grid;
	}

	private void assignMonkeys( char[][] grid ) {
		int R = grid.length;
		int C = grid[0].length;
		seen = new boolean[ R ][ C ];
		monkeys = new int[ R ][ C ];
		int family = 1;

		for ( int r = 0; r < R; ++r ) {
			for ( int c = 0; c < C; ++c ) {
				if ( !seen[r][c] ) {
					assignMonkeyFamily( family++, grid, new Coord( r, c ), R, C, Coord.SurroundType.HorizontalVerticalDiagonal );
				}
			}
		}

		buildForrest();
	}

	private void buildForrest() {
		int[] ws = getRequiredColWidths();

		for ( int r = 0; r < monkeys.length; ++r ) {
			for ( int c = 0; c < monkeys[r].length; ++c ) {
				if ( c > 0 ) {
					buffer.append( ' ' );
				}

				append( ws[c], monkeys[r][c] );
			}

			buffer.append( '\n' );
		}

		buffer.append( "%\n" );
	}

	private void append( int fieldWidth, int num ) {
		String str = String.valueOf( num );
		int len = fieldWidth - str.length();
		buffer.append( spaces[len] ).append( str );
	}

	private int[] getRequiredColWidths() {
		int[] colWidths = new int[ monkeys[0].length ];

		for ( int c = 0; c < colWidths.length; ++c ) {
			for ( int r = 0; r < monkeys.length; ++r ) {
				int w = width( monkeys[r][c] );

				if ( w > colWidths[c] ) {
					colWidths[c] = w;
				}
			}
		}

		return colWidths;
	}

	private int width( int num ) {
		if ( num < 10 ) {
			return 1;
		} else if ( num < 100 ) {
			return 2;
		} else if ( num < 1000 ) {
			return 3;
		} else if ( num < 10000 ) {
			return 4;
		} else if ( num < 100000 ) {
			return 5;
		} else {
			return 6;
		}
	}

	private void assignMonkeyFamily( int family, char[][] grid, Coord start, int R, int C, Coord.SurroundType type ) {
		Stack<Coord> flood = new Stack<Coord>();
		flood.push( start );
		char targ = grid[start.r][start.c];

		while ( !flood.isEmpty() ) {
			Coord next = flood.pop();

			if ( seen[next.r][next.c] ) {
				continue;
			}

			if ( grid[next.r][next.c] == targ ) {
				seen[next.r][next.c] = true;
				monkeys[next.r][next.c] = family;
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
