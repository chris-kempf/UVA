package com.kempf.algo.perm;


/**
 * @author anacharsis 
 * born on - Feb 4, 2015
 */

public class JohnsonTrotterPermutationGeneratorTest extends AbstractPermutationTester {

	@Override
	protected PermutationGenerator getGenerator( int[] indices ) {
		return new JohnsonTrotterPermutationGenerator( indices );
	}

}
