package com.kempf.algo.worldcode.dojo.cuttintrees;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.Collections;
import java.util.HashSet;
import java.util.Set;
import java.util.StringTokenizer;

public class Solution {
	private int rollingTotal;
	private int V;
	private int[] vs;
	private IGraph G;
	private boolean[] seen;
	private int max;
	private int minDif;

	void solve() throws IOException {
		InputReader reader = new InputReader( System.in );
		V = reader.nextInt();
		vs = new int[ V ];

		max = 0;
		for ( int v = 0; v < V; ++v ) {
			vs[v] = reader.nextInt();
			max += vs[v];
		}

		G = new Graph( V );
		for ( int v = 0; v < V - 1; ++v ) {
			G.addEdge( reader.nextInt() - 1, reader.nextInt() - 1 );
		}

		minDif = max;
		seen = new boolean[ V ];

		for ( int v = 0; v < V; ++v ) {
			if ( G.isLeaf( v ) ) {
				dfs( v );
				break;
			}
		}

		System.out.println( minDif );
	}

	private void dfs( int v ) {
		checkSplit( vs[v] );
		seen[v] = true;
		rollingTotal += vs[v];
		checkSplit( rollingTotal );

		for ( int w : G.adj( v ) ) {
			if ( !seen[w] ) {
				dfs( w );
			}
		}
	}

	private void checkSplit( int val ) {
		int dif = Math.abs( Math.abs( val - max ) - val );

		if ( dif < minDif ) {
			minDif = dif;
		}
	}

	protected static class Graph implements IGraph {
		public static enum GraphType {
			Undirected, Directed;
		}

		@SuppressWarnings( "rawtypes" )
		private Set[] outVerts;
		@SuppressWarnings( "rawtypes" )
		private Set[] inVerts;
		private GraphType type;

		public Graph( int V ) {
			this( V, GraphType.Undirected );
		}

		public Graph( int V, GraphType type ) {
			outVerts = new Set[ V ];
			inVerts = new Set[ V ];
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

		@SuppressWarnings( "unchecked" )
		@Override
		public Set<Integer> inVerts( int v ) {
			if ( inVerts[v] == null ) {
				return Collections.emptySet();
			}

			return inVerts[v];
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

			if ( inVerts[w] == null ) {
				inVerts[w] = new HashSet<Integer>();
			}
			inVerts[w].add( v );
		}

		@Override
		public boolean isLeaf( int v ) {
			return outVerts[v] == null || outVerts[v].size() == 1;
		}

	}

	protected static interface IGraph {

		public int V();

		public Set<Integer> adj( int v );

		public Set<Integer> inVerts( int v );

		public void addEdge( int v, int w );

		public boolean isLeaf( int v );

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
		new Solution().solve();
	}

}
