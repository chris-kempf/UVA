package com.kempf.uva12797;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.Arrays;
import java.util.HashSet;
import java.util.LinkedList;
import java.util.Queue;
import java.util.Set;
import java.util.StringTokenizer;

class Main2 {
	private static final int INF = 1000000000;
	private static final int[] dr = new int[] { -1, 0, 1, 0 };
	private static final int[] dc = new int[] { 0, -1, 0, 1 };
	private StringBuilder buffer = new StringBuilder( 16384 );

	void solve() throws IOException {
		InputReader reader = new InputReader( System.in );

		while ( true ) {
			int N = reader.nextInt();

			if ( N == -1 ) {
				break;
			}

			char[][] g = new char[ N ][];
			for ( int r = 0; r < N; ++r ) {
				g[r] = reader.readln().trim().toCharArray();
			}

			int dists[][] = new int[ N ][ N ];
			for ( int n = 0; n < N; ++n ) {
				Arrays.fill( dists[n], INF );
			}

			dists[0][0] = 0;
			BFSNode first = new BFSNode( g[0][0], 0, 0 );
			Queue<BFSNode> q = new LinkedList<BFSNode>();
			q.add( first );

			while ( !q.isEmpty() ) {
				BFSNode next = q.remove();
				if ( next.r == N - 1 && next.c == N - 1 ) {
					break;
				}

				for ( int del = 0; del < dr.length; ++del ) {
					int nr = next.r + dr[del];
					int nc = next.c + dc[del];

					if ( nr >= 0 && nr < N && nc >= 0 && nc < N ) {
						if ( next.canMoveTo( g[nr][nc], nr, nc ) ) {
							BFSNode move = new BFSNode( next, g[nr][nc], nr, nc );

							if ( move.steps <= dists[nr][nc] ) {
								dists[nr][nc] = move.steps;
								q.add( move );
							}
						}
					}
				}
			}

			if ( dists[N - 1][N - 1] == INF ) {
				buffer.append( -1 ).append( '\n' );
			} else {
				buffer.append( dists[N - 1][N - 1] + 1 ).append( '\n' );
			}
		}

		System.out.print( buffer );
	}

	private static class BFSNode {
		private int steps;
		private int r;
		private int c;
		private byte[] offlimits = new byte[ 20 ];
		private Set<Coord> seen = new HashSet<Coord>();

		public BFSNode( BFSNode parent, char next, int r, int c ) {
			System.arraycopy( parent.offlimits, 0, offlimits, 0, 20 );

			if ( Character.isUpperCase( next ) ) {
				offlimits[idx( Character.toLowerCase( next ) )] = 1;
			} else {
				offlimits[idx( Character.toUpperCase( next ) )] = 1;
			}

			steps = parent.steps + 1;
			this.r = r;
			this.c = c;
			seen.addAll( parent.seen );
			seen.add( new Coord( r, c ) );
		}

		public BFSNode( char ch, int r, int c ) {
			if ( Character.isUpperCase( ch ) ) {
				offlimits[idx( Character.toLowerCase( ch ) )] = 1;
			} else {
				offlimits[idx( Character.toUpperCase( ch ) )] = 1;
			}

			this.r = r;
			this.c = c;
			seen.add( new Coord( r, c ) );
		}

		public boolean canMoveTo( char next, int r, int c ) {
			return offlimits[idx( next )] == 0 && !seen.contains( new Coord( r, c ) );
		}

		private int idx( char c ) {
			if ( c >= 'a' && c <= 'z' ) {
				return c - 'a';
			}

			return c - 'A' + 10;
		}
	}

	private static class Coord {
		private int r;
		private int c;

		public Coord( int r, int c ) {
			this.r = r;
			this.c = c;
		}

		@Override
		public int hashCode() {
			final int prime = 31;
			int result = 1;
			result = prime * result + c;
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
		new Main2().solve();
	}

}
