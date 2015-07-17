package com.kempf.uva775;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.StringTokenizer;

class Main {
	private int[] trip;
	private StringBuilder buffer = new StringBuilder( 1024 );

	void solve() throws IOException {
		InputReader reader = new InputReader( System.in );
		int N;

		while ( ( N = reader.nextInt() ) != -1 ) {
			KempfBitSet[] adjMatrix = new KempfBitSet[ N ];

			for ( int i = 0; i < N; ++i ) {
				adjMatrix[i] = new KempfBitSet( N );
			}

			int v1;
			int v2;

			while ( ( v1 = reader.nextInt() ) != -1 ) {
				v2 = reader.nextInt() - 1;
				--v1;

				adjMatrix[v1].setBit( v2 );
				adjMatrix[v2].setBit( v1 );
			}

			hamitonian( adjMatrix, N );
		}
	}

	private void hamitonian( KempfBitSet[] adjMatrix, int verts ) {
		trip = null;
		int[] trip = new int[ verts + 1 ];
		trip[0] = 1;
		KempfBitSet seen = new KempfBitSet( verts );
		seen.setBit( 0 );
		backtrack( adjMatrix, 0, trip, seen, 1, verts );
		printResults( verts );
	}

	private void printResults( int verts ) {
		if ( trip == null ) {
			System.out.println( verts );
		} else {
			buffer.setLength( 0 );

			for ( int i = 0; i < trip.length; ++i ) {
				if ( i > 0 ) {
					buffer.append( ' ' );
				}

				buffer.append( trip[i] );
			}

			System.out.println( buffer );
		}
	}

	private void backtrack( KempfBitSet[] adjMatrix, int currentVert, int[] trip, KempfBitSet seen, int tidx, int verts ) {
		if ( tidx == verts && adjMatrix[currentVert].isBitSet( 0 ) ) {
			trip[verts] = 1;
			saveTrip( trip );
		} else {
			for ( int v = 0; v < verts; ++v ) {
				if ( adjMatrix[currentVert].isBitSet( v ) && !seen.isBitSet( v ) ) {
					seen.setBit( v );
					trip[tidx] = v + 1;
					backtrack( adjMatrix, v, trip, seen, tidx + 1, verts );
					seen.clearBit( v );
				}
			}
		}
	}

	private void saveTrip( int[] trip ) {
		this.trip = new int[ trip.length ];
		System.arraycopy( trip, 0, this.trip, 0, trip.length );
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
