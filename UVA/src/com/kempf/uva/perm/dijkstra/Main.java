package com.kempf.uva.perm.dijkstra;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.Arrays;
import java.util.StringTokenizer;

class Main {

	void solve() throws IOException {
		String input;
		StringTokenizer data;

		while ( ( input = Main.readln() ) != null ) {
			data = new StringTokenizer( input );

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
