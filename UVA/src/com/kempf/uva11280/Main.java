package com.kempf.uva11280;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import java.util.StringTokenizer;

class Main {
	private static final int INF = 2000000000;
	private StringBuilder buffer = new StringBuilder( 16384 );
	private IGraph G;
	private EdgeWeightProvider wp;
	private ISymbolTable table;
	private int[][] dists;

	void solve() throws IOException {
		InputReader reader = new InputReader( System.in );
		int cases = reader.nextInt();

		for ( int i = 0; i < cases; ++i ) {
			if ( i > 0 ) {
				buffer.append( '\n' );
			}

			buffer.append( "Scenario #" ).append( i + 1 ).append( '\n' );
			int V = reader.nextInt();
			table = new SymbolTable();

			for ( int v = 0; v < V; ++v ) {
				table.getIdForSymbol( reader.next() );
			}

			int E = reader.nextInt();
			int[][] weights = new int[ V ][ V ];
			G = new Graph( V, Graph.GraphType.Directed );

			for ( int e = 0; e < E; ++e ) {
				int s = table.getIdForSymbol( reader.next() );
				int t = table.getIdForSymbol( reader.next() );
				G.addEdge( s, t );

				int flight = reader.nextInt();
				if ( weights[s][t] == 0 || flight < weights[s][t] ) {
					weights[s][t] = flight;
				}
			}

			wp = new GridEdgeWeightProvider( weights );
			bf();

			int[] is = inty( reader.readln() );
			int Q = is[0];
			int idx = 1;
			int t = V - 1;

			for ( int q = 0; q < Q; ++q ) {
				int rawStops = is[idx++];
				int stops = rawStops + 1;
				stops = stops >= V ? V - 1 : stops;

				if ( rawStops < 0 || t >= V || dists[stops][t] == INF ) {
					buffer.append( "No satisfactory flights" ).append( '\n' );
				} else {
					buffer.append( "Total cost of flight(s) is $" ).append( dists[stops][t] ).append( '\n' );
				}
			}
		}

		System.out.print( buffer );
	}

	private int[] inty( String line ) {
		String[] cs = line.trim().split( "\\s+" );
		int[] is = new int[ cs.length ];

		for ( int i = 0; i < is.length; ++i ) {
			is[i] = Integer.parseInt( cs[i] );
		}

		return is;
	}

	private void bf() {
		int V = G.V();
		dists = new int[ V ][ V ];
		if ( V == 0 ) {
			return;
		}

		int s = 0;
		Arrays.fill( dists[0], INF );

		dists[0][s] = 0;
		for ( int e = 1; e < V; ++e ) {
			for ( int v = 0; v < V; ++v ) {
				int best = dists[e - 1][v];

				Iterator<Integer> ins = G.ins( v );
				while ( ins.hasNext() ) {
					int w = ins.next();
					best = Math.min( best, dists[e - 1][w] + wp.getWeight( w, v ) );
				}

				dists[e][v] = best;
			}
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

		@SuppressWarnings("rawtypes")
		private Set[] outVerts;
		@SuppressWarnings("rawtypes")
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

		@SuppressWarnings("unchecked")
		@Override
		public Iterator<Integer> adj( int v ) {
			if ( outVerts[v] == null ) {
				return Collections.emptyIterator();
			}

			return outVerts[v].iterator();
		}

		@SuppressWarnings("unchecked")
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

		@SuppressWarnings("unchecked")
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

			@Override
			public void remove() {
				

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

		public boolean haveId( String symbol );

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

		@Override
		public boolean haveId( String symbol ) {
			return nameToId.containsKey( symbol );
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
		new Main().solve();
	}

}
