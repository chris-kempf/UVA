package com.kempf.algo.worldcode.week22.G;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import java.util.StringTokenizer;

public class Solution {
	private StringBuilder buffer = new StringBuilder( 16384 );

	private int[] ws;
	private int V;
	private List<Long> as;
	private Graph G;
	private long aSummed;
	private boolean[] seen;
	private int subs;

	void solve() throws IOException {
		InputReader reader = new InputReader( System.in );
		int Q = reader.nextInt();

		for ( int q = 0; q < Q; ++q ) {
			V = reader.nextInt();

			ws = new int[ V ];
			for ( int v = 0; v < V; ++v ) {
				ws[v] = reader.nextInt();
			}

			String line = reader.readln();
			as = new ArrayList<Long>();
			for ( String a : line.split( "\\s+" ) ) {
				as.add( Long.parseLong( a ) );
			}

			G = new Graph( V );
			for ( int e = 0; e < V - 1; ++e ) {
				G.addEdge( reader.nextInt() - 1, reader.nextInt() - 1 );
			}

			findExpectation();
		}

		System.out.print( buffer );
	}

	private void findExpectation() {
		aSummed = 0;
		seen = new boolean[ V ];
		subs = 0;
		dfs( 0 );
		buffer.append( (double) aSummed / subs ).append( '\n' );
	}

	private long dfs( int v ) {
		seen[v] = true;
		long treeWeight = ws[v];
		aSummed += as.get( (int) treeWeight );
		++subs;

		for ( int w : G.adj( v ) ) {
			if ( !seen[w] ) {
				long subTree = dfs( w );
				++subs;
				aSummed += as.get( (int) ( treeWeight + subTree ) );
				return treeWeight + subTree;
			}
		}

		++subs;
		aSummed += as.get( (int) treeWeight );
		return treeWeight;
	}

	protected static class Graph {

		@SuppressWarnings( "rawtypes" )
		private Set[] outVerts;

		public Graph( int V ) {
			outVerts = new Set[ V ];
		}

		public int V() {
			return outVerts.length;
		}

		@SuppressWarnings( "unchecked" )
		public Set<Integer> adj( int v ) {
			if ( outVerts[v] == null ) {
				return Collections.emptySet();
			}

			return outVerts[v];
		}

		public void addEdge( int v, int w ) {
			addDirectedEdge( v, w );
			addDirectedEdge( w, v );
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
		new Solution().solve();
	}

}
