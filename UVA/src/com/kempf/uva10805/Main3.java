package com.kempf.uva10805;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.StringTokenizer;

class Main3 {
	private static final int INF = 100000000;
	private StringBuilder buffer = new StringBuilder( 16384 );

	void solve() throws IOException {
		InputReader reader = new InputReader( System.in );
		int T = reader.nextInt();

		for ( int t = 0; t < T; ++t ) {
			buffer.append( "Case #" ).append( t + 1 ).append( ":\n" );

			int V = reader.nextInt();
			int E = reader.nextInt();

			List<Edge> es = new ArrayList<Edge>();
			for ( int e = 0; e < E; ++e ) {
				int v = reader.nextInt() + 1;
				int w = reader.nextInt() + 1;
				es.add( new Edge( v, w ) );
			}

			List<Edge> mst = mst( es, V );
			int[][][] G = fwGrid( V );
			for ( Edge e : mst ) {
				G[e.v][e.w][0] = 1;
				G[e.w][e.v][0] = 1;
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

	private List<Edge> mst( List<Edge> es, int V ) {
		List<Edge> mst = new ArrayList<Edge>();
		UF uf = new UF( V + 1 );
		int needed = V - 1;
		int idx = 0;

		while ( mst.size() < needed ) {
			Edge e = es.get( idx++ );

			if ( !uf.connected( e.v, e.w ) ) {
				mst.add( e );
				uf.union( e.v, e.w );
			}
		}

		return mst;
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

	private static class Edge {
		private int v;
		private int w;

		public Edge( int v, int w ) {
			this.v = v;
			this.w = w;
		}

	}

	public class UF {
		private int[] id;
		private int[] sz;

		public UF( int N ) {
			id = new int[ N ];
			for ( int i = 0; i < N; ++i ) {
				id[i] = i;
			}

			sz = new int[ N ];
			Arrays.fill( sz, 1 );
		}

		public UF( int[] id, int[] sz ) {
			this.id = id;
			this.sz = sz;
		}

		private int root( int i ) {
			while ( i != id[i] ) {
				id[i] = id[id[i]];
				i = id[i];
			}

			return i;
		}

		public int size( int p ) {
			return sz[root( p )];
		}

		public boolean connected( int p, int q ) {
			return root( p ) == root( q );
		}

		public void union( int p, int q ) {
			int i = root( p );
			int j = root( q );

			if ( i == j ) {
				return;
			}

			if ( sz[i] < sz[j] ) {
				id[i] = j;
				sz[j] += sz[i];
			} else {
				id[j] = i;
				sz[i] += sz[j];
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

	public static void main( String args[] ) throws IOException {
		new Main3().solve();
	}

}
