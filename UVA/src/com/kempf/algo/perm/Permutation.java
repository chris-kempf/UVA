package com.kempf.algo.perm;

import java.util.Arrays;

import com.kempf.algo.perm.JohnsonTrotterPermutationGenerator.DirectedInteger;

/**
 * @author a140368 
 * born on - Feb 4, 2015
 */

public class Permutation {
	private final int[] permIndices;
	private DirectedInteger[] directed;

	public Permutation( int[] permIndices ) {
		this( permIndices, null );
	}

	public Permutation( int[] permIndices, DirectedInteger[] directed ) {
		this.permIndices = permIndices;
		this.directed = directed;
	}

	public int[] getPermIndices() {
		return permIndices;
	}

	@Override
	public String toString() {
		return "Permutation [permIndices=" + Arrays.toString( permIndices ) + ", directed=" + Arrays.toString( directed ) + "]";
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
