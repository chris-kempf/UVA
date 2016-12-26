package com.kempf.algo.worldcode.week27.F;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.LinkedList;
import java.util.Map;
import java.util.Queue;
import java.util.Set;
import java.util.StringTokenizer;

class Solution {
	private StringBuilder buffer = new StringBuilder( 16384 );
	private IGraph G;
	private int[] ws;
	private int V;
	private Map<PathKey, Integer> keyToValue = new HashMap<PathKey, Integer>();
	private PathKey key = new PathKey( -1, -1 );

	void solve() throws IOException {
		InputReader reader = new InputReader( System.in );
		V = reader.nextInt();
		int Q = reader.nextInt();
		ws = new int[ V ];

		for ( int v = 0; v < V; ++v ) {
			ws[v] = reader.nextInt();
		}

		G = new Graph( V );
		for ( int e = 0; e < V - 1; ++e ) {
			G.addEdge( reader.nextInt() - 1, reader.nextInt() - 1 );
		}

		for ( int q = 0; q < Q; ++q ) {
			int u = reader.nextInt() - 1;
			int v = reader.nextInt() - 1;
			buffer.append( pairs( u, v ) ).append( '\n' );
		}

		System.out.print( buffer );
	}

	private int pairs( int u, int v ) {
		if ( u == v ) {
			return 0;
		}

		key.set( u, v );

		Integer val = keyToValue.get( key );
		if ( val != null ) {
			return val;
		} else {
			bfsPrimePaths( u );
			return keyToValue.get( key );
		}
	}

	private void bfsPrimePaths( int s ) {
		Queue<Path> q = new LinkedList<Path>();
		q.add( new Path( s, s, ws[s] ) );
		boolean[] seen = new boolean[ V ];

		while ( !q.isEmpty() ) {
			Path w = q.remove();
			seen[w.v] = true;

			keyToValue.put( new PathKey( w.s, w.v ), countPairs( w.weights ) );

			for ( int x : G.adj( w.v ) ) {
				if ( !seen[x] ) {
					q.add( w.next( x, ws[x] ) );
					q.add( new Path( x, x, ws[x] ) );
				}
			}
		}
	}

	private int countPairs( Set<Integer> wset ) {
		Integer[] ls = wset.toArray( new Integer[ wset.size() ] );
		Arrays.sort( ls );
		int ps = 0;

		for ( int i = 0; i < ls.length; ++i ) {
			for ( int j = i + 1; j < ls.length; ++j ) {
				if ( gcd( ls[i], ls[j] ) == 1 ) {
					++ps;
				}
			}
		}

		return ps;
	}

	private int gcd( int a, int b ) {
		while ( b != 0 ) {
			int t = b;
			b = a % b;
			a = t;
		}

		return a;
	}

	private static class Path {
		private int s;
		private int v;
		private Set<Integer> weights = new HashSet<Integer>();

		public Path( int s, int v, int weight ) {
			this.s = s;
			this.v = v;
			weights.add( weight );
		}

		public Path( int s, int v, Set<Integer> weights ) {
			this.s = s;
			this.v = v;
			this.weights = weights;
		}

		public Path next( int v, int weight ) {
			Set<Integer> ws = new HashSet<Integer>( weights );
			ws.add( weight );
			return new Path( s, v, ws );
		}
	}

	private static class PathKey {
		private int u;
		private int v;

		public PathKey( int u, int v ) {
			set( u, v );
		}

		public void set( int u, int v ) {
			this.u = u;
			this.v = v;

			if ( u > v ) {
				this.u = v;
				this.v = u;
			}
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
			PathKey other = (PathKey) obj;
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

	protected static interface EdgeWeightProvider {

		public int getWeight( int v, int w );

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

	protected static interface ISymbolTable {

		public int getSymbolCount();

		public String getSymbolForId( int id );

		public int getIdForSymbol( String symbol );

	}

	protected static class SymbolTable implements ISymbolTable {
		private Map<String, Integer> nameToId = new HashMap<String, Integer>();
		private Map<Integer, String> idToName = new HashMap<Integer, String>();
		private int nextId;

		@Override
		public int getSymbolCount() {
			return nameToId.size();
		}

		@Override
		public String getSymbolForId( int id ) {
			return idToName.get( id );
		}

		@Override
		public int getIdForSymbol( String symbol ) {
			Integer id = nameToId.get( symbol );

			if ( id == null ) {
				id = nextId;
				nameToId.put( symbol, id );
				idToName.put( id, symbol );
				++nextId;
			}

			return id;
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
		new Solution().solve();
	}

}
