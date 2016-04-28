package com.kempf.uva10803;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.ArrayList;
import java.util.List;
import java.util.StringTokenizer;

class Main {
	private static final double INF = 1e9;
	private StringBuilder buffer = new StringBuilder( 16384 );

	void solve() throws IOException {
		InputReader reader = new InputReader( System.in );
		int cases = reader.nextInt();

		for ( int i = 1; i <= cases; ++i ) {
			buffer.append( "Case #" ).append( i ).append( ":\n" );
			int V = reader.nextInt();
			List<Point> ps = new ArrayList<Point>( V );

			for ( int v = 0; v < V; ++v ) {
				ps.add( new Point( reader.nextInt(), reader.nextInt() ) );
			}

			double[][][] G = new double[ V + 1 ][ V + 1 ][ V + 1 ];
			for ( int v = 1; v <= V; ++v ) {
				Point vp = ps.get( v - 1 );

				for ( int w = v + 1; w <= V; ++w ) {
					double dist = vp.dist( ps.get( w - 1 ) );

					G[v][w][0] = dist;
					G[w][v][0] = dist;
				}
			}

			fw( G, V );
		}

		System.out.print( buffer );
	}

	private void fw( double[][][] G, int V ) {
		for ( int k = 1; k <= V; ++k ) {
			for ( int i = 1; i <= V; ++i ) {
				for ( int j = 1; j <= V; ++j ) {
					G[i][j][k] = Math.min( G[i][j][k - 1], G[i][k][k - 1] + G[k][j][k - 1] );
				}
			}
		}

		double max = 0.0;
		boolean sendKurdy = false;
		for ( int v = 1; v <= V; ++v ) {
			for ( int w = v + 1; w <= V; ++w ) {
				if ( G[v][w][V] < INF ) {
					if ( G[v][w][V] > max ) {
						max = G[v][w][V];
					}
				} else {
					sendKurdy = true;
					break;
				}
			}
		}

		if ( sendKurdy ) {
			buffer.append( "Send Kurdy\n" );
		} else {
			buffer.append( String.format( "%.4f%n", max ) );
		}

		buffer.append( '\n' );
	}

	private static class Point {
		private double x;
		private double y;

		public Point( double x, double y ) {
			this.x = x;
			this.y = y;
		}

		public double dist( Point other ) {
			double dist = Math.sqrt( ( x - other.x ) * ( x - other.x ) + ( y - other.y ) * ( y - other.y ) );
			return dist > 10.0 ? INF : dist;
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
