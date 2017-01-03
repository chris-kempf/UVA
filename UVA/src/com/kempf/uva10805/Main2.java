package com.kempf.uva10805;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.StringTokenizer;

class Main2 {
	private static final int INF = 100000000;
	private StringBuilder buffer = new StringBuilder( 16384 );

	void solve() throws IOException {
		InputReader reader = new InputReader( System.in );
		int T = reader.nextInt();

		for ( int t = 0; t < T; ++t ) {
			buffer.append( "Case #" ).append( t + 1 ).append( ":\n" );

			int V = reader.nextInt();
			int E = reader.nextInt();

			int[][][] G = fwGrid( V );
			for ( int e = 0; e < E; ++e ) {
				int v = reader.nextInt() + 1;
				int w = reader.nextInt() + 1;
				G[v][w][0] = 1;
				G[w][v][0] = 1;
			}

			fw( G, V );
			int maxMin = 0;
			for ( int v = 1; v <= V; ++v ) {
				for ( int w = v + 1; w <= V; ++w ) {
					if ( G[v][w][V] > maxMin ) {
						maxMin = G[v][w][V];
					}
				}
			}

			buffer.append( maxMin ).append( "\n\n" );
		}

		System.out.print( buffer );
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

	private int[][][] fwGrid( int V ) {
		int[][][] G = new int[ V + 1 ][ V + 1 ][ V + 1 ];

		for ( int v = 1; v <= V; ++v ) {
			for ( int w = 1; w <= V; ++w ) {
				if ( v != w ) {
					G[v][w][0] = INF;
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

	public static void main( String args[] ) throws IOException {
		new Main2().solve();
	}

}
