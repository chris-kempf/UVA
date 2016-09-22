package com.kempf.algo.worldcode.week23.E;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashSet;
import java.util.Set;
import java.util.StringTokenizer;

public class SolutionOrig {
	private StringBuilder buffer = new StringBuilder( 16384 );
	private IGraph G;
	private IGraph T;
	private boolean[] seen;
	private boolean[] on;
	private long gravity;

	void solve() throws IOException {
		InputReader reader = new InputReader( System.in );
		int V = reader.nextInt();
		T = new Graph( V, Graph.GraphType.Directed );
		G = new Graph( V );
		seen = new boolean[ V ];
		on = new boolean[ V ];

		for ( int v = 1; v < V; ++v ) {
			int parent = reader.nextInt();
			G.addEdge( parent - 1, v );
			T.addEdge( parent - 1, v );
		}

		int Q = reader.nextInt();
		for ( int q = 0; q < Q; ++q ) {
			int u = reader.nextInt() - 1;
			int v = reader.nextInt() - 1;
			Arrays.fill( seen, false );
			Arrays.fill( on, false );
			dfsOn( v, on );

			gravity = 0;
			dfs( u, 1 );
			buffer.append( gravity ).append( '\n' );
		}

		System.out.print( buffer );
	}

	private void dfs( int v, int dist ) {
		seen[v] = true;
		long cur = dist * dist;

		for ( int w : G.adj( v ) ) {
			if ( !seen[w] ) {
				if ( on[w] ) {
					gravity += cur;
				}

				dfs( w, dist + 1 );
			}
		}
	}

	private void dfsOn( int v, boolean[] seen ) {
		seen[v] = true;

		for ( int w : T.adj( v ) ) {
			if ( !seen[w] ) {
				dfsOn( w, seen );
			}
		}
	}

	protected static interface IGraph {

		public int V();

		public Set<Integer> adj( int v );

		public void addEdge( int v, int w );

	}

	protected static class Graph implements IGraph {
		public static enum GraphType {
			Undirected, Directed;
		}

		@SuppressWarnings( "rawtypes" )
		private Set[] outVerts;

		private GraphType type;

		public Graph( int V ) {
			this( V, GraphType.Undirected );
		}

		public Graph( int V, GraphType type ) {
			outVerts = new Set[ V ];
			this.type = type;
		}

		@Override
		public int V() {
			return outVerts.length;
		}

		@SuppressWarnings( "unchecked" )
		@Override
		public Set<Integer> adj( int v ) {
			if ( outVerts[v] == null ) {
				return Collections.emptySet();
			}

			return outVerts[v];
		}

		@Override
		public void addEdge( int v, int w ) {
			addDirectedEdge( v, w );

			if ( type == GraphType.Undirected ) {
				addDirectedEdge( w, v );
			}
		}

		@SuppressWarnings( "unchecked" )
		private void addDirectedEdge( int v, int w ) {
			if ( outVerts[v] == null ) {
				outVerts[v] = new HashSet<Integer>();
			}
			outVerts[v].add( w );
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
		new SolutionOrig().solve();
	}

}
