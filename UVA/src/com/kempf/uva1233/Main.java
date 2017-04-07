package com.kempf.uva1233;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.StringTokenizer;

class Main {
	private static final int INF = 1000000;
	private StringBuilder buffer = new StringBuilder( 16384 );

	void solve() throws IOException {
		InputReader reader = new InputReader( System.in );
		int cases = reader.nextInt();

		for ( int i = 0; i < cases; ++i ) {
			int box = reader.nextInt();
			int P = reader.nextInt();

			int[][][] G = G( P + 1 );
			int Q = reader.nextInt();
			for ( int q = 0; q < Q; ++q ) {
				G[1][reader.nextInt() + 1][0] = 0;
			}

			for ( int p = 2; p <= P + 1; ++p ) {
				int R = reader.nextInt();

				for ( int r = 0; r < R; ++r ) {
					int coins = reader.nextInt();
					int next = reader.nextInt() + 1;

					if ( coins < G[p][next][0] ) {
						G[p][next][0] = coins;
					}
				}
			}

			shortestCycle( G, P + 1, box );
		}

		System.out.print( buffer );
	}

	private void shortestCycle( int[][][] G, int V, int box ) {
		int shortest = INF;
		int unch = 0;

		for ( int k = 1; k <= V; ++k ) {
			for ( int i = 1; i <= V; ++i ) {
				for ( int j = 1; j <= V; ++j ) {
					G[i][j][k] = Math.min( G[i][j][k - 1], G[i][k][k - 1] + G[k][j][k - 1] );
				}
			}

			if ( G[1][1][k] < shortest ) {
				shortest = G[1][1][k];
				unch = 0;
			} else {
				++unch;
			}

			if ( shortest < INF && unch == 0 ) {
				break;
			}
		}

		buffer.append( steal( shortest, box ) ).append( '\n' );
	}

	private int steal( int cycle, int cap ) {
		int stolen = 0;
		int plate = 0;

		while ( plate < cap ) {
			plate += cycle;

			if ( plate < cap ) {
				++stolen;
				--plate;
			}
		}

		return 0;
//		return stolen;
	}

	private int[][][] G( int V ) {
		int[][][] G = new int[ V + 1 ][ V + 1 ][ V + 1 ];

		for ( int i = 1; i <= V; ++i ) {
			for ( int j = 1; j <= V; ++j ) {
				G[i][j][0] = INF;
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

	public static void main( String args[] ) throws IOException {
		new Main().solve();
	}

}
