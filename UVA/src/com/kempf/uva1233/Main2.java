package com.kempf.uva1233;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.StringTokenizer;

class Main2 {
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
				G[1][reader.nextInt()][0] = 0;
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

			negate( G, P + 1 );
			shortestNegCycle( G, P + 1, box );
		}

		System.out.print( buffer );
	}

	private void negate( int[][][] G, int V ) {
		for ( int i = 1; i <= V; ++i ) {
			for ( int j = 1; j <= V; ++j ) {
				if ( G[i][j][0] != INF ) {
					G[i][j][0] = -G[i][j][0];
				}
			}
		}
	}

	private void shortestNegCycle( int[][][] G, int V, int box ) {
		int shortest = Integer.MIN_VALUE;

		for ( int k = 1; k <= V; ++k ) {
			for ( int i = 1; i <= V; ++i ) {
				for ( int j = 1; j <= V; ++j ) {
					G[i][j][k] = Math.min( G[i][j][k - 1], G[i][k][k - 1] + G[k][j][k - 1] );

					if ( i == j && G[i][j][k] < 0 && G[i][j][k] > shortest ) {
						shortest = G[i][j][k];
					}
				}
			}
		}

		shortest = -shortest;
		System.out.println( shortest );
		buffer.append( box / ( shortest - 1 ) ).append( '\n' );
	}

	private int[][][] G( int V ) {
		int[][][] G = new int[ V + 1 ][ V + 1 ][ V + 1 ];

		for ( int i = 1; i <= V; ++i ) {
			for ( int j = 1; j <= V; ++j ) {
				if ( i != j ) {
					G[i][j][0] = INF;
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
		new Main2().solve();
	}

}
