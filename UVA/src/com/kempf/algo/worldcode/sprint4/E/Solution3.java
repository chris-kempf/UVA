package com.kempf.algo.worldcode.sprint4.E;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.HashSet;
import java.util.LinkedList;
import java.util.Queue;
import java.util.Set;
import java.util.StringTokenizer;

public class Solution3 {
	private static final int[] dr = new int[] { -1, 0, 1, 0 };
	private static final int[] dc = new int[] { 0, -1, 0, 1 };

	private StringBuilder buffer = new StringBuilder( 16384 );
	private Set<String> paths = new HashSet<String>();
	private int max;
	private int N;
	private char[][] grid;

	void solve() throws IOException {
		InputReader reader = new InputReader( System.in );
		int P = reader.nextInt();

		for ( int p = 0; p < P; ++p ) {
			N = reader.nextInt();
			grid = new char[ 2 ][];
			grid[0] = reader.readln().trim().toCharArray();
			grid[1] = reader.readln().trim().toCharArray();
			paths.clear();
			max = 2 * N;
			find( 0, 0 );
//			for ( int r = 0; r < 2; ++r ) {
//				for ( int c = 0; c < N; ++c ) {
//					find( r, c );
//				}
//			}

			buffer.append( paths.size() ).append( '\n' );
		}

		System.out.print( buffer );
	}

	private void find( int r, int c ) {
		Queue<State> q = new LinkedList<State>();
		q.add( new State( new boolean[ 2 ][ N ], r, c, "" ) );

		while ( !q.isEmpty() ) {
			State next = q.remove();

			if ( next.done() ) {
				paths.add( next.buffer.toString() );
			} else {
				next.next( q );
			}
		}
	}

	private class State {
		private StringBuilder buffer = new StringBuilder( 256 );
		private boolean[][] seen;
		private int r;
		private int c;

		public State( boolean[][] prevSeen, int r, int c, String s ) {
			this.seen = new boolean[ 2 ][ N ];
			System.arraycopy( prevSeen[0], 0, seen[0], 0, N );
			System.arraycopy( prevSeen[1], 0, seen[1], 0, N );

			this.r = r;
			this.c = c;
			seen[r][c] = true;
			buffer.append( s );
			buffer.append( grid[r][c] );
		}

		public boolean done() {
			return buffer.length() == max;
		}

		public void next( Queue<State> q ) {
			if ( blocked() ) {
				return;
			}

			for ( int del = 0; del < dr.length; ++del ) {
				int nr = r + dr[del];
				int nc = c + dc[del];

				if ( nr >= 0 && nr < 2 && nc >= 0 && nc < N && !seen[nr][nc] ) {
					q.add( new State( seen, nr, nc, buffer.toString() ) );
				}
			}
		}

		private boolean blocked() {
			return seen[0][c] && seen[1][c] && !seen[0][0] && !seen[0][N - 1];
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
		new Solution3().solve();
	}

}
