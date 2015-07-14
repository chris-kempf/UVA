package com.kempf.algo.data;

public class ResizingArray<T> {
	private static final int DEFAULT_SZ = 32;

	private T[] array;
	private int sz;

	public ResizingArray() {
		this( DEFAULT_SZ );
	}

	@SuppressWarnings("unchecked")
	public ResizingArray( int size ) {
		array = (T[]) new Object[ size ];
	}

	public void add( T object ) {
		if ( sz == array.length ) {
			doubleBacking();
		}

		array[sz++] = object;
	}

	public int size() {
		return sz;
	}

	public T get( int idx ) {
		return array[idx];
	}

	@SuppressWarnings("unchecked")
	private void doubleBacking() {
		T[] doubled = (T[]) new Object[ array.length * 2 ];
		System.arraycopy( array, 0, doubled, 0, array.length );
		array = doubled;
	}

}
