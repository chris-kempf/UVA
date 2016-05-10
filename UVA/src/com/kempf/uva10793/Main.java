package com.kempf.uva10793;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.StringTokenizer;

class Main {
	private static final int INF = 1000000000;
	private StringBuilder buffer = new StringBuilder( 16384 );

	void solve() throws IOException {
		InputReader reader = new InputReader( System.in );
		int cases = reader.nextInt();

		for ( int i = 1; i <= cases; ++i ) {
			buffer.append( "Map " ).append( i ).append( ": " );

			int V = reader.nextInt();
			int E = reader.nextInt();
			int[][][] G = graph( V );

			for ( int e = 0; e < E; ++e ) {
				int v = reader.nextInt();
				int w = reader.nextInt();
				int cost = reader.nextInt();

				if ( cost < G[v][w][0] ) {
					G[v][w][0] = cost;
					G[w][v][0] = cost;
				}
			}

			fw( G, V );
			findMeetingPoint( G, V );
		}

		System.out.print( buffer );
	}

	private void findMeetingPoint( int[][][] G, int V ) {
		int shortestToFarthest = INF;

		for ( int v = 6; v <= V; ++v ) {
			int unitDist = G[1][v][V];

			for ( int w = 2; w <= 5; ++w ) {
				if ( G[w][v][V] != unitDist ) {
					unitDist = INF;
					break;
				}
			}

			if ( unitDist != INF ) {
				int farthest = 0;

				for ( int t = 1; t <= V; ++t ) {
					if ( t != v ) {
						farthest = Math.max( farthest, G[t][v][V] );
					}
				}

				if ( farthest < shortestToFarthest ) {
					shortestToFarthest = farthest;
				}
			}
		}

		if ( shortestToFarthest != INF ) {
			buffer.append( shortestToFarthest ).append( '\n' );
		} else {
			buffer.append( "-1\n" );
		}
	}

	private void fw( int[][][] G, int V ) {
		for ( int k = 1; k <= V; ++k ) {
			for ( int i = 1; i <= V; ++i ) {
				for ( int j = 1; j <= V; ++j ) {
					G[i][j][k] = Math.min( G[i][j][k - 1], G[i][k][k - 1] + G[k][j][k - 1] );
				}
			}
		}
	}

	private int[][][] graph( int V ) {
		int[][][] graph = new int[ V + 1 ][ V + 1 ][ V + 1 ];

		for ( int i = 1; i <= V; ++i ) {
			for ( int j = 1; j <= V; ++j ) {
				if ( i != j ) {
					graph[i][j][0] = INF;
				}
			}
		}

		return graph;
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
