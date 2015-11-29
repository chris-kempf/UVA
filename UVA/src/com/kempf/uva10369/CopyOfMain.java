package com.kempf.uva10369;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.StringTokenizer;

class CopyOfMain {
	private static Comparator<Edge<Double>> comp = new EdgeComparator();
	private StringBuilder buffer = new StringBuilder( 16384 );
	private List<Point> points = new ArrayList<Point>();
	private List<Edge<Double>> edges = new ArrayList<Edge<Double>>();
	private List<Edge<Double>> mst = new ArrayList<Edge<Double>>();

	void solve() throws IOException {
		InputReader reader = new InputReader( System.in );
		int N = reader.nextInt();

		for ( int i = 0; i < N; ++i ) {
			int S = reader.nextInt();
			int P = reader.nextInt();

			points.clear();
			for ( int p = 0; p < P; ++p ) {
				points.add( new Point( reader.nextDouble(), reader.nextDouble() ) );
			}

			edges.clear();
			for ( int p = 0; p < P; ++p ) {
				Point p1 = points.get( p );

				for ( int q = p + 1; q < P; ++q ) {
					edges.add( new Edge<Double>( p, q, p1.dist( points.get( q ) ) ) );
				}
			}

			buffer.append( String.format( "%.2f", MST( P, S ) ) );
		}

		System.out.print( buffer );
	}

	protected double MST( int V, int S ) {
		Collections.sort( edges, comp );
		UF uf = new UF( V + 1 );
		int E = edges.size();
		int used = 0;
		mst.clear();

		for ( int e = 0; e < E && used < V - 1; ++e ) {
			Edge<Double> next = edges.get( e );

			if ( !uf.connected( next.v1, next.v2 ) ) {
				uf.union( next.v1, next.v2 );
				++used;
				mst.add( next );
			}
		}

		int endIdx = V - 2;
		KempfBitSet verts = new KempfBitSet( V );
		while ( S > 0 ) {
			Edge<Double> longest = mst.get( endIdx );

			int satsNeeded = 0;
			if ( verts.isBitSet( longest.v1 ) == false ) {
				++satsNeeded;
			}
			if ( verts.isBitSet( longest.v2 ) == false ) {
				++satsNeeded;
			}

			if ( S >= satsNeeded ) {
				verts.setBit( longest.v1 );
				verts.setBit( longest.v2 );
				--endIdx;
			}
			S -= satsNeeded;
		}

		return mst.get( endIdx ).weight;
	}

	protected static class Point {
		private double x;
		private double y;

		public Point( double x, double y ) {
			this.x = x;
			this.y = y;
		}

		public double dist( Point other ) {
			return Math.sqrt( ( x - other.x ) * ( x - other.x ) + ( y - other.y ) * ( y - other.y ) );
		}
	}

	protected static class EdgeComparator implements Comparator<Edge<Double>> {

		@Override
		public int compare( Edge<Double> o1, Edge<Double> o2 ) {
			return Double.compare( o1.weight, o2.weight );
		}

	}

	protected static interface EdgeWeightedGraph<T> {

		public int V();

		public int E();

		public Collection<Edge<T>> edges();

		public Collection<Edge<T>> adj( int vertex );

		public void addEdge( int v1, Edge<T> e );

		public boolean haveEdge( int v1, int v2 );

	}

	protected static class UndirectedEdgeWeightedGraph<T> extends DirectedEdgeWeightedGraph<T> {

		public UndirectedEdgeWeightedGraph( int V ) {
			super( V );
		}

		@SuppressWarnings("unchecked")
		@Override
		public void addEdge( int v1, Edge<T> e ) {
			edges.add( e );
			edgeLists[v1].add( e );
			edgeLists[e.other( v1 )].add( e );
			E += 2;
		}

	}

	@SuppressWarnings("rawtypes")
	protected static class DirectedEdgeWeightedGraph<T> implements EdgeWeightedGraph<T> {
		protected List<Edge<T>> edges = new ArrayList<Edge<T>>();
		protected List[] edgeLists;
		protected int E;

		public DirectedEdgeWeightedGraph( int V ) {
			edgeLists = new List[ V ];

			for ( int i = 0; i < V; ++i ) {
				edgeLists[i] = new ArrayList<Integer>();
			}
		}

		@Override
		public int V() {
			return edgeLists.length;
		}

		@Override
		public int E() {
			return E;
		}

		@Override
		public Collection<Edge<T>> edges() {
			return edges;
		}

		@SuppressWarnings("unchecked")
		@Override
		public Collection<Edge<T>> adj( int vertex ) {
			return edgeLists[vertex];
		}

		@SuppressWarnings("unchecked")
		@Override
		public void addEdge( int v1, Edge<T> e ) {
			edges.add( e );
			edgeLists[v1].add( e );
			++E;
		}

		@SuppressWarnings("unchecked")
		@Override
		public boolean haveEdge( int v1, int v2 ) {
			for ( Edge<T> e : (List<Edge<T>>) edgeLists[v1] ) {
				if ( e.other( v1 ) == v2 ) {
					return true;
				}
			}

			return false;
		}

	}

	protected static class Edge<T> {
		private int v1;
		private int v2;
		private T weight;

		public Edge( int v1, int v2, T weight ) {
			this.v1 = v1;
			this.v2 = v2;
			this.weight = weight;
		}

