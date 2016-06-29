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

	void solve() throws IOException {
		InputReader reader = new InputReader( System.in );
		int cases = reader.nextInt();

		for ( int i = 0; i < cases; ++i ) {
			int R = reader.nextInt();
			int C = reader.nextInt();
			int P = reader.nextInt();
			int sr = reader.nextInt() - 1;
			int sc = reader.nextInt() - 1;

			int maxtime = 0;
			PriorityQueue<Prize> q = new PriorityQueue<Prize>();
			for ( int p = 0; p < P; ++p ) {
				Prize prize = new Prize( reader.nextInt() - 1, reader.nextInt() - 1, reader.nextInt(), reader.nextInt() );
				q.add( prize );

				if ( prize.time > maxtime ) {
					maxtime = prize.time;
				}
			}

			int[][][] grid = new int[ R ][ C ][ maxtime ];
			for ( int r = 0; r < R; ++r ) {
				for ( int c = 0; c < C; ++c ) {
					Arrays.fill( grid[r][c], -1 );
				}
			}
			
			grid[sr][sc][0] = 0;
			for ( int t = 1; t <= maxtime; ++t ) {

			}
		}
		
		System.out.print( buffer );
	}

	private static class Prize implements Comparable<Prize> {
		private int r;
		private int c;
		private int time;
		private int val;

		public Prize( int r, int c, int time, int val ) {
			this.r = r;
			this.c = c;
			this.time = time;
			this.val = val;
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
