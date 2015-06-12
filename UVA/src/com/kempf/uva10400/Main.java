package com.kempf.uva10400;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.StringTokenizer;

class Main {
	private static int MAX = 64000;
	private static int OFFSET = 32000;

	private GameShowResult result;

	void solve() throws IOException {
		InputReader reader = new InputReader( System.in );
		int cases = reader.nextInt();

		for ( int i = 0; i < cases; ++i ) {
			int p = reader.nextInt();
			int[] nums = new int[ p ];

			for ( int j = 0; j < p; ++j ) {
				nums[j] = reader.nextInt();
			}

			playGameShow( nums, p, reader.nextInt() );
		}
	}

	private void playGameShow( int[] nums, int p, int target ) {
		KempfBitSet[] memo = new KempfBitSet[ p - 1 ];

		for ( int i = 0; i < memo.length; ++i ) {
			memo[i] = new KempfBitSet( MAX + 1);
		}

		Op[] ops = new Op[ p - 1 ];
		result = null;
		dfs( ops, 0, memo, target, nums[0], nums );

		if ( result == null ) {
			System.out.println( "NO EXPRESSION" );
		} else {
			printExpression( nums, target );
		}
	}

	private void printExpression( int[] nums, int target ) {
		StringBuilder buffer = new StringBuilder( 512 );

		buffer.append( nums[0] );
		for ( int opIdx = 0; opIdx < result.ops.length; ++opIdx ) {
			Op op = result.ops[opIdx];

			switch ( op ) {
				case Add :
					buffer.append( '+' );
					break;
				case Sub :
					buffer.append( '-' );
					break;
				case Mult :
					buffer.append( '*' );
					break;
				case Div :
					buffer.append( '/' );
					break;
			}

			buffer.append( nums[opIdx + 1] );
		}

		buffer.append( '=' ).append( target );
		System.out.println( buffer );
	}

	private void dfs( Op[] ops, int opIdx, KempfBitSet[] memo, int target, int cur, int[] nums ) {
		if ( result != null ) {
			return;
		}

		if ( opIdx == ops.length && cur == target ) {
			result = new GameShowResult( ops );
		} else if ( opIdx < ops.length ) {
			for ( Op op : Op.values() ) {
				int nextNum = nums[opIdx + 1];

				if ( op.canApply( cur, nextNum ) ) {
					int opResult = op.evaluate( cur, nextNum );

					if ( !memo[opIdx].isBitSet( opResult + OFFSET ) ) {
						memo[opIdx].setBit( opResult + OFFSET );
						ops[opIdx] = op;
						dfs( ops, opIdx + 1, memo, target, opResult, nums );
					}
				}
			}
		}
	}

	private static class GameShowResult {
		private Op[] ops;

		public GameShowResult( Op[] winningOps ) {
			ops = new Op[ winningOps.length ];
			System.arraycopy( winningOps, 0, ops, 0, ops.length );
		}

	}

	private static enum Op {
		Add {

			@Override
			public boolean canApply( int operand1, int operand2 ) {
				return inBounds( operand1 + operand2 );
			}

			@Override
			public int evaluate( int operand1, int operand2 ) {
				return operand1 + operand2;
			}

		},
		Sub {

			@Override
			public boolean canApply( int operand1, int operand2 ) {
				return inBounds( operand1 - operand2 );
			}

			@Override
			public int evaluate( int operand1, int operand2 ) {
				return operand1 - operand2;
			}

		},
		Mult {

			@Override
			public boolean canApply( int operand1, int operand2 ) {
				return inBounds( operand1 * operand2 );
			}

			@Override
			public int evaluate( int operand1, int operand2 ) {
				return operand1 * operand2;
			}

		},
		Div {

			@Override
			public boolean canApply( int operand1, int operand2 ) {
				return operand1 % operand2 == 0;
			}

			@Override
			public int evaluate( int operand1, int operand2 ) {
				return operand1 / operand2;
			}

		};

		private static boolean inBounds( int opResult ) {
			int num = opResult + OFFSET;
			return num >= 0 && num <= MAX;
		}

		public abstract boolean canApply( int operand1, int operand2 );

		public abstract int evaluate( int operand1, int operand2 );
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
