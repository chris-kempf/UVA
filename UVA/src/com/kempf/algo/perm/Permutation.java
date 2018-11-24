package com.kempf.algo.perm;

import java.util.Arrays;

/**
 * @author anacharsis 
 * born on - Feb 4, 2015
 */

public class Permutation {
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
