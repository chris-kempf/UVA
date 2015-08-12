package com.kempf.algo.data;

public class ResizingIntArray {
	private static final int DEFAULT_SZ = 32;

	private int[] array;
	private int sz;

	public ResizingIntArray() {
		this( DEFAULT_SZ );
	}

	public ResizingIntArray( int size ) {
		array = new int[ size ];
	}

	public void add( int i ) {
		if ( sz == array.length ) {
			doubleBacking();
		}

		array[sz++] = i;
	}

	public int size() {
		return sz;
	}

	public int get( int idx ) {
		return array[idx];
	}

	private void doubleBacking() {
		int[] doubled = new int[ array.length * 2 ];
		System.arraycopy( array, 0, doubled, 0, array.length );
		array = doubled;
	}
}
