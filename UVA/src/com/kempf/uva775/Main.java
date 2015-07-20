package com.kempf.uva775;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.StringTokenizer;

class Main {
	private static int MAX_V = 256;
	private int[] trip;
	private StringBuilder buffer = new StringBuilder( 16384 );

	void solve() throws IOException {
		InputReader reader = new InputReader( System.in );
		int N;

		Graph G = new Graph();
		while ( ( N = reader.nextInt() ) != -1 ) {
			G.clear();

			int v1;
			int v2;

			while ( ( v1 = reader.nextInt() ) != -1 ) {
				v2 = reader.nextInt() - 1;
				--v1;

				G.addEdge( v1, v2 );
				G.addEdge( v2, v1 );
			}

			hamiltonian( G, N );
		}

		System.out.print( buffer );
	}

	private void hamiltonian( Graph G, int verts ) {
		trip = null;
		int[] trip = new int[ verts + 1 ];
		trip[0] = 1;
		KempfBitSet seen = new KempfBitSet( verts );
		seen.setBit( 0 );
		backtrack( G, 0, trip, seen, 1, verts );
		printResults( verts );
	}

	private void printResults( int verts ) {
		if ( trip == null ) {
			buffer.append( verts ).append( '\n' );
		} else {
			for ( int i = 0; i < trip.length; ++i ) {
				if ( i > 0 ) {
					buffer.append( ' ' );
				}

				buffer.append( trip[i] );
			}

			buffer.append( '\n' );
		}
	}

	private void backtrack( Graph G, int currentVert, int[] trip, KempfBitSet seen, int tidx, int verts ) {
		if ( this.trip != null ) {
			return;
		}

		if ( tidx == verts && G.connected( currentVert, 0 ) ) {
			trip[verts] = 1;
			saveTrip( trip );
		} else {
			ResizingArray adjList = G.getAdj( currentVert );

			for ( int vidx = 0, lim = adjList.size(); vidx < lim; ++vidx ) {
				int vert = adjList.get( vidx );

				if ( !seen.isBitSet( vert ) ) {
					seen.setBit( vert );
					trip[tidx] = vert + 1;
					backtrack( G, vert, trip, seen, tidx + 1, verts );
					seen.clearBit( vert );
				}
			}
		}
	}

	private void saveTrip( int[] trip ) {
		this.trip = new int[ trip.length ];
		System.arraycopy( trip, 0, this.trip, 0, trip.length );
	}

	private static class Graph {
		private ResizingArray[] adjList;

		public Graph() {
			adjList = new ResizingArray[ MAX_V ];
			for ( int i = 0; i < MAX_V; ++i ) {
				adjList[i] = new ResizingArray( MAX_V );
			}
		}

		public ResizingArray getAdj( int vert ) {
			return adjList[vert];
		}

		public boolean connected( int s, int t ) {
			return adjList[s].contains( t );
		}

		public void addEdge( int s, int t ) {
			adjList[s].add( t );
			adjList[t].add( s );
		}

		public void clear() {
			for ( int i = 0; i < MAX_V; ++i ) {
				adjList[i].clear();
			}
		}
	}

	private static class ResizingArray {
		private static final int DEFAULT_SZ = 32;

		private int[] array;
		private int sz;

		public ResizingArray() {
			this( DEFAULT_SZ );
		}

		public ResizingArray( int size ) {
			array = new int[ size ];
		}

		public void clear() {
			sz = 0;
		}

		public boolean contains( int targ ) {
			for ( int i = 0; i < sz; ++i ) {
				if ( array[i] == targ ) {
					return true;
				}
			}

			return false;
		}

		public void add( int object ) {
			if ( sz == array.length ) {
				doubleBacking();
			}

			array[sz++] = object;
		}

		public int size() {
			return sz;
		}

		public int get( int idx ) {
			return array[idx];
		}

		private void doubleBacking() {
			int[] doubled = new int[ array.length * 2 ];
			System.arraycopy( array, 0, doubled, 0, array.length );
			array = doubled;
		}

	}

	protected static class KempfBitSet {
		private static long[] bitOffsets;

		static {
			bitOffsets = new long[ 64 ];
			long offset = 1;

			for ( int i = 0; i < 64; ++i ) {
				bitOffsets[i] = offset;
				offset <<= 1;
			}
		}

		private int capacity;
		private long[] bits;

		public KempfBitSet( int numBits ) {
			bits = new long[ getNumLongsNeeded( numBits ) ];
			capacity = bits.length * 64;
		}

		public KempfBitSet( KempfBitSet other ) {
			this.bits = new long[ other.bits.length ];
			System.arraycopy( other.bits, 0, bits, 0, bits.length );
			this.capacity = other.capacity;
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

		public void setBit( int bit ) {
			int idx = bit / 64;
			int offset = bit % 64;
			bits[idx] |= bitOffsets[offset];
		}

		public void clearBit( int bit ) {
			int idx = bit / 64;
			int offset = bit % 64;
			long mask = Long.MAX_VALUE - bitOffsets[offset];
			bits[idx] &= mask;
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

		public int nextInt() {
			String next = next();

			if ( next == null || next.equals( "%" ) ) {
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
