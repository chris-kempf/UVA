package com.kempf.uva11003;

import org.junit.Test;

public class TestMain {

	@Test
	public void testRawRecursion() {
		Main2 main = new Main2();
		main.weights = new int[] { 19, 7, 5, 6, 1 };
		main.maxLoads = new int[] { 15, 13, 7, 8, 2 };
		main.N = main.weights.length;

		for ( int i = 0; i < main.N; ++i ) {
			int stack = 1 + main.stack( i + 1, main.maxLoads[i] );

			System.out.println( i + ": " + stack );
		}
	}
}
