package com.kempf.uva532;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.HashSet;
import java.util.LinkedList;
import java.util.Queue;
import java.util.Set;
import java.util.StringTokenizer;

class Main {
	private static final int dr[] = new int[] { -1, 0, 1, 0 };
	private static final int dc[] = new int[] { 0, -1, 0, 1 };
	private static final int[] dl = new int[] { 1, -1 };

	private StringBuilder buffer = new StringBuilder( 8096 );

	void solve() throws IOException {
		InputReader reader = new InputReader( System.in );

		while ( true ) {
			int L = reader.nextInt();
			int R = reader.nextInt();
			int C = reader.nextInt();

			if ( L == 0 && R == 0 && C == 0 ) {
				break;
			}

			Coord start = null;
			char[][][] maze = new char[ L ][ R ][];
			for ( int l = L - 1; l >= 0; --l ) {
				for ( int r = 0; r < R; ++r ) {
					maze[l][r] = reader.readln().toCharArray();

					for ( int c = 0; c < C; ++c ) {
						if ( maze[l][r][c] == 'S' ) {
							start = new Coord( l, r, c );
						}
					}
				}

				reader.readln();
			}

			runMaze( start, maze, L, R, C );
		}

		System.out.print( buffer );
	}

	private void runMaze( Coord start, char[][][] maze, int L, int R, int C ) {
		Queue<State> bfsq = new LinkedList<State>();
		Set<Coord> seen = new HashSet<Coord>();
		bfsq.add( new State( 0, start ) );
		seen.add( start );

		while ( !bfsq.isEmpty() ) {
			State cur = bfsq.remove();
			Coord coord = cur.coord;

			if ( maze[coord.level][coord.row][coord.col] == 'E' ) {
				buffer.append( "Escaped in " ).append( cur.moves ).append( " minute(s).\n" );
				return;
			}

			for ( int del = 0; del < dr.length; ++del ) {
				Coord next = new Coord( coord.level, coord.row + dr[del], coord.col + dc[del] );

				if ( next.valid( maze, L, R, C ) && !seen.contains( next ) ) {
					bfsq.add( new State( cur.moves + 1, next ) );
					seen.add( next );
				}
			}

			for ( int fb = 0; fb < dl.length; ++fb ) {
				Coord next = new Coord( coord.level + dl[fb], coord.row, coord.col );

				if ( next.valid( maze, L, R, C ) && !seen.contains( next ) ) {
					bfsq.add( new State( cur.moves + 1, next ) );
				}
			}
		}

		buffer.append( "Trapped!\n" );
	}

	private static class State {
		private int moves;
		private Coord coord;

		public State( int moves, Coord coord ) {
			this.moves = moves;
			this.coord = coord;
		}

	}

	private static class Coord {
		private int level;
		private int row;
		private int col;

		public Coord( int level, int row, int col ) {
			this.level = level;
			this.row = row;
			this.col = col;
		}

		public boolean valid( char[][][] maze, int L, int R, int C ) {
			if ( level < 0 || level >= L || row < 0 || row >= R || col < 0 || col >= C ) {
				return false;
			}

			return maze[level][row][col] != '#';
		}

		@Override
		public int hashCode() {
			final int prime = 31;
			int result = 1;
			result = prime * result + col;
			result = prime * result + level;
			result = prime * result + row;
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
			if ( col != other.col )
				return false;
			if ( level != other.level )
				return false;
			if ( row != other.row )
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
