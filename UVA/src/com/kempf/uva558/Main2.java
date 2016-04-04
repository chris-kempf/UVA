package com.kempf.uva558;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.StringTokenizer;

class Main2 {
	private static final int INF = 100000000;
	private StringBuilder buffer = new StringBuilder( 16384 );
	private IGraph G;
	private EdgeWeightProvider wp;

	void solve() throws IOException {
		InputReader reader = new InputReader( System.in );
		int cases = reader.nextInt();

		for ( int i = 0; i < cases; ++i ) {
			int V = reader.nextInt() + 1;
			int E = reader.nextInt();
			int[][] weights = new int[ V ][ V ];
			int virt = V - 1;

			G = new Graph( V, Graph.GraphType.Directed );
			for ( int v = 0; v < V - 1; ++v ) {
				G.addEdge( virt, v );
				weights[virt][v] = 1;
			}

			for ( int e = 0; e < E; ++e ) {
				int s = reader.nextInt();
				int t = reader.nextInt();
				G.addEdge( s, t );
				weights[s][t] = reader.nextInt();
			}

			wp = new GridEdgeWeightProvider( weights );
			bf();
		}

		System.out.print( buffer );
	}

	private void bf() {
		int V = G.V();
		int[] dists = new int[ V ];
		Arrays.fill( dists, INF );
		int s = V - 1;
		dists[s] = 0;
		int[] next = new int[ V ];
		System.arraycopy( dists, 0, next, 0, V );

		for ( int i = 1; i < V; ++i ) {
			nextIt( dists, next );
			System.arraycopy( next, 0, dists, 0, V );
		}

		nextIt( dists, next );
		boolean timeTravel = false;
		for ( int v = 0; v < V; ++v ) {
			if ( dists[v] != next[v] ) {
				timeTravel = true;
				break;
			}
		}

		buffer.append( timeTravel ? "possible" : "not possible" ).append( '\n' );
	}

	private void nextIt( int[] dists, int[] next ) {
		for ( int v = 0, V = G.V(); v < V; ++v ) {
			int minToV = dists[v];

			Iterator<Integer> ins = G.ins( v );
			while ( ins.hasNext() ) {
				int w = ins.next();
				minToV = Math.min( dists[w] + wp.getWeight( w, v ), minToV );
			}

			next[v] = minToV;
		}
	}

	protected static interface IGraph {

		public int V();

		public Iterator<Integer> adj( int v );

		public Iterator<Integer> ins( int v );

		public void addEdge( int v, int w );

	}

	protected static interface EdgeWeightProvider {

		public int getWeight( int v, int w );

	}

	protected static class GridEdgeWeightProvider implements EdgeWeightProvider {
		private int[][] weights;

		public GridEdgeWeightProvider( int[][] weights ) {
			this.weights = weights;
		}

		@Override
		public int getWeight( int v, int w ) {
			return weights[v][w];
		}

	}

	protected static class Graph implements IGraph {
		public static enum GraphType {
			Undirected, Directed;
		}

		@SuppressWarnings( "rawtypes" )
		private Bag[] outVerts;
		@SuppressWarnings( "rawtypes" )
		private Bag[] inVerts;
		private GraphType type;

		public Graph( int V ) {
			this( V, GraphType.Undirected );
		}

		public Graph( int V, GraphType type ) {
			outVerts = new Bag[ V ];
			inVerts = new Bag[ V ];
			this.type = type;
		}

		@Override
		public int V() {
			return outVerts.length;
		}

		@SuppressWarnings( "unchecked" )
		@Override
		public Iterator<Integer> adj( int v ) {
			if ( outVerts[v] == null ) {
				return Collections.emptyIterator();
			}

			return outVerts[v].iterator();
		}

		@SuppressWarnings( "unchecked" )
		@Override
		public Iterator<Integer> ins( int v ) {
			if ( inVerts[v] == null ) {
				return Collections.emptyIterator();
			}

			return inVerts[v].iterator();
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
				outVerts[v] = new Bag<Integer>();
			}
			outVerts[v].add( w );

			if ( inVerts[w] == null ) {
				inVerts[w] = new Bag<Integer>();
			}
			inVerts[w].add( v );
		}

	}

	protected static class Bag<T> implements Iterable<T> {
		private Node<T> root;
		private Node<T> last;
		private int size;

		public void add( T item ) {
			Node<T> next = new Node<T>( item );

			if ( last != null ) {
				last.next = next;
				last = next;
			} else {
				root = next;
				last = root;
			}

			++size;
		}

		public Iterator<T> iterator() {
			return new BagIterator<T>( root );
		}

		public int size() {
			return size;
		}

		private static class BagIterator<T> implements Iterator<T> {
			private Node<T> cur;

			public BagIterator( Node<T> root ) {
				this.cur = root;
			}

			@Override
			public boolean hasNext() {
				return cur != null;
			}

			@Override
			public T next() {
				T val = cur.t;
				cur = cur.next;
				return val;
			}

		}

		private static class Node<T> {
			private T t;
			private Node<T> next;

			public Node( T t ) {
				this.t = t;
			}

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
		new Main2().solve();
	}

}
