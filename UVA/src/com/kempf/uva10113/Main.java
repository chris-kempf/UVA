package com.kempf.uva10113;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.StringTokenizer;

class Main {
	private StringBuilder buffer = new StringBuilder( 16384 );
	private EdgeWeightedGraph<Fraction> G = new DirectedEdgeWeightedGraph<Fraction>( 100 );
	private SymbolTable table = new SymbolTable();
	private KempfBitSet marked = new KempfBitSet( 100 );
	private Fraction[] conversion = new Fraction[ 100 ];

	void solve() throws IOException {
		InputReader reader = new InputReader( System.in );
		boolean done = false;

		while ( !done ) {
			char op = reader.next().charAt( 0 );
			switch ( op ) {
				case '!' :
					addAssertion( reader );
					break;
				case '?' :
					processQuery( reader );
					break;
				case '.' :
					done = true;
			}
		}

		System.out.print( buffer );
	}

	private void dfs( int vert ) {
		marked.setBit( vert );

		for ( Edge<Fraction> adj : G.adj( vert ) ) {
			int adjv = adj.other( vert );

			if ( !marked.isBitSet( adjv ) ) {
				conversion[adjv] = conversion[vert].mult( adj.weight );
				dfs( adjv );
			}
		}
	}

	private void processQuery( InputReader reader ) {
		int vs = table.getIdForSymbol( reader.next() );
		reader.next();
		int ve = table.getIdForSymbol( reader.next() );
		conversion[vs] = new Fraction( 1, 1 );
		marked.clear();

		dfs( vs );

		if ( !marked.isBitSet( ve ) ) {
			buffer.append( "? " ).append( table.getSymbolForId( vs ) ).append( " = ? " ).append( table.getSymbolForId( ve ) ).append( '\n' );
		} else {
			Fraction result = conversion[ve];
			buffer.append( result.num ).append( ' ' ).append( table.getSymbolForId( vs ) ).append( " = " ).append( result.denom ).append( ' ' )
					.append( table.getSymbolForId( ve ) ).append( '\n' );
		}
	}

	private void addAssertion( InputReader reader ) {
		int q1 = reader.nextInt();
		int v1 = table.getIdForSymbol( reader.next() );
		reader.next();
		int q2 = reader.nextInt();
		int v2 = table.getIdForSymbol( reader.next() );

		G.addEdge( v1, new Edge<Fraction>( v1, v2, new Fraction( q1, q2 ) ) );
		G.addEdge( v2, new Edge<Fraction>( v1, v2, new Fraction( q2, q1 ) ) );
	}

	private static class Fraction {
		private int num;
		private int denom;

		public Fraction( int num, int denom ) {
			this.num = num;
			this.denom = denom;

			lowestTerms();
		}

		public Fraction mult( Fraction other ) {
			return new Fraction( num * other.num, denom * other.denom );
		}

		private void lowestTerms() {
			int gcd = gcd( Math.abs( num ), Math.abs( denom ) );

			num /= gcd;
			denom /= gcd;
		}

		private int gcd( int a, int b ) {
			while ( b != 0 ) {
				int t = b;
				b = a % b;
				a = t;
			}

			return a;
		}

		@Override
		public int hashCode() {
			final int prime = 31;
			int result = 1;
			result = prime * result + denom;
			result = prime * result + num;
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
			Fraction other = (Fraction) obj;
			if ( denom != other.denom )
				return false;
			if ( num != other.num )
				return false;
			return true;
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
		Main solver = new Main();

		try {
			solver.solve();
		} catch ( Throwable t ) {
			t.printStackTrace();
		}
	}

}
