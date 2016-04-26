package com.kempf.uva341;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.ArrayList;
import java.util.List;
import java.util.StringTokenizer;

class Main {
	private static final int INF = 100000000;
	private StringBuilder buffer = new StringBuilder( 16384 );
	private int[][][] G;
	private int[][] P;
	private int V;

	void solve() throws IOException {
		InputReader reader = new InputReader( System.in );
		int serial = 1;

		while ( ( V = reader.nextInt() ) != 0 ) {
			initGraph( V );

			for ( int v = 1; v <= V; ++v ) {
				int E = reader.nextInt();

				for ( int e = 0; e < E; ++e ) {
					int w = reader.nextInt();
					G[v][w][0] = reader.nextInt();
					P[v][w] = w;
				}
			}

			buffer.append( "Case " ).append( serial++ ).append( ": Path = " );
			fwWithPath( reader.nextInt(), reader.nextInt() );
		}

		System.out.print( buffer );
	}

	private void fwWithPath( int s, int t ) {
		for ( int k = 1; k <= V; ++k ) {
			for ( int i = 1; i <= V; ++i ) {
				for ( int j = 1; j <= V; ++j ) {
					int withoutK = G[i][j][k - 1];
					int withK = INF;

					if ( G[i][k][k - 1] != INF && G[k][j][k - 1] != INF ) {
						withK = G[i][k][k - 1] + G[k][j][k - 1];
					}

					G[i][j][k] = Math.min( withoutK, withK );
					if ( withK < withoutK ) {
						P[i][j] = P[i][k];
					}
				}
			}
		}

		buffer.append( s );
		for ( int v : reconstructPath( s, t ) ) {
			buffer.append( ' ' ).append( v );
		}
		buffer.append( ' ' ).append( t ).append( "; " );
		buffer.append( G[s][t][V] ).append( " second delay\n" );
	}

	private List<Integer> reconstructPath( int s, int t ) {
		List<Integer> p = new ArrayList<Integer>();

		if ( P[s][t] == 0 ) {
			return p;
		}

		while ( s != t ) {
			s = P[s][t];

			if ( s != t ) {
				p.add( s );
			}
		}

		return p;
	}

	private void initGraph( int V ) {
		G = new int[ V + 1 ][ V + 1 ][ V + 1 ];
		P = new int[ V + 1 ][ V + 1 ];

		for ( int i = 0; i <= V; ++i ) {
			for ( int j = 0; j <= V; ++j ) {
				if ( i != j ) {
					G[i][j][0] = INF;
				}
			}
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
