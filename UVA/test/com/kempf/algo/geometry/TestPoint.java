package com.kempf.algo.geometry;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Random;

import junit.framework.TestCase;

public class TestPoint extends TestCase {

	public void testPolarSort() {
		Random randy = new Random( System.currentTimeMillis() );
		List<Point> points = new ArrayList<Point>( 100 );

		for ( int i = 0; i < 10; ++i ) {
			points.add( new Point( randy.nextInt( 20 ) - 10, randy.nextInt( 20 ) - 10 ) );
		}

		System.out.println( points.get( 0 ) );
		Collections.sort( points, new DeltaThetaWithPivotPointComparator( points.get( 0 ) ) );
		for ( Point point : points ) {
			System.out.println( point );
		}
	}
}
