package com.kempf.uva104;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.ArrayList;
import java.util.List;
import java.util.StringTokenizer;

class Main {
	private static final double INF = 10000000;
	private StringBuilder buffer = new StringBuilder( 16384 );
	private int V;
	private int[][] P;
	private double[][][] G;

	void solve() throws IOException {
		InputReader reader = new InputReader( System.in );

		while ( ( V = reader.nextInt() ) != -1 ) {
			G = G( V );
			P = new int[ V + 1 ][ V + 1 ];

			for ( int i = 1; i <= V; ++i ) {
				for ( int j = 1; j <= V; ++j ) {
					if ( j == i ) {
						continue;
					}

					double rate = reader.nextDouble();
					double negLog = -Math.log( rate );

					G[i][j][0] = negLog;
					P[i][j] = j;
				}
			}

			arbitrage();
		}

		System.out.print( buffer );
	}

	private void arbitrage() {
		for ( int k = 1; k <= V; ++k ) {
			for ( int i = 1; i <= V; ++i ) {
				for ( int j = 1; j <= V; ++j ) {
					double withoutK = G[i][j][k - 1];
					double withK = INF;

					if ( G[i][k][k - 1] != INF && G[k][j][k - 1] != INF ) {
						withK = G[i][k][k - 1] + G[k][j][k - 1];
					}

					G[i][j][k] = Math.min( withoutK, withK );
					if ( withK < withoutK ) {
						P[i][j] = P[i][k];
					}
				}
			}

			if ( k >= 2 ) {
				int cycle = foundArb( k );
				if ( cycle != -1 ) {
					List<Integer> path = reconstructPath( cycle, cycle, k );
					for ( int idx = 0; idx < k + 1; ++idx ) {
						if ( idx > 0 ) {
							buffer.append( ' ' );
						}
						buffer.append( path.get( idx ) );
					}
					buffer.append( "\n" );
					return;
				}
			}
		}

		buffer.append( "no arbitrage sequence exists\n" );
	}

	private int foundArb( int k ) {
		for ( int v = 1; v <= V; ++v ) {
			if ( G[v][v][k] < 0 ) {
				return v;
			}
		}

		return -1;
	}

	private List<Integer> reconstructPath( int s, int t, int k ) {
		List<Integer> p = new ArrayList<Integer>();

		while ( p.size() < k + 1 ) {
			p.add( s );
			s = P[s][t];
		}

		return p;
	}

	private double[][][] G( int V ) {
		double[][][] G = new double[ V + 1 ][ V + 1 ][ V + 1 ];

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
