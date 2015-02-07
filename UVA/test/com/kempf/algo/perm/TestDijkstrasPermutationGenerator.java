package com.kempf.algo.perm;

public class TestDijkstrasPermutationGenerator extends AbstractPermutationTester {

	@Override
	protected PermutationGenerator getGenerator( int[] indices ) {
		return new DijkstrasPermutationGenerator( indices );
	}

}
