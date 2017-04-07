package com.kempf.uva1600;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.Arrays;
import java.util.LinkedList;
import java.util.Queue;
import java.util.StringTokenizer;

class Main2 {
	private static final int dr[] = new int[] { 1, 0, -1, 0 };
	private static final int dc[] = new int[] { 0, 1, 0, -1 };

	private StringBuilder buffer = new StringBuilder( 16384 );
	private int R;
	private int C;
	private String[] grid;
	private int[][][] moves;

	void solve() throws IOException {
		InputReader reader = new InputReader( System.in );
		int T = reader.nextInt();

		for ( int t = 0; t < T; ++t ) {
			R = reader.nextInt();
			C = reader.nextInt();
			int K = reader.nextInt();

			moves = new int[ K + 1 ][ R ][ C ];
			init( K );
			grid = new String[ R ];

			for ( int r = 0; r < R; ++r ) {
				grid[r] = reader.readln().trim().replaceAll( " ", "" );
			}

			buffer.append( flood( K ) ).append( '\n' );
		}

		System.out.print( buffer );
	}

	private int flood( int k ) {
		int er = R - 1;
		int ec = C - 1;
		int best = Integer.MAX_VALUE;

		State start = new State( 0, 0, k, 0 );
		Queue<State> q = new LinkedList<State>();
		q.add( start );

		while ( !q.isEmpty() ) {
			State cur = q.remove();

			if ( cur.totalMoves < moves[cur.power][cur.r][cur.c] ) {
				moves[cur.power][cur.r][cur.c] = cur.totalMoves;
				cur.move( q );
			}

			if ( cur.r == er && cur.c == ec && moves[cur.power][cur.r][cur.c] < best ) {
				best = cur.totalMoves;
			}
		}

		return best == Integer.MAX_VALUE ? -1 : best;
	}

	private void init( int K ) {
		for ( int k = 0; k < K + 1; ++k ) {
			for ( int r = 0; r < R; ++r ) {
				Arrays.fill( moves[k][r], Integer.MAX_VALUE );
			}
		}
	}

	private class State {
		private int r;
		private int c;
		private int power;
		private int totalMoves;

		public State( int r, int c, int power, int moves ) {
			this.r = r;
			this.c = c;
			this.power = power;
			this.totalMoves = moves;
		}

		public void move( Queue<State> q ) {
			int moveCt = totalMoves + 1;

			for ( int del = 0; del < dr.length; ++del ) {
				int nr = r + dr[del];
				int nc = c + dc[del];

				if ( nr >= 0 && nr < R && nc >= 0 && nc < C ) {
					boolean obstacle = grid[r].charAt( c ) == '1';

					if ( obstacle ) {
						if ( power > 0 && moveCt < moves[power - 1][nr][nc] ) {
							q.add( new State( nr, nc, power - 1, moveCt ) );
						}
					} else {
						if ( moveCt < moves[power][nr][nc] ) {
							q.add( new State( nr, nc, power, moveCt ) );
						}
					}
				}
			}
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
		new Main2().solve();
	}

}
