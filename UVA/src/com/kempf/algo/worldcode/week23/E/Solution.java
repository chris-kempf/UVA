package com.kempf.algo.worldcode.week23.E;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.math.BigInteger;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import java.util.Queue;
import java.util.Set;
import java.util.StringTokenizer;

public class Solution {
	private static final long SPLIT = Long.MAX_VALUE - 10000000100l;

	private StringBuilder buffer = new StringBuilder( 16384 );
	private IGraph G;
	private IGraph T;
	private boolean[] seen;
	private boolean[] on;
	private long gravityLong;
	private Map<Key, BigInteger> memo = new HashMap<Key, BigInteger>();
	private long[] ds;
	private BigInteger gravity;
	private List<Long> gs = new ArrayList<Long>();

	void solve() throws IOException {
		InputReader reader = new InputReader( System.in );
		int V = reader.nextInt();
		T = new Graph( V, Graph.GraphType.Directed );
		G = new Graph( V );
		ds = ds( V );
		seen = new boolean[ V ];
		on = new boolean[ V ];

		for ( int v = 1; v < V; ++v ) {
			int parent = reader.nextInt();
			G.addEdge( parent - 1, v );
			T.addEdge( parent - 1, v );
		}

		Key placeHolder = new Key( 0, 0 );
		int Q = reader.nextInt();
		for ( int q = 0; q < Q; ++q ) {
			int u = reader.nextInt() - 1;
			int v = reader.nextInt() - 1;

			placeHolder.u = u;
			placeHolder.v = v;

			if ( memo.containsKey( placeHolder ) ) {
				buffer.append( memo.get( placeHolder ) ).append( '\n' );
			} else {
				Arrays.fill( seen, false );
				Arrays.fill( on, false );
				dfsOn( v, on );

				gravityLong = 0;
				gs.clear();
				if ( !on[u] ) {
					dfs( v, dist( u, v ) );
				} else {
					dfs( u, 0 );
				}

				gravity = BigInteger.valueOf( gravityLong );
				for ( long g : gs ) {
					gravity = gravity.add( BigInteger.valueOf( g ) );
				}

				buffer.append( gravity ).append( '\n' );
				memo.put( new Key( u, v ), gravity );
			}
		}

		System.out.print( buffer );
	}

	private long[] ds( int V ) {
		long[] ds = new long[ V ];

		//		for ( long i = 1; i < V; ++i ) {
		//			ds[(int) i] = i * i;
		//		}

		return ds;
	}

	private int dist( int u, int v ) {
		Queue<Integer> q = new LinkedList<Integer>();
		int[] ds = new int[ G.V() ];
		Arrays.fill( ds, Integer.MAX_VALUE );
		ds[u] = 0;
		q.add( u );

		while ( !q.isEmpty() ) {
			int nextVert = q.remove();
			int nextDist = ds[nextVert] + 1;

			for ( int w : G.adj( nextVert ) ) {
				if ( nextDist < ds[w] ) {
					ds[w] = nextDist;

					if ( w == v ) {
						return nextDist;
					}

					q.add( w );
				}
			}
		}

		return 0;
	}

	private void dfs( int v, int dist ) {
		seen[v] = true;

		if ( dist > 0 && ds[dist] == 0 ) {
			ds[dist] = (long) dist * (long) dist;
		}

		if ( gravityLong >= SPLIT ) {
			gs.add( gravityLong );
			gravityLong = 0;
		}

		gravityLong += ds[dist];
		//		gravity = gravity.add( BigInteger.valueOf( ds[dist] ) );

		for ( int w : G.adj( v ) ) {
			if ( !seen[w] && on[w] ) {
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

	private static class Key {
		private int u;
		private int v;

		public Key( int u, int v ) {
			this.u = u;
			this.v = v;
		}

		@Override
		public int hashCode() {
			final int prime = 31;
			int result = 1;
			result = prime * result + u;
			result = prime * result + v;
			return result;
		}

		@Override
		public boolean equals( Object obj ) {
			if ( this == obj )
				return true;
			if ( obj == null )
				return false;
			if ( getClass() != obj.getClass() )
				return false;
			Key other = (Key) obj;
			if ( u != other.u )
				return false;
			if ( v != other.v )
				return false;
			return true;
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
		new Solution().solve();
	}

}
