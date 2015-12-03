package com.kempf.uva10731;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.Stack;
import java.util.StringTokenizer;

class Main {
	private StringBuilder buffer = new StringBuilder( 16384 );
	private DirectedGraph G;
	private SymbolTable table;
	private Stack<Integer> topological;
	private KempfBitSet marked;
	private int[] comps;

	void solve() throws IOException {
		InputReader reader = new InputReader( System.in );
		int N;
		boolean didOne = false;

		while ( ( N = reader.nextInt() ) != 0 ) {
			if ( didOne ) {
				buffer.append( '\n' );
			}

			table = new SymbolTable();

			int[][] verts = new int[ N ][ 6 ];
			for ( int n = 0; n < N; ++n ) {
				for ( int ans = 0; ans < 6; ++ans ) {
					verts[n][ans] = table.getIdForSymbol( reader.next() );
				}
			}

			G = new DirectedGraph( table.getSymbolCount() );

			for ( int n = 0; n < N; ++n ) {
				for ( int ans = 0; ans < 5; ++ans ) {
					if ( verts[n][ans] != verts[n][5] ) {
						G.addEdge( verts[n][5], verts[n][ans] );
					}
				}
			}

			findCareer();
			didOne = true;
		}

		System.out.print( buffer );
	}

	private void findCareer() {
		topSortReversedGraph();
		outputComponents( findComponents() );
	}

	private void outputComponents( int nc ) {
		int V = table.getSymbolCount();
		List<SCCP> sccps = new ArrayList<SCCP>();

		for ( int comp = 0; comp < nc; ++comp ) {
			SCCP cur = new SCCP();
			sccps.add( cur );

			for ( int v = 0; v < V; ++v ) {
				if ( comps[v] == comp ) {
					cur.addVert( table.getSymbolForId( v ) );
				}
			}

			cur.sort();
		}

		Collections.sort( sccps );
		for ( SCCP sccp : sccps ) {
			for ( int i = 0, lim = sccp.verts.size(); i < lim; ++i ) {
				if ( i > 0 ) {
					buffer.append( ' ' );
				}

				buffer.append( sccp.verts.get( i ) );
			}

			buffer.append( '\n' );
		}
	}

	private int findComponents() {
		int V = table.getSymbolCount();
		marked = new KempfBitSet( V );
		comps = new int[ V ];
		int comp = 0;

		while ( !topological.isEmpty() ) {
			int v = topological.pop();

			if ( !marked.isBitSet( v ) ) {
				dfsComp( G, v, comp++ );
			}
		}

		return comp;
	}

	private void dfsComp( Graph G, int vert, int comp ) {
		marked.setBit( vert );

		for ( int adj : G.adj( vert ) ) {
			if ( !marked.isBitSet( adj ) ) {
				dfsComp( G, adj, comp );
			}
		}

		comps[vert] = comp;
	}

	private void topSortReversedGraph() {
		DirectedGraph GR = DirectedGraph.GR( G );
		marked = new KempfBitSet( GR.V() );
		topological = new Stack<Integer>();
		int V = table.getSymbolCount();

		for ( int v = 0; v < V; ++v ) {
			if ( !marked.isBitSet( v ) ) {
				dfsTop( GR, v );
			}
		}
	}

	private void dfsTop( DirectedGraph G, int vert ) {
		marked.setBit( vert );

		for ( int adj : G.adj( vert ) ) {
			if ( !marked.isBitSet( adj ) ) {
				dfsTop( G, adj );
			}
		}

		topological.push( vert );
	}

	private static class SCCP implements Comparable<SCCP> {
		private List<String> verts = new ArrayList<String>();
		private boolean sorted;

		public void addVert( String v ) {
			verts.add( v );
		}

		public void sort() {
			Collections.sort( verts );
			sorted = true;
		}

		@Override
		public int compareTo( SCCP o ) {
			if ( !sorted ) {
				sort();
			}

			if ( !o.sorted ) {
				o.sort();
			}

			return verts.get( 0 ).compareTo( o.verts.get( 0 ) );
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
