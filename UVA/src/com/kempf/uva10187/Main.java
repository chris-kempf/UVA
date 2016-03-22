package com.kempf.uva10187;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.PriorityQueue;
import java.util.StringTokenizer;

class Main {
	private StringBuilder aux = new StringBuilder( 128 );
	private StringBuilder buffer = new StringBuilder( 16384 );

	void solve() throws IOException {
		InputReader reader = new InputReader( System.in );
		int cases = reader.nextInt();

		for ( int i = 1; i <= cases; ++i ) {
			int routes = reader.nextInt();
			IGraph G = new Graph( 101 );
			ISymbolTable symbols = new SymbolTable();

			for ( int r = 0; r < routes; ++r ) {

			}
		}
		System.out.print( buffer );
	}

	protected static interface EdgeWeightProvider {

		public int getWeight( int v, int w );

	}

	protected class VampireExpressWeights implements EdgeWeightProvider {

		@Override
		public int getWeight( int v, int w ) {

			return 0;
		}

		public void addTrain( int v, int w, int departs, int arrives ) {

		}

		private class StationManager {

			private class Schedule {
				private int departs;
				private int arrives;

				public Schedule( int departs, int arrives ) {
					this.departs = departs;
					this.arrives = arrives;
				}

			}
		}

		private class WeightKey {
			private int v;
			private int w;

			public WeightKey( int v, int w ) {
				this.v = v;
				this.w = w;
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
				WeightKey other = (WeightKey) obj;
				if ( v != other.v )
					return false;
				if ( w != other.w )
					return false;
				return true;
			}

		}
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

	protected static class DijkstrasSP {
		private IGraph G;
		private int v;
		private boolean[] seen;
		private EdgeWeightProvider weights;
		private PriorityQueue<EdgeKey> pq = new PriorityQueue<EdgeKey>();
		private int[] cost;

		public DijkstrasSP( IGraph G, int v, EdgeWeightProvider weights ) {
			this.G = G;
			this.v = v;
			this.weights = weights;

			cost = new int[ G.V() ];
			Arrays.fill( cost, -1 );
			seen = new boolean[ G.V() ];
			sssp();
		}

		public int getCost( int w ) {
			return cost[w];
		}

		private void sssp() {
			seen = new boolean[ G.V() ];
			cost[v] = 0;
			seen[v] = true;
			int ns = 1;
			adjustHorizonVerts( v );
			int cur = v;

			while ( ns != G.V() ) {
				EdgeKey next = next();

				if ( next == null ) {
					break;
				}

				seen[next.head] = true;
				cost[next.head] = cost[next.tail] + weights.getWeight( next.tail, next.head );
				cur = next.head;
				adjustHorizonVerts( cur );
				++ns;
			}
		}

		private EdgeKey next() {
			while ( !pq.isEmpty() ) {
				EdgeKey next = pq.remove();

				if ( !seen[next.head] ) {
					return next;
				}
			}

			return null;
		}

		private void adjustHorizonVerts( int v ) {
			Iterator<Integer> vitty = G.adj( v );

			while ( vitty.hasNext() ) {
				int w = vitty.next();

				if ( !seen[w] ) {
					pq.add( new EdgeKey( w, v, cost[v] + weights.getWeight( v, w ) ) );
				}
			}
		}

		private class EdgeKey implements Comparable<EdgeKey> {
			private int head;
			private int tail;
			private int min;

			public EdgeKey( int head, int tail, int min ) {
				this.head = head;
				this.tail = tail;
				this.min = min;
			}

			@Override
			public int compareTo( EdgeKey o ) {
				return min - o.min;
			}
		}
	}

	protected static interface IGraph {

		public int V();

		public Iterator<Integer> adj( int v );

		public void addEdge( int v, int w );

	}

	protected static class Graph implements IGraph {
		public static enum GraphType {
			Undirected, Directed;
		}

		@SuppressWarnings( "rawtypes" )
		private Bag[] verts;
		private GraphType type;

		public Graph( int V ) {
			this( V, GraphType.Undirected );
		}

		public Graph( int V, GraphType type ) {
			verts = new Bag[ V ];
			this.type = type;
		}

		@Override
		public int V() {
			return verts.length;
		}

		@SuppressWarnings( "unchecked" )
		@Override
		public Iterator<Integer> adj( int v ) {
			return verts[v].iterator();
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
			if ( verts[v] == null ) {
				verts[v] = new Bag<Integer>();
			}

			verts[v].add( w );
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
		new Main().solve();
	}

}
