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
		// TODO Auto-generated method stub
		return false;
	}

	@Override
	public Permutation nextPermutation() {
		// TODO Auto-generated method stub
		return null;
	}

	private int getLargestKeyWithNonZeroDirection() {

		return UNSET;
	}

	private void init() {
		directedKeys = new KeyWithDirection[ keys.length ];

		for ( int i = 0; i < keys.length; ++i ) {
			if ( i == 0 ) {
				directedKeys[i] = new KeyWithDirection( i, Direction.Zero );
			} else {
				directedKeys[i] = new KeyWithDirection( i, Direction.Negative );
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
