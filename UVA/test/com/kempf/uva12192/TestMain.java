package com.kempf.uva12192;

import java.util.Arrays;

import org.junit.Test;

public class TestMain {

	@Test
	public void bs1() {
		int[] arr = new int[] { 1, 5, 56 };

		int idx = Arrays.binarySearch( arr, 2 );
		int insertion = -( idx + 1 );
		System.out.println( insertion );

		idx = Arrays.binarySearch( arr, 57 );
		insertion = -( idx + 1 );
		System.out.println( insertion );
	}

}
