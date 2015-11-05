package com.kempf.uva1103;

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
		int caseid = 1;
		List<Character> glyphs = new ArrayList<Character>();

		while ( true ) {
			int R = reader.nextInt();
			int C = reader.nextInt();

			if ( C == 0 && R == 0 ) {
				break;
			}

			C *= 4;
			seen = new boolean[ R ][ C ];
			glyphs.clear();
			buffer.append( "Case " ).append( caseid++ ).append( ": " );
			byte[][] grid = new byte[ R ][];
			for ( int r = 0; r < R; ++r ) {
				grid[r] = expand( reader.next() );
			}

			//			debug( grid );
			floodBorder( grid, R, C );

			for ( int r = 0; r < R; ++r ) {
				for ( int c = 0; c < C; ++c ) {
					if ( !seen[r][c] && grid[r][c] == 1 ) {
						int holes = floodGlyph( grid, new Coord( r, c ), R, C );

						switch ( holes ) {
							case 0 :
								glyphs.add( 'W' );
								break;
							case 1 :
								glyphs.add( 'A' );
								break;
							case 2 :
								glyphs.add( 'K' );
								break;
							case 3 :
								glyphs.add( 'J' );
								break;
							case 4 :
								glyphs.add( 'S' );
								break;
							case 5 :
								glyphs.add( 'D' );
								break;
						}
					}
				}
			}

			Collections.sort( glyphs );
			for ( int i = 0, limit = glyphs.size(); i < limit; ++i ) {
				buffer.append( glyphs.get( i ) );
			}

			buffer.append( "\n" );
		}

		System.out.print( buffer );
	}

	private void debug( byte[][] grid ) {
		for ( int r = 0; r < grid.length; ++r ) {
			for ( int c = 0; c < grid[0].length; ++c ) {
				System.out.print( grid[r][c] );
			}

			System.out.println();
		}
	}

	private void floodBorder( byte[][] grid, int R, int C ) {
		Stack<Coord> flood = new Stack<Coord>();
		flood.addAll( borderStart( grid, R, C ) );

		while ( !flood.isEmpty() ) {
			Coord next = flood.pop();

			if ( seen[next.r][next.c] ) {
				continue;
			}

			if ( grid[next.r][next.c] == 0 ) {
				grid[next.r][next.c] = 2;
				seen[next.r][next.c] = true;
				flood.addAll( next.surrounds( R, C ) );
			}
		}
	}

	private List<Coord> borderStart( byte[][] grid, int R, int C ) {
		List<Coord> starts = new ArrayList<Coord>();

		for ( int c = 0; c < C; ++c ) {
			if ( grid[0][c] == 0 ) {
				starts.add( new Coord( 0, c ) );
			}

			if ( grid[R - 1][c] == 0 ) {
				starts.add( new Coord( R - 1, c ) );
			}
		}

		for ( int r = 0; r < R; ++r ) {
			if ( grid[r][0] == 0 ) {
				starts.add( new Coord( r, 0 ) );
			}

			if ( grid[r][C - 1] == 0 ) {
				starts.add( new Coord( r, C - 1 ) );
			}
		}

		return starts;
	}

	private byte[] expand( String row ) {
		int len = row.length();
		int bits = len * 4;
		byte[] bytes = new byte[ bits ];

		for ( int i = 0; i < len; ++i ) {
			char hex = row.charAt( i );
			int offset = i * 4;
			byte[] hexBytes = Hexy.getBits( hex );

			for ( int j = 0; j < 4; ++j ) {
				bytes[offset + j] = hexBytes[j];
			}
		}

		return bytes;
	}

	private int floodGlyph( byte[][] grid, Coord start, int R, int C ) {
		Stack<Coord> flood = new Stack<Coord>();
		flood.push( start );
		int holes = 0;

		while ( !flood.isEmpty() ) {
			Coord next = flood.pop();

			if ( seen[next.r][next.c] ) {
				continue;
			}

			if ( grid[next.r][next.c] == 1 ) {
				seen[next.r][next.c] = true;
				flood.addAll( next.surrounds( R, C ) );
			} else if ( grid[next.r][next.c] == 0 ) {
				++holes;
				flood.addAll( next.surrounds( R, C ) );
				floodHoles( grid, next, R, C, flood );
			}
		}

		return holes;
	}

	private void floodHoles( byte[][] grid, Coord start, int R, int C, Stack<Coord> mainFlood ) {
		Stack<Coord> flood = new Stack<Coord>();
		flood.push( start );

		while ( !flood.isEmpty() ) {
			Coord next = flood.pop();

			if ( seen[next.r][next.c] ) {
				continue;
			}

			if ( grid[next.r][next.c] == 0 ) {
				seen[next.r][next.c] = true;
				flood.addAll( next.surrounds( R, C ) );
			} else if ( grid[next.r][next.c] == 1 ) {
				mainFlood.add( next );
			}
		}
	}

	private static class Hexy {
		private static byte[][] bits;

		public static byte[] getBits( char hex ) {
			if ( bits == null ) {
				init();
			}

			if ( hex >= '0' && hex <= '9' ) {
				return bits[hex - '0'];
			}

			return bits[10 + hex - 'a'];
		}

		private static void init() {
			bits = new byte[ 16 ][ 4 ];

			for ( byte i = 0; i < 16; ++i ) {
				if ( ( i & 1 ) == 1 ) {
					bits[i][3] = 1;
				}

				if ( ( i & 2 ) == 2 ) {
					bits[i][2] = 1;
				}

				if ( ( i & 4 ) == 4 ) {
					bits[i][1] = 1;
				}

				if ( ( i & 8 ) == 8 ) {
					bits[i][0] = 1;
				}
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
