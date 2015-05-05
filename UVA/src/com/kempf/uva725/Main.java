package com.kempf.uva725;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;

class Main {

	@SuppressWarnings("unchecked")
	void solve() throws IOException {
		String input;
		@SuppressWarnings("rawtypes")
		List[] sols = getSolutions();
		boolean printedOne = false;

		while ( ( input = Main.readln() ) != null ) {
			int num = Integer.parseInt( input.trim() );

			if ( num == 0 ) {
				break;
			}

			if ( printedOne ) {
				System.out.println();
			}

			List<Solution> solsForNum = sols[num];
			if ( solsForNum.isEmpty() ) {
				System.out.println( String.format( "There are no solutions for %d.", num ) );
			} else {
				for ( Solution sol : solsForNum ) {
					System.out.println( sol );
				}
			}

			printedOne = true;
		}
	}

	@SuppressWarnings({ "unchecked", "rawtypes" })
	private List[] getSolutions() {
		List[] solutions = new List[ 80 ];
		for ( int i = 2; i < 80; ++i ) {
			solutions[i] = new ArrayList<Solution>();
		}
		int[] perms = new int[ 10 ];

		for ( int i = 1; i < 10; ++i ) {
			perms[i] = i;
		}

		DijkstrasPermutationGenerator gen = new DijkstrasPermutationGenerator( perms );
		while ( gen.hasNextPermutation() ) {
			int[] ps = gen.nextPermutation().permIndices;

			int a = getNum( 9, ps );
			int b = getNum( 4, ps );

			if ( a % b == 0 ) {
				int div = a / b;

				Solution ab = new Solution( a, b );
				if ( !solutions[div].contains( ab ) ) {
					solutions[div].add( ab );
				}
			}

			if ( b % a == 0 ) {
				int div = b / a;

				Solution ba = new Solution( b, a );
				if ( !solutions[div].contains( ba ) ) {
					solutions[div].add( ba );
				}
			}
		}

		for ( int i = 2; i < 80; ++i ) {
			Collections.sort( solutions[i] );
		}

		return solutions;
	}

	private int getNum( int start, int[] perm ) {
		int num = 0;
		int mult = 1;

		for ( int i = 0; i < 5; ++i ) {
			num += perm[start - i] * mult;
			mult *= 10;
		}

		return num;
	}

	private static class Solution implements Comparable<Solution> {
		private int num;
		private int denom;

		public Solution( int num, int denom ) {
			this.num = num;
			this.denom = denom;
		}

		public String toString() {
			return String.format( "%05d / %05d = %d", num, denom, num / denom );
		}

		@Override
		public int compareTo( Solution o ) {
			return num - o.num;
		}

		@Override
		public int hashCode() {
			final int prime = 31;
			int result = 1;
			result = prime * result + denom;
			result = prime * result + num;
			return result;
		}

		@Override
		public boolean equals( Object obj ) {
			if ( this == obj ) {
				return true;
			}
			if ( obj == null ) {
				return false;
			}
			if ( getClass() != obj.getClass() ) {
				return false;
			}
			Solution other = (Solution) obj;
			if ( denom != other.denom ) {
				return false;
			}
			if ( num != other.num ) {
				return false;
			}
			return true;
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

	private static BufferedReader br = new BufferedReader( new InputStreamReader( System.in ), 65536 );

	static String readln() throws IOException {
		return br.readLine();
	}

	public static void main( String args[] ) {
		Main myWork = new Main();

		try {
			myWork.solve();
		} catch ( Throwable t ) {
			t.printStackTrace();
		}
	}

}
