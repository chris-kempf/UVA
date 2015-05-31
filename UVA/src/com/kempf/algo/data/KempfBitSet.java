package com.kempf.algo.data;

public class KempfBitSet {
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

	private int getNumLongsNeeded( int numBits ) {
		int bits = numBits / 64;

		if ( numBits % 64 != 0 ) {
			++bits;
		}

		return bits;
	}

}
