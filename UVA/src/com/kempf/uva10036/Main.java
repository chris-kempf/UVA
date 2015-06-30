package com.kempf.uva10036;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.Stack;
import java.util.StringTokenizer;

class Main {

	void solve() throws IOException {
		InputReader reader = new InputReader( System.in );
		int cases = reader.nextInt();
		int[] nums = new int[ 10000 ];

		for ( int i = 0; i < cases; ++i ) {
			int N = reader.nextInt();
			int K = reader.nextInt();

			for ( int j = 0; j < N; ++j ) {
				nums[j] = reader.nextInt();
			}

			System.out.println( isDiv( nums, N, K ) ? "Divisible" : "Not divisible" );
		}
	}

	private boolean isDiv( int[] nums, int N, int K ) {
		DFSStateManager stateManager = new DFSStateManager( N );
		Stack<DFSState> dfsStack = new Stack<DFSState>();
		dfsStack.push( new DFSState( 1, nums[0] % K ) );

		while ( !dfsStack.isEmpty() ) {
			DFSState next = dfsStack.pop();

			if ( next.nextI == N ) {
				if ( next.total == 0 ) {
					return true;
				}
			} else {
				int nextAdd = ( next.total + nums[next.nextI] ) % K;
				int nextSub = ( next.total - nums[next.nextI] ) % K;
				int nextI = next.nextI + 1;

				if ( stateManager.continueFromState( nextI, nextAdd + K ) ) {
					dfsStack.push( new DFSState( nextI, nextAdd ) );
				}

				if ( stateManager.continueFromState( nextI, nextSub + K ) ) {
					dfsStack.push( new DFSState( nextI, nextSub ) );
				}
			}
		}

		return false;
	}

	private static class DFSStateManager {
		private KempfBitSet[] bitSets;

		public DFSStateManager( int N ) {
			bitSets = new KempfBitSet[ N + 1 ];
		}

		public void mark( int depth, int val ) {
			getBits( depth ).setBit( val );
		}

		public boolean continueFromState( int depth, int val ) {
			KempfBitSet bits = getBits( depth );

			if ( bits.isBitSet( val ) ) {
				return false;
			}

			bits.setBit( val );
			return true;
		}

		public void clear( int N ) {
			for ( int i = 0; i < N; ++i ) {
				if ( bitSets[i] != null ) {
					bitSets[i].clear();
				}
			}
		}

		private KempfBitSet getBits( int idx ) {
			KempfBitSet bits = bitSets[idx];

			if ( bits == null ) {
				bits = new KempfBitSet( 201 );
				bitSets[idx] = bits;
			}

			return bits;
		}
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

	private static class DFSState {
		private int nextI;
		private int total;

		public DFSState( int nextI, int total ) {
			this.nextI = nextI;
			this.total = total;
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
