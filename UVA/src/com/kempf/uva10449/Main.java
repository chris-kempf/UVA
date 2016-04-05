package com.kempf.uva10449;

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

class Main {
	private static final int INF = 2000000000;
	private StringBuilder buffer = new StringBuilder( 16384 );
	private IGraph G;
	private EdgeWeightProvider wp;

	void solve() throws IOException {
		InputReader reader = new InputReader( System.in );
		int V;
		int serial = 1;

		while ( ( V = reader.nextInt() ) != -1 ) {
			buffer.append( "Set #" ).append( serial++ ).append( '\n' );
			int[] busyness = new int[ V ];
			for ( int b = 0; b < V; ++b ) {
				busyness[b] = reader.nextInt();
			}

			int E = reader.nextInt();
			int[][] weights = new int[ V ][ V ];
			G = new Graph( V, Graph.GraphType.Directed );

			for ( int e = 0; e < E; ++e ) {
				int v = reader.nextInt() - 1;
				int w = reader.nextInt() - 1;
				G.addEdge( v, w );
				int b = busyness[w] - busyness[v];
				weights[v][w] = b * b * b;
			}

			wp = new GridEdgeWeightProvider( weights );
			int[] minc = bf();

			int Q = reader.nextInt();
			for ( int q = 0; q < Q; ++q ) {
				int d = reader.nextInt() - 1;
				int c = minc[d];

				if ( c < 3 ) {
					buffer.append( "?\n" );
				} else {
					buffer.append( c ).append( '\n' );
				}
			}
		}

		System.out.print( buffer );
	}

	private int[] bf() {
		int V = G.V();

		if ( V == 0 ) {
			return new int[ 0 ];
		}

		int[] dists = new int[ V ];
		Arrays.fill( dists, INF );
		dists[0] = 0;
		int[] next = new int[ V ];
		System.arraycopy( dists, 0, next, 0, V );

		for ( int i = 1; i < V; ++i ) {
			nextIt( dists, next );
			System.arraycopy( next, 0, dists, 0, V );
		}

		int[] mins = new int[ dists.length ];
		System.arraycopy( dists, 0, mins, 0, V );
		boolean cycled = true;

		while ( cycled ) {
			cycled = false;
			nextIt( dists, next );

			for ( int v = 0; v < V; ++v ) {
				if ( mins[v] != -1 ) {
					if ( dists[v] != next[v] ) {
						mins[v] = -1;
						cycled = true;
					}

					if ( dists[v] == INF ) {
						mins[v] = -1;
					}
				}
			}

			System.arraycopy( next, 0, dists, 0, V );
		}

		return mins;
	}

	private void nextIt( int[] dists, int[] next ) {
		for ( int v = 0, V = G.V(); v < V; ++v ) {
			int minToV = dists[v];

			Iterator<Integer> ins = G.ins( v );
			while ( ins.hasNext() ) {
				int w = ins.next();

				if ( dists[w] != INF ) {
					minToV = Math.min( dists[w] + wp.getWeight( w, v ), minToV );
				}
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

			try {
				return Integer.parseInt( next );
			} catch ( Throwable t ) {
				return -1;
			}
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
