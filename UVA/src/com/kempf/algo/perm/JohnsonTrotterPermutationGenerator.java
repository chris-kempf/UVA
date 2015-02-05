package com.kempf.algo.perm;

/**
 * @author a140368 
 * born on - Feb 4, 2015
 */

public class JohnsonTrotterPermutationGenerator implements PermutationGenerator {
	private static final int UNSET = -1;
	private int[] startingIndices;
	private DirectedInteger[] directedIndices;

	public JohnsonTrotterPermutationGenerator( int[] startingIndices ) {
		this.startingIndices = startingIndices;
	}

	@Override
	public boolean hasNextPermutation() {
		if ( directedIndices == null ) {
			init();
		}

		int indexOfLargestMobile = getIndexOfLargestMobile();
		if ( indexOfLargestMobile == UNSET ) {
			return false;
		}

		return true;
	}

	@Override
	public Permutation nextPermutation() {
		int indexOfLargestMobile = getIndexOfLargestMobile();
		int reverseIndexesLargerThan = directedIndices[indexOfLargestMobile].getIdx();
		int idxToSwap = directedIndices[indexOfLargestMobile].getDirection() == DirectedInteger.Direction.Left ? indexOfLargestMobile - 1
				: indexOfLargestMobile + 1;

		DirectedInteger temp = directedIndices[indexOfLargestMobile];
		directedIndices[indexOfLargestMobile] = directedIndices[idxToSwap];
		directedIndices[idxToSwap] = temp;

		for ( DirectedInteger integer : directedIndices ) {
			if ( integer.getIdx() > reverseIndexesLargerThan ) {
				integer.flipDirection();
			}
		}

		return createNextPermutation();
	}

	private Permutation createNextPermutation() {
		int[] permutation = new int[ directedIndices.length ];

		for ( int i = 0; i < directedIndices.length; ++i ) {
			permutation[i] = directedIndices[i].getIdx();
		}

		return new Permutation( permutation, directedIndices );
	}

	private int getIndexOfLargestMobile() {
		DirectedInteger biggestDirected = null;
		int idx = -1;

		for ( int i = 0; i < directedIndices.length; ++i ) {
			DirectedInteger currentDirected = directedIndices[i];

			if ( currentDirected.getDirection() == DirectedInteger.Direction.Left && ( i - 1 ) >= 0 ) {
				if ( currentDirected.getIdx() > directedIndices[i - 1].getIdx() ) {
					if ( biggestDirected == null || currentDirected.getIdx() > biggestDirected.getIdx() ) {
						biggestDirected = currentDirected;
						idx = i;
					}
				}
			} else if ( currentDirected.getDirection() == DirectedInteger.Direction.Right && i + 1 < directedIndices.length ) {
				if ( currentDirected.getIdx() > directedIndices[i + 1].getIdx() ) {
					if ( biggestDirected == null || currentDirected.getIdx() > biggestDirected.getIdx() ) {
						biggestDirected = currentDirected;
						idx = i;
					}
				}
			}
		}

		return idx;
	}

	private void init() {
		directedIndices = new DirectedInteger[ startingIndices.length ];

		for ( int i = 0; i < directedIndices.length; ++i ) {
			directedIndices[i] = new DirectedInteger( startingIndices[i], DirectedInteger.Direction.Left );
		}
	}

	public static class DirectedInteger {
		public static enum Direction {
			Left, Right
		}

		private final int idx;
		private Direction direction;

		public DirectedInteger( int idx, Direction direction ) {
			this.idx = idx;
			this.direction = direction;
		}

		public int getIdx() {
			return idx;
		}

		public Direction getDirection() {
			return direction;
		}

		public void flipDirection() {
			if ( direction == Direction.Left ) {
				direction = Direction.Right;
			} else {
				direction = Direction.Left;
			}
		}

		@Override
		public String toString() {
			return "[" + ( direction == Direction.Left ? "<" : ">" ) + idx + "]";
		}

	}

}
