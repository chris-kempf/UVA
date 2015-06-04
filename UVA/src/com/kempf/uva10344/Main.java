package com.kempf.uva10344;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.Arrays;
import java.util.StringTokenizer;

class Main {
	private boolean possible;

	void solve() throws IOException {
		InputReader reader = new InputReader( System.in );
		int[] bijective = new int[ 5 ];
		StringBuilder buffer = new StringBuilder( 4096 );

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

			boolean pos = false;
			int[] perms = new int[] { 0, 1, 2, 3, 4 };
			pos = backtrackPerm( perms, bijective );

			PermutationGenerator permGen = new DijkstrasPermutationGenerator( perms );
			while ( permGen.hasNextPermutation() && !pos ) {
				pos |= backtrackPerm( permGen.nextPermutation().permIndices, bijective );
			}

			if ( pos ) {
				buffer.append( "Possible" ).append( '\n' );
			} else {
				buffer.append( "Impossible" ).append( '\n' );
			}
		}

		System.out.print( buffer );
	}

	private boolean backtrackPerm( int[] perms, int[] bijective ) {
		possible = false;

		Op[] ops = new Op[ 4 ];
		backtrack( ops, bijective, 0, perms );

		return possible;
	}

	private void backtrack( Op[] ops, int[] nums, int opIdx, int[] perms ) {
		if ( possible ) {
			return;
		}
		
		if ( opIdx == 4 ) {
			int val = eval( nums, ops, perms );

			if ( val == 23 ) {
				possible = true;
			}
		} else {
			for ( Op op : Op.values() ) {
				ops[opIdx] = op;
				backtrack( ops, nums, opIdx + 1, perms );
			}
		}
	}

	private int eval( int[] bijective, Op[] ops, int[] perms ) {
		int i1 = ops[0].eval( bijective[perms[0]], bijective[perms[1]] );
		int i2 = ops[1].eval( i1, bijective[perms[2]] );
		int i3 = ops[2].eval( i2, bijective[perms[3]] );
		return ops[3].eval( i3, bijective[perms[4]] );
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
