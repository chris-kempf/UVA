package com.kempf.algo.perm;

public class EvensSpeedupPermutationGenerator implements PermutationGenerator {
	private static final int UNSET = -1;

	private int[] keys;
	private KeyWithDirection[] directedKeys;

	public EvensSpeedupPermutationGenerator( int[] keys ) {
		this.keys = keys;

		init();
	}

	@Override
	public boolean hasNextPermutation() {
		return getIndexOfLargestKeyWithNonZeroDirection() != UNSET;
	}

	@Override
	public Permutation nextPermutation() {
		int idxOfElementToSwap = getIndexOfLargestKeyWithNonZeroDirection();
		KeyWithDirection keyWithDirection = directedKeys[idxOfElementToSwap];

		int indexDeltaOfSwapNeighbor = keyWithDirection.direction == Direction.Negative ? -1 : 1;
		int idxToSwapWith = idxOfElementToSwap + indexDeltaOfSwapNeighbor;

		directedKeys[idxOfElementToSwap] = directedKeys[idxToSwapWith];
		directedKeys[idxToSwapWith] = keyWithDirection;

		if ( idxToSwapWith == 0 || idxToSwapWith == directedKeys.length - 1 ) {
			keyWithDirection.direction = Direction.Zero;
		} else if ( directedKeys[idxToSwapWith + indexDeltaOfSwapNeighbor].idx > keyWithDirection.idx ) {
			keyWithDirection.direction = Direction.Zero;
		}

		adjustDirections( keyWithDirection );
		return createNextPermutation();
	}

	private void adjustDirections( KeyWithDirection swappedKey ) {
		int idxOfSwapped = swappedKey.idx;
		Direction directionToChangeTo = Direction.Positive;

		for ( int i = 0; i < directedKeys.length; ++i ) {
			if ( directedKeys[i].idx > idxOfSwapped ) {
				directedKeys[i].direction = directionToChangeTo;
			}

			if ( directedKeys[i].idx == idxOfSwapped ) {
				directionToChangeTo = Direction.Negative;
			}
		}
	}

	private Permutation createNextPermutation() {
		int[] permutation = new int[ directedKeys.length ];

		for ( int i = 0; i < directedKeys.length; ++i ) {
			permutation[i] = directedKeys[i].idx;
		}

		return new Permutation( permutation );
	}

	private int getIndexOfLargestKeyWithNonZeroDirection() {
		int idxOfKeyWithLargestDirectedMagnitude = UNSET;
		int largestMagnitude = UNSET;

		for ( int idx = 0; idx < directedKeys.length; ++idx ) {
			if ( directedKeys[idx].direction != Direction.Zero ) {
				if ( directedKeys[idx].idx > largestMagnitude ) {
					largestMagnitude = directedKeys[idx].idx;
					idxOfKeyWithLargestDirectedMagnitude = idx;
				}
			}
		}

		return idxOfKeyWithLargestDirectedMagnitude;
	}

	private void init() {
		directedKeys = new KeyWithDirection[ keys.length ];

		for ( int i = 0; i < keys.length; ++i ) {
			if ( i == 0 || keys[i] == 0 ) {
				directedKeys[i] = new KeyWithDirection( keys[i], Direction.Zero );
			} else {
				directedKeys[i] = new KeyWithDirection( keys[i], Direction.Negative );
			}
		}
	}

	private static enum Direction {
		Positive( "+" ), Negative( "-" ), Zero( "" );

		private String visualRep;

		@Override
		public String toString() {
			return visualRep;
		}

		private Direction( String visualRep ) {
			this.visualRep = visualRep;
		}

	}

	private static class KeyWithDirection {
		private int idx;
		private Direction direction;

		public KeyWithDirection( int idx, Direction direction ) {
			this.idx = idx;
			this.direction = direction;
		}

		@Override
		public String toString() {
			return direction.toString() + idx;
		}

	}
}
