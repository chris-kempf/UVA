package com.kempf.algo.perm;

public class DijkstrasPermutationGenerator implements PermutationGenerator {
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
