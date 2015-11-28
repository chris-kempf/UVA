package com.kempf.uva11906;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.Arrays;
import java.util.Collection;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;
import java.util.StringTokenizer;

class Main {
	private static final int[] dr = new int[] { -1, -1, 1, 1 };
	private static final int[] dc = new int[] { 1, -1, 1, -1 };

	private StringBuilder buffer = new StringBuilder( 16384 );
	private int R;
	private int C;
	private int M;
	private int N;
	private Set<Coord> ponds = new HashSet<Coord>();
	private boolean[][] marked;

	void solve() throws IOException {
		InputReader reader = new InputReader( System.in );
		int cases = reader.nextInt();

		for ( int i = 0; i < cases; ++i ) {
			R = reader.nextInt();
			C = reader.nextInt();
			M = reader.nextInt();
			N = reader.nextInt();

			ponds.clear();
			int np = reader.nextInt();
			for ( int p = 0; p < np; ++p ) {
				ponds.add( new Coord( reader.nextInt(), reader.nextInt() ) );
			}

			knightCircuit( i + 1 );
		}

		System.out.print( buffer );
	}

	private void knightCircuit( int caseid ) {
		marked = new boolean[ R ][ C ];
		dfs( new Coord( 0, 0 ) );

		int odds = 0;
		int evens = 0;

		for ( int r = 0; r < R; ++r ) {
			for ( int c = 0; c < C; ++c ) {
				if ( marked[r][c] ) {
					Set<Coord> surround = new Coord( r, c ).surrounds( R, C );
					int adj = 0;

					for ( Coord sur : surround ) {
						if ( marked[sur.r][sur.c] ) {
							++adj;
						}
					}

					if ( adj % 2 == 0 ) {
						++evens;
					} else {
						++odds;
					}
				}
			}
		}

		buffer.append( "Case " ).append( caseid ).append( ": " ).append( evens ).append( ' ' ).append( odds ).append( '\n' );
	}

	private void dfs( Coord coord ) {
		marked[coord.r][coord.c] = true;

		for ( Coord adj : coord.surrounds( R, C ) ) {
			if ( !marked[adj.r][adj.c] ) {
				dfs( adj );
			}
		}
	}

	private class Coord {
		private int r;
		private int c;

		public Coord( int r, int c ) {
			this.r = r;
			this.c = c;
		}

		public Set<Coord> surrounds( int R, int C ) {
			Set<Coord> cs = new HashSet<Coord>();

			for ( int i = 0; i < dr.length; ++i ) {
				int nr = r + M * dr[i];
				int nc = c + N * dc[i];

				if ( nr >= 0 && nr < R && nc >= 0 && nc < C ) {
					addCoord( new Coord( nr, nc ), cs );
				}

				nr = r + N * dr[i];
				nc = c + M * dc[i];

				if ( nr >= 0 && nr < R && nc >= 0 && nc < C ) {
					addCoord( new Coord( nr, nc ), cs );
				}
			}

			return cs;
		}

		private void addCoord( Coord coord, Set<Coord> cs ) {
			if ( !ponds.contains( coord ) ) {
				cs.add( coord );
			}
		}

		@Override
		public int hashCode() {
			final int prime = 31;
			int result = 1;
			result = prime * result + getOuterType().hashCode();
			result = prime * result + c;
			result = prime * result + r;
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
			Coord other = (Coord) obj;
			if ( !getOuterType().equals( other.getOuterType() ) )
				return false;
			if ( c != other.c )
				return false;
			if ( r != other.r )
				return false;
			return true;
		}

		private Main getOuterType() {
			return Main.this;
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
