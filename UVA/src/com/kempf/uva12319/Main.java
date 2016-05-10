package com.kempf.uva12319;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.StringTokenizer;

class Main {
	private static final int INF = 10000000;
	private StringBuilder buffer = new StringBuilder( 16384 );
	private InputReader reader;

	void solve() throws IOException {
		reader = new InputReader( System.in );
		int V;

		while ( ( V = reader.nextInt() ) != 0 ) {
			int[][][] G1 = load( V );
			fw( G1, V );

			int[][][] G2 = load( V );
			fw( G2, V );

			int A = reader.nextInt();
			int B = reader.nextInt();
			boolean valid = true;
			for ( int v = 1; v <= V; ++v ) {
				for ( int w = 1; w <= V; ++w ) {
					if ( v != w ) {
						int oldDist = G1[v][w][V];

						int maxNew = A * oldDist + B;
						if ( G2[v][w][V] > maxNew ) {
							valid = false;
							break;
						}
					}
				}
			}

			buffer.append( valid ? "Yes" : "No" ).append( '\n' );
		}

		System.out.print( buffer );
	}

	private int[][][] load( int V ) throws IOException {
		int[][][] G = G( V );

		for ( int i = 1; i <= V; ++i ) {
			String adj = reader.readln();
			String[] parsed = adj.trim().split( "\\s+" );
			int v = Integer.parseInt( parsed[0] );

			for ( int j = 1; j < parsed.length; ++j ) {
				G[v][Integer.parseInt( parsed[j] )][0] = 1;
			}
		}

		return G;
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

	private int[][][] G( int V ) {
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