		public T getWeight() {
			return weight;
		}

		public int either() {
			return v1;
		}

		public int other( int v ) {
			if ( v == v1 ) {
				return v2;
			} else {
				return v1;
			}
		}

	}

	protected static interface Graph {

		public int V();

		public int E();

		public Collection<Integer> adj( int vertex );

		public void addEdge( int v1, int v2 );

		public boolean haveEdge( int v1, int v2 );

	}

	protected static class UndirectedGraph extends DirectedGraph {

		public UndirectedGraph( int V ) {
			super( V );
		}

		@SuppressWarnings("unchecked")
		@Override
		public void addEdge( int v1, int v2 ) {
			super.addEdge( v1, v2 );

			++E;
			adjSets[v2].add( v1 );
		}

	}

	@SuppressWarnings("rawtypes")
	protected static class DirectedGraph implements Graph {
		protected Set[] adjSets;
		protected int E;

		public static DirectedGraph GR( DirectedGraph G ) {
			int V = G.V();
			DirectedGraph GR = new DirectedGraph( V );

			for ( int v = 0; v < V; ++v ) {
				for ( int adj : G.adj( v ) ) {
					GR.addEdge( adj, v );
				}
			}

			return GR;
		}

		public DirectedGraph( int V ) {
			adjSets = new Set[ V ];

			for ( int i = 0; i < V; ++i ) {
				adjSets[i] = new HashSet<Integer>();
			}
		}

		@Override
		public int V() {
			return adjSets.length;
		}

		@Override
		public int E() {
			return E;
		}

		@SuppressWarnings("unchecked")
		@Override
		public Collection<Integer> adj( int vertex ) {
			return adjSets[vertex];
		}

		@SuppressWarnings("unchecked")
		@Override
		public void addEdge( int v1, int v2 ) {
			++E;
			adjSets[v1].add( v2 );
		}

		@Override
		public boolean haveEdge( int v1, int v2 ) {
			return adjSets[v1].contains( v2 );
		}

	}

	protected static class SymbolTable {
		private Map<String, Integer> nameToId = new HashMap<String, Integer>();
		private Map<Integer, String> idToName = new HashMap<Integer, String>();
		private int nextId;

		public int getSymbolCount() {
			return nameToId.size();
		}

		public String getSymbolForId( int id ) {
			return idToName.get( id );
		}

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

	protected static class UF {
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

		public UF( int[] id, int[] sz ) {
			this.id = id;
			this.sz = sz;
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

	protected static class KempfBitSet {
		private static long[] bitOffsets;
		private static long[] bitMasks;

		public static KempfBitSet xor( KempfBitSet a, KempfBitSet b ) {
			KempfBitSet aCopy = new KempfBitSet( a );

			for ( int i = 0; i < a.bits.length; ++i ) {
				aCopy.bits[i] ^= b.bits[i];
			}

			return aCopy;
		}

		public static KempfBitSet or( KempfBitSet a, KempfBitSet b ) {
			KempfBitSet aCopy = new KempfBitSet( a );

			for ( int i = 0; i < a.bits.length; ++i ) {
				aCopy.bits[i] |= b.bits[i];
			}

			return aCopy;
		}

		public static KempfBitSet and( KempfBitSet a, KempfBitSet b ) {
			KempfBitSet aCopy = new KempfBitSet( a );

			for ( int i = 0; i < a.bits.length; ++i ) {
				aCopy.bits[i] &= b.bits[i];
			}

			return aCopy;
		}

		static {
			bitOffsets = new long[ 64 ];
			bitMasks = new long[ 64 ];
			long offset = 1;

			for ( int i = 0; i < 64; ++i ) {
				bitOffsets[i] = offset;
				bitMasks[i] = Long.MAX_VALUE - offset;
				offset <<= 1;
			}

		}

		private int capacity;
		private long[] bits;

		public KempfBitSet( KempfBitSet other ) {
			this.bits = new long[ other.bits.length ];
			this.capacity = other.capacity;

			System.arraycopy( other.bits, 0, this.bits, 0, bits.length );
		}

		public KempfBitSet( int numBits ) {
			bits = new long[ getNumLongsNeeded( numBits ) ];
			capacity = bits.length * 64;
		}

		public void clear() {
			for ( int i = 0; i < bits.length; ++i ) {
				bits[i] = 0;
			}
		}

		public int getCapacity() {
			return capacity;
		}

		public boolean isBitSet( int bit ) {
			int idx = bit / 64;
			int offset = bit % 64;

			return ( bits[idx] & bitOffsets[offset] ) == bitOffsets[offset];
		}

		public void clearBit( int bit ) {
			int idx = bit / 64;
			int offset = bit % 64;
			bits[idx] &= bitMasks[offset];
		}

		public void setBit( int bit ) {
			int idx = bit / 64;
			int offset = bit % 64;
			bits[idx] |= bitOffsets[offset];
		}

		private int getNumLongsNeeded( int numBits ) {
			int bits = numBits / 64;

			if ( numBits % 64 != 0 ) {
				++bits;
			}

			return bits;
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

	public static void main( String args[] ) {
		CopyOfMain solver = new CopyOfMain();

		try {
			solver.solve();
		} catch ( Throwable t ) {
			t.printStackTrace();
		}
	}

}
