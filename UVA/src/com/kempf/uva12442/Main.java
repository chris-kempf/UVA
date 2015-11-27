package com.kempf.uva12442;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.Arrays;
import java.util.Collection;
import java.util.HashMap;
import java.util.Map;
import java.util.Stack;
import java.util.StringTokenizer;

class Main {
	private StringBuilder buffer = new StringBuilder( 16384 );
	private KempfBitSet marked;
	private KempfBitSet onStack;
	private int sz;
	private Stack<Integer> topological;
	private int[] cycleLens;
	private int startVert;
	private boolean processedCycle;
	private int maxComp;

	void solve() throws IOException {
		FastIntInputReader reader = new FastIntInputReader( System.in );
		int cases = reader.nextInt();

		for ( int i = 0; i < cases; ++i ) {
			int V = reader.nextInt();
			DirectedGraph G = new DirectedGraph( V );

			for ( int j = 0; j < V; ++j ) {
				G.addEdge( reader.nextInt() - 1, reader.nextInt() - 1 );
			}

			marked = new KempfBitSet( V );
			cycleLens = new int[ V ];
			onStack = new KempfBitSet( V );
			topological = new Stack<Integer>();
			topologicalSort( G, V );

			startVert = 0;
			maxComp = 0;
			marked.clear();
			markCycleBits( V );
			KempfBitSet cycles = new KempfBitSet( marked );

			while ( !topological.isEmpty() ) {
				int v = topological.pop();

				marked = new KempfBitSet( cycles );
				if ( marked.isBitSet( v ) ) {
					continue;
				}

				sz = 0;
				dfsComponentSz( G, v );

				if ( sz > maxComp ) {
					startVert = v;
					maxComp = sz;
				} else if ( sz == maxComp && v < startVert ) {
					startVert = v;
				}
			}

			buffer.append( "Case " ).append( i + 1 ).append( ": " ).append( startVert + 1 ).append( '\n' );
		}

		System.out.print( buffer );
	}

	private void markCycleBits( int V ) {
		for ( int v = 0; v < V; ++v ) {
			if ( cycleLens[v] != 0 ) {
				if ( cycleLens[v] > maxComp ) {
					startVert = v;
					maxComp = cycleLens[v];
				}

				marked.setBit( v );
			}
		}
	}

	private void topologicalSort( DirectedGraph G, int V ) {
		for ( int vert = 0; vert < V; ++vert ) {
			processedCycle = false;
			onStack.clear();

			if ( !marked.isBitSet( vert ) ) {
				dfs( G, vert );
			}
		}
	}

	private void dfsComponentSz( DirectedGraph G, int start ) {
		marked.setBit( start );
		++sz;

		int adj = G.adj( start );
		if ( !marked.isBitSet( adj ) ) {
			dfsComponentSz( G, adj );
		} else {
			cycleLens[start] = cycleLens[adj] + 1;
			sz += cycleLens[adj];
		}
	}

	private void dfs( DirectedGraph G, int start ) {
		marked.setBit( start );
		onStack.setBit( start );

		int adj = G.adj( start );
		if ( !marked.isBitSet( adj ) ) {
			dfs( G, adj );
		} else if ( onStack.isBitSet( adj ) ) {
			if ( !processedCycle ) {
				processCycle( G, adj );
			}

			processedCycle = true;
		}

		topological.push( start );
		onStack.clearBit( start );
	}

	private void processCycle( DirectedGraph G, int cycleStart ) {
		int cycleSz = 0;
		int v = cycleStart;

		do {
			++cycleSz;
		} while ( ( v = G.adj( v ) ) != cycleStart );

		do {
			cycleLens[v] = cycleSz;
		} while ( ( v = G.adj( v ) ) != cycleStart );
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

	protected static interface Graph {

		public int V();

		public int E();

		public Collection<Integer> adj( int vertex );

		public void addEdge( int v1, int v2 );

		public boolean haveEdge( int v1, int v2 );

	}

	protected static class DirectedGraph {
		protected int[] adjSets;
		protected int E;

		public DirectedGraph( int V ) {
			adjSets = new int[ V ];
		}

		public int adj( int vertex ) {
			return adjSets[vertex];
		}

		public void addEdge( int v1, int v2 ) {
			++E;
			adjSets[v1] = v2;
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
