package com.kempf.algo.worldcode.sprint4.D;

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
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.StringTokenizer;

public class Solution {
	private static final BigInteger TWO = BigInteger.valueOf( 2 );
	private static BigInteger[] lows;

	static {
		lows = new BigInteger[ 20001 ];
		lows[0] = BigInteger.ONE;

		for ( int i = 1; i < lows.length; ++i ) {
			lows[i] = TWO.pow( i );
		}
	}

	private int V;
	private int E;
	private Graph G;
	private Map<Edge, Integer> mst;
	private Edge lookup = new Edge( 0, 0, 0 );
	private BigInteger totalCost;
	private boolean[] seen;

	void solve() throws IOException {
		InputReader reader = new InputReader( System.in );
		V = reader.nextInt();
		E = reader.nextInt();
		List<Edge> edges = new ArrayList<Edge>();

		for ( int e = 0; e < E; ++e ) {
			edges.add( new Edge( reader.nextInt(), reader.nextInt(), reader.nextInt() ) );
		}

		mst = mst( edges );
		paths();

		System.out.println( totalCost.toString( 2 ) );
	}

	private void paths() {
		G = G( mst );
		totalCost = BigInteger.ZERO;
		seen = new boolean[ V + 1 ];

		for ( int v = 1; v <= V; ++v ) {
			Arrays.fill( seen, false );
			dfs( v, v, BigInteger.ZERO );
		}
	}

	private void dfs( int v, int addCutoff, BigInteger cost ) {
		if ( v > addCutoff ) {
			totalCost = totalCost.add( cost );
		}

		seen[v] = true;
		for ( int w : G.adj( v ) ) {
			if ( !seen[w] ) {
				dfs( w, addCutoff, cost.add( pcost( cost( v, w ) ) ) );
			}
		}
	}

	private BigInteger pcost( int p ) {
		if ( p >= lows.length ) {
			return TWO.pow( p );
		} else {
			return lows[p];
		}
	}

	private int cost( int v, int w ) {
		lookup.v = v;
		lookup.w = w;

		if ( v > w ) {
			lookup.v = w;
			lookup.w = v;
		}

		return mst.get( lookup );
	}

	private Graph G( Map<Edge, Integer> mst ) {
		Graph G = new Graph( V + 1 );

		for ( Edge e : mst.keySet() ) {
			G.addEdge( e.v, e.w );
		}

		return G;
	}

	private Map<Edge, Integer> mst( List<Edge> edges ) {
		Collections.sort( edges );
		Map<Edge, Integer> tree = new HashMap<Edge, Integer>();
		int needed = V - 1;
		UF uf = new UF( V + 1 );

		for ( int e = 0; e < E && needed > 0; ++e ) {
			Edge next = edges.get( e );

			if ( !uf.connected( next.v, next.w ) ) {
				tree.put( next, next.weight );
				--needed;
				uf.union( next.v, next.w );
			}
		}

		return tree;
	}

	private static final class Edge implements Comparable<Edge> {
		private int v;
		private int w;
		private int weight;

		public Edge( int v, int w, int weight ) {
			this.v = v;
			this.w = w;

			if ( v > w ) {
				this.v = w;
				this.w = v;
			}

			this.weight = weight;
		}

		@Override
		public int compareTo( Edge o ) {
			return weight - o.weight;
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
			if ( this == obj )
				return true;
			if ( obj == null )
				return false;
			if ( getClass() != obj.getClass() )
				return false;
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

	private static class UF {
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
		new Solution().solve();
	}

}
