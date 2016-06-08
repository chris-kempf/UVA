package com.kempf.uva12797;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.StringTokenizer;

class Main3 {
	private static final int INF = 1000000;
	private static final int[] dr = new int[] { 1, 0, -1, 0 };
	private static final int[] dc = new int[] { 0, 1, 0, -1 };
	private StringBuilder buffer = new StringBuilder( 16384 );
	private char[][] graph;
	private int N;
	private byte[] offlimits;
	private byte[][] seen;
	private int shortest;

	void solve() throws IOException {
		InputReader reader = new InputReader( System.in );

		while ( true ) {
			N = reader.nextInt();

			if ( N == -1 ) {
				break;
			}

			graph = new char[ N ][];
			for ( int r = 0; r < N; ++r ) {
				graph[r] = reader.readln().trim().toCharArray();
			}

			offlimits = new byte[ 20 ];
			seen = new byte[ N ][ N ];
			seen[0][0] = 1;
			mark( graph[0][0] );
			shortest = INF;

			backtrack( 0, 0, 1 );
			if ( shortest == INF ) {
				buffer.append( -1 ).append( '\n' );
			} else {
				buffer.append( shortest ).append( '\n' );
			}
		}

		System.out.print( buffer );
	}

	private void backtrack( int r, int c, int steps ) {
		if ( r == N - 1 && c == N - 1 && steps < shortest ) {
			shortest = steps;
		} else {
			for ( int i = 0; i < dr.length; ++i ) {
				int nr = r + dr[i];
				int nc = c + dc[i];

				if ( steps < shortest && nr >= 0 && nr < N && nc >= 0 && nc < N && seen[nr][nc] == 0 && canMoveTo( nr, nc ) ) {
					char next = graph[nr][nc];
					mark( next );
					seen[nr][nc] = 1;
					backtrack( nr, nc, steps + 1 );
					unmark( next );
					seen[nr][nc] = 0;
				}
			}
		}
	}

	private boolean canMoveTo( int r, int c ) {
		return offlimits[idx( graph[r][c] )] == 0 && seen[r][c] == 0;
	}

	private void unmark( char next ) {
		if ( Character.isUpperCase( next ) ) {
			--offlimits[idx( Character.toLowerCase( next ) )];
		} else {
			--offlimits[idx( Character.toUpperCase( next ) )];
		}
	}

	private void mark( char next ) {
		if ( Character.isUpperCase( next ) ) {
			++offlimits[idx( Character.toLowerCase( next ) )];
		} else {
			++offlimits[idx( Character.toUpperCase( next ) )];
		}
	}

	private int idx( char c ) {
		if ( c >= 'a' && c <= 'z' ) {
			return c - 'a';
		}

		return c - 'A' + 10;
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
		new Main3().solve();
	}

}
