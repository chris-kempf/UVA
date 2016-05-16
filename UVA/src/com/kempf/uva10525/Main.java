package com.kempf.uva10525;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.StringTokenizer;

class Main {
	private static final long INF = 10000000000000l;
	private StringBuilder buffer = new StringBuilder( 16384 );

	void solve() throws IOException {
		InputReader reader = new InputReader( System.in );
		int cases = reader.nextInt();

		for ( int i = 0; i < cases; ++i ) {
			if ( i > 0 ) {
				buffer.append( '\n' );
			}
			int V = reader.nextInt();
			int E = reader.nextInt();

			long[][][][] G = G( V );
			for ( int e = 0; e < E; ++e ) {
				int v = reader.nextInt();
				int w = reader.nextInt();
				int t = reader.nextInt();
				int d = reader.nextInt();

				if ( d < G[v][w][0][1] ) {
					G[v][w][0][0] = t;
					G[w][v][0][0] = t;
					G[v][w][0][1] = d;
					G[w][v][0][1] = d;
				} else if ( d == G[v][w][0][1] && t < G[v][w][0][0] ) {
					G[v][w][0][0] = t;
					G[w][v][0][0] = t;
				}
			}

			fw( G, V );
			int Q = reader.nextInt();
			for ( int q = 0; q < Q; ++q ) {
				int s = reader.nextInt();
				int t = reader.nextInt();

				long d = G[s][t][V][0];
				if ( d == INF ) {
					buffer.append( "No Path.\n" );
				} else {
					buffer.append( String.format( "Distance and time to reach destination is %d & %d.%n", G[s][t][V][1], G[s][t][V][0] ) );
				}
			}
		}

		System.out.print( buffer );
	}

	private void fw( long[][][][] G, int V ) {
		for ( int k = 1; k <= V; ++k ) {
			for ( int i = 1; i <= V; ++i ) {
				for ( int j = 1; j <= V; ++j ) {
					long useInter = G[i][k][k - 1][0] + G[k][j][k - 1][0];

					if ( useInter < G[i][j][k - 1][0] ) {
						G[i][j][k][0] = useInter;
						G[i][j][k][1] = G[i][k][k - 1][1] + G[k][j][k - 1][1];
					} else if ( useInter == G[i][j][k - 1][0] ) {
						G[i][j][k][0] = G[i][j][k - 1][0];
						G[i][j][k][1] = Math.min( G[i][j][k - 1][1], G[i][k][k - 1][1] + G[k][j][k - 1][1] );
					} else {
						G[i][j][k][0] = G[i][j][k - 1][0];
						G[i][j][k][1] = G[i][j][k - 1][1];
					}
				}
			}
		}
	}

	private long[][][][] G( int V ) {
		long[][][][] G = new long[ V + 1 ][ V + 1 ][ V + 1 ][ 2 ];

		for ( int i = 1; i <= V; ++i ) {
			for ( int j = 1; j <= V; ++j ) {
				if ( i != j ) {
					G[i][j][0][0] = INF;
					G[i][j][0][1] = INF;
				}
			}
		}

		return G;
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
