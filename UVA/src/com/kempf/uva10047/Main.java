package com.kempf.uva10047;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.Arrays;
import java.util.LinkedList;
import java.util.Queue;
import java.util.StringTokenizer;

class Main {
	private StringBuilder buffer = new StringBuilder( 16384 );
	private Coord start;
	private char[][] uni;
	private int rows;
	private int cols;

	void solve() throws IOException {
		InputReader reader = new InputReader( System.in );
		int serial = 1;

		while ( true ) {
			rows = reader.nextInt();
			cols = reader.nextInt();

			if ( rows == 0 && cols == 0 ) {
				break;
			}

			if ( serial > 1 ) {
				buffer.append( '\n' );
			}

			buffer.append( "Case #" ).append( serial++ ).append( '\n' );
			uni = new char[ rows ][];
			start = new Coord( -1, -1 );

			for ( int r = 0; r < rows; ++r ) {
				uni[r] = reader.readln().toCharArray();

				for ( int c = 0; c < cols; ++c ) {
					if ( uni[r][c] == 'S' ) {
						start = new Coord( r, c );
					}
				}
			}

			bfs();
		}

		System.out.print( buffer );
	}

	private void bfs() {
		Dir d = Dir.North;
		int[][][] times = new int[ rows ][ cols ][ 5 ];
		for ( int r = 0; r < rows; ++r ) {
			for ( int c = 0; c < cols; ++c ) {
				times[r][c][0] = Integer.MAX_VALUE;
			}
		}

		times[start.r][start.c][0] = 0;
		Queue<Move> moves = new LinkedList<Move>();
		moves.add( new Move( d, 0, start ) );
		Coord end = null;

		while ( !moves.isEmpty() ) {
			Move next = moves.remove();
			if ( uni[next.co.r][next.co.c] == 'T' ) {
				end = new Coord( next.co.r, next.co.c );
				break;
			}

			Dir left = Dir.turnLeft( next.d );
			if ( times[next.co.r][next.co.c][left.ordinal() + 1] == 0 ) {
				++times[next.co.r][next.co.c][left.ordinal() + 1];
				moves.add( new Move( left, next.time + 1, next.co ) );
			}

			Dir right = Dir.turnRight( next.d );
			if ( times[next.co.r][next.co.c][right.ordinal() + 1] == 0 ) {
				++times[next.co.r][next.co.c][right.ordinal() + 1];
				moves.add( new Move( right, next.time + 1, next.co ) );
			}

			int nr = next.co.r + next.d.dr;
			int nc = next.co.c + next.d.dc;

			if ( on( nr, nc ) && uni[nr][nc] != '#' && next.time + 1 < times[nr][nc][0] ) {
				times[nr][nc][0] = next.time + 1;
				moves.add( new Move( next.d, next.time + 1, new Coord( nr, nc ) ) );
			}
		}

		if ( end == null ) {
			buffer.append( "destination not reachable\n" );
		} else {
			buffer.append( "minimum time = " ).append( times[end.r][end.c][0] ).append( " sec\n" );
		}
	}

	private boolean on( int r, int c ) {
		return r >= 0 && r < rows && c >= 0 && c < cols;
	}

	private static class Move {
		private Dir d;
		private int time;
		private Coord co;

		public Move( Dir d, int time, Coord c ) {
			this.d = d;
			this.time = time;
			this.co = c;
		}

	}

	private static enum Dir {
		North( -1, 0 ), East( 0, 1 ), South( 1, 0 ), West( 0, -1 );

		public static Dir turnRight( Dir d ) {
			switch ( d ) {
				case North :
					return East;
				case East :
					return South;
				case South :
					return West;
				case West :
					return North;
				default:
					return null;
			}
		}

		public static Dir turnLeft( Dir d ) {
			switch ( d ) {
				case North :
					return West;
				case West :
					return South;
				case South :
					return East;
				case East :
					return North;
				default:
					return null;
			}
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

		public long nextLong() {
			String next = next();

			if ( next == null ) {
				return -1;
			}

			return Long.parseLong( next );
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

	public static void main( String args[] ) throws IOException {
		new Main().solve();
	}

}
