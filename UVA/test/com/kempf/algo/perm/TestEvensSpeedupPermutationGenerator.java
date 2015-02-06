package com.kempf.algo.perm;


public class TestEvensSpeedupPermutationGenerator extends AbstractPermutationTester {

	@Override
	protected PermutationGenerator getGenerator( int[] indices ) {
		return new EvensSpeedupPermutationGenerator( indices );
	}

}
