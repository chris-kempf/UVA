package com.kempf.uva10801;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.Arrays;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Map;
import java.util.PriorityQueue;
import java.util.Set;
import java.util.StringTokenizer;

class Main {
	private StringBuilder buffer = new StringBuilder( 16384 );
	private IGraph G;
	private MappedUndirectedWeightProvider weights;
	private int[] vaterTimes;
	private int elevators;
	private InputReader reader;

	void solve() throws IOException {
		reader = new InputReader( System.in );

		while ( ( elevators = reader.nextInt() ) != -1 ) {
			int targetFloor = reader.nextInt();
			vaterTimes = new int[ elevators ];

			for ( int t = 0; t < elevators; ++t ) {
				vaterTimes[t] = reader.nextInt();
			}

			load();
			sssp( targetFloor );
		}

		System.out.print( buffer );
	}

	private void sssp( int targetFloor ) {
		int best = Integer.MAX_VALUE;

		for ( int e = 0; e < elevators; ++e ) {
			DijkstrasSP sp = new DijkstrasSP( G, e * 100, weights );

			for ( int targ = targetFloor; targ < targetFloor + elevators * 100; targ += 100 ) {
				int time = sp.getCost( targ );

				if ( time != -1 && time < best ) {
					best = time;
				}
			}
		}

		buffer.append( best == Integer.MAX_VALUE ? "IMPOSSIBLE" : best ).append( '\n' );
	}

	private void load() throws IOException {
		G = new Graph( 100 * elevators );
		int[][] stops = stops();
		weights = new MappedUndirectedWeightProvider();

		int offset = 0;
		for ( int e = 0; e < elevators; ++e ) {
			int[] cur = stops[e];

			for ( int i = 0; i < cur.length - 1; ++i ) {
				int v = cur[i] + offset;
				int w = cur[i + 1] + offset;
				int time = ( w - v ) * vaterTimes[e];
				weights.addWeight( v, w, time );
				G.addEdge( v, w );
			}

			offset += 100;
		}

		addTransfers( stops );
	}

	private void addTransfers( int[][] stops ) {
		Set<Integer> e = new HashSet<Integer>();

		for ( int e1 = 0; e1 < elevators; ++e1 ) {
			eSet( stops[e1], e );
			int e1Off = e1 * 100;

			for ( int e2 = e1 + 1; e2 < elevators; ++e2 ) {
				int e2Off = e2 * 100;

				for ( int i = 0; i < stops[e2].length; ++i ) {
					if ( e.contains( stops[e2][i] ) ) {
						int v = e1Off + stops[e2][i];
						int w = e2Off + stops[e2][i];
						G.addEdge( v, w );
						weights.addWeight( v, w, 60 );
					}
				}
			}
		}
	}

	private void eSet( int[] ar, Set<Integer> s ) {
		s.clear();

		for ( int e : ar ) {
			s.add( e );
		}
	}

	private int[][] stops() throws IOException {
		int[][] stops = new int[ elevators ][];

		for ( int k = 0; k < elevators; ++k ) {
			String[] fstrs = reader.readln().trim().split( "\\s+" );
			stops[k] = new int[ fstrs.length ];

			for ( int i = 0; i < fstrs.length; ++i ) {
				stops[k][i] = Integer.parseInt( fstrs[i] );
			}
		}

		return stops;
	}

	protected static interface EdgeWeightProvider {

		public int getWeight( int v, int w );

	}

	private static class MappedUndirectedWeightProvider implements EdgeWeightProvider {
		private Map<EdgeWeightKey, Integer> keyToWeight = new HashMap<EdgeWeightKey, Integer>();
		private EdgeWeightKey lookup = new EdgeWeightKey( -1, -1 );

		public void addWeight( int v, int w, int weight ) {
			EdgeWeightKey key = new EdgeWeightKey( v, w );
			Integer curWeight = getWeight( v, w );

			if ( curWeight == -1 || weight < curWeight ) {
				keyToWeight.put( key, weight );
			}
		}

		@Override
		public int getWeight( int v, int w ) {
			lookup.setEdge( v, w );
			Integer weight = keyToWeight.get( lookup );

			if ( weight == null ) {
				return -1;
			}

			return weight;
		}

		private static class EdgeWeightKey {
			private int v;
			private int w;

			public EdgeWeightKey( int v, int w ) {
				setEdge( v, w );
			}

			public void setEdge( int v, int w ) {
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
				if ( this == obj )
					return true;
				if ( obj == null )
					return false;
				if ( getClass() != obj.getClass() )
					return false;
				EdgeWeightKey other = (EdgeWeightKey) obj;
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

		private static Iterator<Integer> degenerate = new DegenerateIterator<Integer>();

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
			if ( verts[v] == null ) {
				return degenerate;
			}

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

	protected static class DegenerateIterator<T> implements Iterator<T> {

		@Override
		public boolean hasNext() {
			return false;
		}

		@Override
		public T next() {
			return null;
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
