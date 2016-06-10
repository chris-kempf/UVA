package com.kempf.uva1505;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.LinkedList;
import java.util.Queue;
import java.util.StringTokenizer;

class Main {
	private static final int[] dr = new int[] { -1, -1, 0, 1, 1, 1, 0, -1 };
	private static final int[] dc = new int[] { 0, -1, -1, -1, 0, 1, 1, 1 };

	private StringBuilder buffer = new StringBuilder( 16384 );
	private int[][] flood;
	private int N;

	void solve() throws IOException {
		InputReader reader = new InputReader( System.in );

		while ( ( N = reader.nextInt() ) != 0 ) {
			flood = new int[ N ][ N ];

			for ( int r = 0; r < N; ++r ) {
				for ( int c = 0; c < N; ++c ) {
					flood[r][c] = reader.nextInt();
				}
			}

			buffer.append( play() ).append( '\n' );
		}

		System.out.print( buffer );
	}

	private int play() {
		int fills = 0;

		for ( int r = 0; r < N; ++r ) {
			for ( int c = 0; c < N; ++c ) {
				if ( flood[r][c] != -1 ) {
					++fills;
					flood( r, c );
				}
			}
		}

		return fills == 1 ? 0 : fills;
	}

	private void flood( int r, int c ) {
		int targ = flood[r][c];
		Coord start = new Coord( r, c );
		Queue<Coord> q = new LinkedList<Coord>();
		q.add( start );

		while ( !q.isEmpty() ) {
			Coord next = q.remove();

			if ( flood[next.r][next.c] == targ ) {
				flood[next.r][next.c] = -1;

				for ( int del = 0; del < dr.length; ++del ) {
					int nr = next.r + dr[del];
					int nc = next.c + dc[del];

					if ( nr >= 0 && nr < N && nc >= 0 && nc < N && flood[nr][nc] == targ ) {
						q.add( new Coord( nr, nc ) );
					}
				}
			}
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
