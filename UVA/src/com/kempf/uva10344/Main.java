package com.kempf.uva10344;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.Arrays;
import java.util.StringTokenizer;

class Main {

	private static int[] maxForOp = new int[] { 223, 173, 123, 73 };

	void solve() throws IOException {
		InputReader reader = new InputReader( System.in );
		int[] bijective = new int[ 5 ];
		StringBuilder buffer = new StringBuilder( 4096 );
		OpManager opManager = new OpManager();

		while ( true ) {
			boolean nonZero = false;

			for ( int i = 0; i < 5; ++i ) {
				bijective[i] = reader.nextInt();

				if ( bijective[i] != 0 ) {
					nonZero = true;
				}
			}

			if ( !nonZero ) {
				break;
			}

			int[] permIdx = getPermIds();
			boolean have23 = have23( bijective, opManager, permIdx );
			PermutationGenerator permGen = new DijkstrasPermutationGenerator( permIdx );

			while ( !have23 && permGen.hasNextPermutation() ) {
				have23 = have23( bijective, opManager, permGen.nextPermutation().permIndices );
			}

			if ( have23 ) {
				buffer.append( "Possible" ).append( '\n' );
			} else {
				buffer.append( "Impossible" ).append( '\n' );
			}
		}

		System.out.print( buffer );
	}

	private boolean have23( int[] bijective, OpManager opManager, int[] permIdx ) {
		for ( Op[] op : opManager.orders ) {
			if ( checkFor23( op, bijective, permIdx ) ) {
				return true;
			}
		}

		return false;
	}

	private int[] getPermIds() {
		int[] permIdx = new int[ 5 ];

		for ( int i = 0; i < 5; ++i ) {
			permIdx[i] = i;
		}

		return permIdx;
	}

	private boolean checkFor23( Op[] ops, int[] bijective, int[] permIdx ) {
		int evalResult = ops[0].eval( bijective[permIdx[0]], bijective[permIdx[1]] );

		for ( int i = 1; i < 4; ++i ) {
			if ( evalResult > maxForOp[i - 1] ) {
				return false;
			}
			
			evalResult = ops[i].eval( evalResult, bijective[permIdx[i + 1]] );
		}

		return evalResult == 23;
	}

	private static class OpManager {
		private Op[][] orders = new Op[ 81 ][ 4 ];
		private int ordersIdx;

		public OpManager() {
			init();
		}

		private void init() {
			backtrack( 0, new Op[ 4 ] );
		}

		private void backtrack( int opIdx, Op[] ops ) {
			if ( opIdx == 4 ) {
				System.arraycopy( ops, 0, orders[ordersIdx++], 0, 4 );
			} else {
				for ( Op op : Op.values() ) {
					ops[opIdx] = op;
					backtrack( opIdx + 1, ops );
				}
			}
		}
	}

	private static class BitSetManager {
		private KempfBitSet[] bits = new KempfBitSet[ 4 ];

		public BitSetManager() {
			for ( int i = 0; i < bits.length; ++i ) {
				bits[i] = new KempfBitSet( 300 );
			}
		}

		public boolean isSet( int op, int num ) {
			return bits[op].isBitSet( num );
		}

		public void clear() {
			for ( int i = 0; i < bits.length; ++i ) {
				bits[i].clear();
			}
		}
	}

	private static class DijkstrasPermutationGenerator implements PermutationGenerator {
		private int[] indices;
		private int i;
		private int j;

		public DijkstrasPermutationGenerator( int[] indices ) {
			this.indices = indices;
		}

		@Override
		public boolean hasNextPermutation() {
			int N = indices.length;
			i = N - 1;
			while ( i > 0 && indices[i - 1] >= indices[i] ) {
				--i;
			}

			j = N;

			while ( i > 0 && j > 0 && indices[j - 1] <= indices[i - 1] ) {
				--j;
			}

			return i > 0 && j > 0;
		}

		@Override
		public Permutation nextPermutation() {
			swap( i - 1, j - 1 );

			i++;
			j = indices.length;
			while ( i < j ) {
				swap( i - 1, j - 1 );
				i++;
				j--;
			}

			return new Permutation( indices );
		}

		private void swap( int i, int j ) {
			int temp = indices[i];
			indices[i] = indices[j];
			indices[j] = temp;
		}

	}

	private static class Permutation {
		private final int[] permIndices;

		public Permutation( int[] permIndices ) {
			this.permIndices = permIndices;
		}

		public int[] getPermIndices() {
			return permIndices;
		}

		@Override
		public String toString() {
			return "Permutation [permIndices=" + Arrays.toString( permIndices ) + "]";
		}

		@Override
		public int hashCode() {
			final int prime = 31;
			int result = 1;
			result = prime * result + Arrays.hashCode( permIndices );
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
			Permutation other = (Permutation) obj;
			if ( !Arrays.equals( permIndices, other.permIndices ) )
				return false;
			return true;
		}

	}

	private static interface PermutationGenerator {

		public boolean hasNextPermutation();

		public Permutation nextPermutation();

	}

	private static enum Op {
		Add {

			@Override
			public int eval( int a, int b ) {
				return a + b;
			}

		},
		Mult {

			@Override
			public int eval( int a, int b ) {
				return a * b;
			}

		},
		Sub {

			@Override
			public int eval( int a, int b ) {
				return a - b;
			}

		};

		public abstract int eval( int a, int b );

	}

	private static class KempfBitSet {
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

	static class InputReader {
		private BufferedReader reader;
		private StringTokenizer tokenizer;

		public InputReader( InputStream stream ) {
			reader = new BufferedReader( new InputStreamReader( stream ) );
			tokenizer = null;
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

			if ( next == null ) {
				return -1;
			}

			return Integer.parseInt( next );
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
