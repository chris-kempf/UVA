package com.kempf.uva13116;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.LinkedList;
import java.util.List;
import java.util.Queue;
import java.util.StringTokenizer;

class Main {
	private static final int[] dr = new int[] { -1, 0, 1, 0 };
	private static final int[] dc = new int[] { 0, -1, 0, 1 };
	private static final int[] dh = new int[] { -1, 1 };

	private StringBuilder buffer = new StringBuilder( 16384 );
	private int R;
	private int C;
	private int H;
	private char[][][] lab;

	void solve() throws IOException {
		InputReader reader = new InputReader( System.in );
		while ( true ) {
			R = reader.nextInt();
			C = reader.nextInt();
			H = reader.nextInt();

			if ( C == 0 && R == 0 && H == 0 ) {
				break;
			}

			Coord start = null;
			Coord end = null;
			lab = new char[ H ][ R ][];
			for ( int h = 0; h < H; ++h ) {
				for ( int r = 0; r < R; ++r ) {
					lab[h][r] = reader.readln().trim().toCharArray();

					for ( int c = 0; c < C; ++c ) {
						if ( lab[h][r][c] == 'S' ) {
							start = new Coord( r, c, h );
						}

						if ( lab[h][r][c] == 'E' ) {
							end = new Coord( r, c, h );
						}
					}
				}

				reader.readln();
			}

			buffer.append( bfs( start, end ) ).append( '\n' );
		}

		System.out.print( buffer );
	}

	private int bfs( Coord start, Coord end ) {
		int[][][] moves = new int[ H ][ R ][ C ];
		for ( int h = 0; h < H; ++h ) {
			for ( int r = 0; r < R; ++r ) {
				Arrays.fill( moves[h][r], Integer.MAX_VALUE );
			}
		}

		List<Move> nm = new ArrayList<Move>();
		Queue<Move> q = new LinkedList<Move>();
		q.add( new Move( start, 0 ) );
		while ( !q.isEmpty() ) {
			Move next = q.remove();
			Coord nc = next.loc;

			if ( next.steps < moves[nc.h][nc.r][nc.c] ) {
				moves[nc.h][nc.r][nc.c] = next.steps;
				next.move( nm );
				q.addAll( nm );
			}
		}

		return moves[end.h][end.r][end.c] == Integer.MAX_VALUE ? -1 : moves[end.h][end.r][end.c];
	}

	private class Move {
		private Coord loc;
		private int steps;

		public Move( Coord loc, int steps ) {
			this.loc = loc;
			this.steps = steps;
		}

		public void move( List<Move> moves ) {
			moves.clear();
			int h = loc.h;

			for ( int del = 0; del < dr.length; ++del ) {
				int nr = loc.r + dr[del];
				int nc = loc.c + dc[del];

				if ( nr >= 0 && nr < R && nc >= 0 && nc < C ) {
					if ( lab[h][nr][nc] != '#' ) {
						moves.add( new Move( new Coord( nr, nc, h ), steps + 1 ) );
					}
				}
			}

			if ( lab[h][loc.r][loc.c] == '-' ) {
				for ( int del = 0; del < dh.length; ++del ) {
					int nh = h + dh[del];

					if ( nh >= 0 && nh < H && lab[nh][loc.r][loc.c] == '-' ) {
						moves.add( new Move( new Coord( loc.r, loc.c, nh ), steps + 1 ) );
					}
				}
			}
		}
	}

	private class Coord {
		private int r;
		private int c;
		private int h;

		public Coord( int r, int c, int h ) {
			this.r = r;
			this.c = c;
			this.h = h;
		}

		@Override
		public int hashCode() {
			final int prime = 31;
			int result = 1;
			result = prime * result + c;
			result = prime * result + h;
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
			if ( h != other.h )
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

	public static void main( String args[] ) throws IOException {
		new Main().solve();
	}

}
