package com.kempf.algo.worldcode.woc28.D;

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
	private static long[] pronicSums;

	static {
		pronicSums = new long[ 200005 ];
		pronicSums[1] = 0;
		pronicSums[2] = 2;
		long pronic = 2;
		long addend = 4;

		for ( int i = 3; i < pronicSums.length; ++i ) {
			pronic += addend;
			addend += 2;
			pronicSums[i] += pronicSums[i - 1] + pronic;
		}
	}

	private StringBuilder buffer = new StringBuilder( 16384 );
	private int V;
	private boolean[] seen;
	private Graph G;

	void solve() throws IOException {
		InputReader reader = new InputReader( System.in );
		int Q = reader.nextInt();

		for ( int q = 0; q < Q; ++q ) {
			V = reader.nextInt();
			int E = reader.nextInt();

			G = new Graph( V );
			for ( int e = 0; e < E; ++e ) {
				int v = reader.nextInt() - 1;
				int w = reader.nextInt() - 1;

				G.addEdge( v, w );
			}

			long pairs = 0;
			long totalFriends = 0;
			for ( CC cc : getCCs() ) {
				totalFriends += pairs * ( cc.sz - 1 );
				pairs += ( cc.sz * ( cc.sz - 1 ) );

				totalFriends += pronicSums[(int) cc.sz];
				E -= cc.sz;
				++E;
			}

			totalFriends += E * pairs;
			buffer.append( totalFriends ).append( '\n' );
		}

		System.out.print( buffer );
	}

	private List<CC> getCCs() {
		List<CC> ccs = new ArrayList<CC>();
		seen = new boolean[ V ];

		for ( int v = 0; v < V; ++v ) {
			if ( !seen[v] ) {
				ccs.add( new CC( dfs( v ), v ) );
			}
		}

		Collections.sort( ccs );
		return ccs;
	}

	private int dfs( int v ) {
		seen[v] = true;
		int sz = 1;

		for ( int w : G.adj( v ) ) {
			if ( !seen[w] ) {
				sz += dfs( w );
			}
		}

		return sz;
	}

	protected static class CC implements Comparable<CC> {
		private long sz;
		private int sv;

		public CC( int sz, int sv ) {
			this.sz = sz;
			this.sv = sv;
		}

		@Override
		public int compareTo( CC o ) {
			return (int) ( o.sz - sz );
		}

	}

	protected static class Edge {
		private int v;
		private int w;

		public Edge( int v, int w ) {
			this.v = v;
			this.w = w;

			if ( w < v ) {
				this.v = w;
				this.w = v;
			}
		}

		@Override
		public int hashCode() {
			final int prime = 31;
			int result = 1;
			result = prime * result + v;
			result = prime * result + w;
			return result;
		}

		@Override
		public boolean equals( Object obj ) {
			Edge other = (Edge) obj;
			if ( v != other.v )
				return false;
			if ( w != other.w )
				return false;
			return true;
		}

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

		public boolean incident( int v, int w ) {
			return adj( v ).contains( w );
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

		public int nextInt() {
			String next = next();

			if ( next == null ) {
				return -1;
			}

			return Integer.parseInt( next );
		}
	}

	public static void main( String args[] ) {
		Solution solver = new Solution();

		try {
			solver.solve();
		} catch ( Throwable t ) {
			t.printStackTrace();
		}
	}

}
