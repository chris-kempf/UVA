package com.kempf.uva10724;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.StringTokenizer;

class Main3 {
	private static final double INF = 100000000000.0;
	private static final double SENTINEL = INF - 1.0;
	private static final double EPS = 1e-9;

	private StringBuilder buffer = new StringBuilder( 16384 );
	private int V;
	private int E;
	private double[][] ds;

	void solve() throws IOException {
		InputReader reader = new InputReader( System.in );

		while ( true ) {
			V = reader.nextInt();
			E = reader.nextInt();

			if ( V == 0 && E == 0 ) {
				break;
			}

			Point[] ps = new Point[ V + 1 ];
			for ( int v = 1; v <= V; ++v ) {
				ps[v] = new Point( reader.nextInt(), reader.nextInt() );
			}

			ds = dists( ps );
			double[][][] G = G( V );
			for ( int e = 0; e < E; ++e ) {
				int v = reader.nextInt();
				int w = reader.nextInt();
				G[v][w][0] = ds[v][w];
				G[w][v][0] = ds[w][v];
			}

			double[][][] OG = new double[ V + 1 ][ V + 1 ][ V + 1 ];
			copyG( G, OG );
			double[][][] GC = new double[ V + 1 ][ V + 1 ][ V + 1 ];
			fw( OG );
			int r1 = -1;
			int r2 = -1;

			double bestSavings = 0.0;
			for ( int v = 1; v <= V; ++v ) {
				for ( int w = v + 1; w <= V; ++w ) {
					if ( v != w ) {
						if ( G[v][w][0] > SENTINEL ) {
							copyG( G, GC );
							GC[v][w][0] = ds[v][w];
							GC[w][v][0] = ds[w][v];
							fw( GC );

							double curSave = sumOfSavedDists( OG, GC );
							if ( curSave > bestSavings ) {
								r1 = v;
								r2 = w;
								bestSavings = curSave;
							}
						}
					}
				}
			}

			if ( r1 == -1 ) {
				buffer.append( "No road required\n" );
			} else {
				buffer.append( r1 ).append( ' ' ).append( r2 ).append( '\n' );
			}
		}

		System.out.print( buffer );
	}

	private double sumOfSavedDists( double[][][] G1, double[][][] G2 ) {
		double savings = 0.0;

		for ( int v = 1; v <= V; ++v ) {
			for ( int w = v + 1; w <= V; ++w ) {
				savings += ( G1[v][w][V] - G2[v][w][V] );
			}
		}

		return savings;
	}

	private double[][][] copyG( double[][][] G, double[][][] GC ) {
		for ( int i = 1; i <= V; ++i ) {
			for ( int j = 1; j <= V; ++j ) {
				System.arraycopy( G[i][j], 0, GC[i][j], 0, V + 1 );
			}
		}

		return GC;
	}

	private void fw( double[][][] G ) {
		for ( int k = 1; k <= V; ++k ) {
			boolean updatedOne = false;

			for ( int i = 1; i <= V; ++i ) {
				for ( int j = 1; j <= V; ++j ) {
					G[i][j][k] = Math.min( G[i][j][k - 1], G[i][k][k - 1] + G[k][j][k - 1] );
					if ( Math.abs( G[i][j][k] - G[i][j][k - 1] ) < EPS ) {
						updatedOne = true;
					}
				}
			}

			if ( !updatedOne ) {
				for ( int i = 1; i <= V; ++i ) {
					for ( int j = 1; j <= V; ++j ) {
						G[i][j][V] = G[i][j][k];
					}
				}

				break;
			}
		}
	}

	private double[][] dists( Point[] ps ) {
		int V = ps.length;
		double[][] ds = new double[ V + 1 ][ V + 1 ];

		for ( int v = 1; v < V; ++v ) {
			for ( int w = v + 1; w < V; ++w ) {
				double d = ps[v].dist( ps[w] );
				ds[v][w] = d;
				ds[w][v] = d;
			}
		}

		return ds;
	}

	private double[][][] G( int V ) {
		double[][][] G = new double[ V + 1 ][ V + 1 ][ V + 1 ];

		for ( int i = 1; i <= V; ++i ) {
			for ( int j = 1; j <= V; ++j ) {
				if ( i != j ) {
					G[i][j][0] = INF;
				}
			}
		}

		return G;
	}

	private static class Point {
		private double x;
		private double y;

		public Point( double x, double y ) {
			this.x = x;
			this.y = y;
		}

		public double dist( Point other ) {
			return Math.sqrt( ( x - other.x ) * ( x - other.x ) + ( y - other.y ) * ( y - other.y ) );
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
		new Main3().solve();
	}

}
