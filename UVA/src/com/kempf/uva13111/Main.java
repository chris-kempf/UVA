package com.kempf.uva13111;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.Arrays;
import java.util.PriorityQueue;
import java.util.StringTokenizer;

class Main {
	private StringBuilder buffer = new StringBuilder( 16384 );
	private int[][] prizesAtTime;
	private PriorityQueue<Prize> q;
	private static final int dr[] = new int[] { -1, 0, 1, 0 };
	private static final int dc[] = new int[] { 0, -1, 0, 1 };

	void solve() throws IOException {
		InputReader reader = new InputReader( System.in );
		int cases = reader.nextInt();

		for ( int i = 0; i < cases; ++i ) {
			int R = reader.nextInt();
			int C = reader.nextInt();
			int P = reader.nextInt();
			int sr = reader.nextInt() - 1;
			int sc = reader.nextInt() - 1;

			int endTime = 0;
			q = new PriorityQueue<Prize>();
			for ( int p = 0; p < P; ++p ) {
				Prize prize = new Prize( reader.nextInt() - 1, reader.nextInt() - 1, reader.nextInt(), reader.nextInt() );
				q.add( prize );

				if ( prize.time > endTime ) {
					endTime = prize.time;
				}
			}

			prizesAtTime = new int[ R ][ C ];
			int[][][] grid = new int[ R ][ C ][ endTime + 1 ];
			for ( int r = 0; r < R; ++r ) {
				for ( int c = 0; c < C; ++c ) {
					Arrays.fill( grid[r][c], -1 );
				}
			}

			grid[sr][sc][0] = 0;
			for ( int t = 1; t <= endTime; ++t ) {
				findPrizesForTime( t );

				for ( int r = 0; r < R; ++r ) {
					for ( int c = 0; c < C; ++c ) {
						if ( grid[r][c][t - 1] != -1 ) { //we made it to this spot in t-1 time
							//we can reach this spot in time t by just staying put and collecting any prize
							grid[r][c][t] = Math.max( grid[r][c][t - 1] + prizesAtTime[r][c], grid[r][c][t] );

							for ( int del = 0; del < dr.length; ++del ) { //expand search to all spots reachable from current in one step
								int nr = r + dr[del];
								int nc = c + dc[del];

								if ( nr >= 0 && nr < R && nc >= 0 && nc < C ) {
									int withMove = grid[r][c][t - 1] + prizesAtTime[nr][nc];
									//									grid[nr][nc][t] = Math.max( grid[nr][nc][t], Math.max( withMove, grid[r][c][t] ) );
									grid[nr][nc][t] = Math.max( grid[nr][nc][t], withMove );
								}
							}
						}
					}
				}
			}

			int maxPrize = 0;
			for ( int r = 0; r < R; ++r ) {
				for ( int c = 0; c < C; ++c ) {
					if ( grid[r][c][endTime] > maxPrize ) {
						maxPrize = grid[r][c][endTime];
					}
				}
			}

			buffer.append( maxPrize ).append( '\n' );
		}

		System.out.print( buffer );
	}

	private void findPrizesForTime( int time ) {
		for ( int r = 0; r < prizesAtTime.length; ++r ) {
			Arrays.fill( prizesAtTime[r], 0 );
		}

		while ( !q.isEmpty() && q.peek().time == time ) {
			Prize p = q.remove();
			prizesAtTime[p.r][p.c] = p.amount;
		}
	}

	private static class Prize implements Comparable<Prize> {
		private int r;
		private int c;
		private int time;
		private int amount;

		public Prize( int r, int c, int time, int val ) {
			this.r = r;
			this.c = c;
			this.time = time;
			this.amount = val;
		}

		@Override
		public int compareTo( Prize o ) {
			return time - o.time;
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
