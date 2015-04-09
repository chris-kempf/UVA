package com.kempf.uva732;

import java.util.ArrayList;
import java.util.List;

public class TestLoop {

	public static void main( String[] args ) {
		List<Integer> is = new ArrayList<Integer>();
		int loops = 16000000;
		
		for ( int i = 0; i < loops; ++i ) {
			is.add( i );
		}

		long s = System.currentTimeMillis();
		long sum = 0;
		for ( int i = 0; i < loops; ++i ) {
			sum ^= i;
		}

		long e = System.currentTimeMillis();
		System.out.println( e - s );

		s = System.currentTimeMillis();
		for ( int i : is ) {
			sum ^= i;
		}
		e = System.currentTimeMillis();
		System.out.println( e - s );

	}

}
