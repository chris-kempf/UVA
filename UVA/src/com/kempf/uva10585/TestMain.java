package com.kempf.uva10585;

import static org.junit.Assert.assertEquals;

import org.junit.Test;

import com.kempf.uva10585.Main.Point;
import com.kempf.uva10585.Main.Point.Quadrant;

/**
 * @author anacharsis
 * @since Jun 23, 2016
 */

public class TestMain {

	@Test
	public void testPolar() {
		assertEquals( Quadrant.II, Quadrant.fromCoords( -1, 0 ) );

		Point p = Point.doublePoint( -1, 0 );
		assertEquals( Math.PI, p.theta, 1e-8 );
	}

	@Test
	public void testReflect180() {
		assertEquals( Quadrant.III, Quadrant.fromCoords( -2, -2 ) );

		Point p = Point.doublePoint( -2, -2 );
		Point ref = Point.reflect180( p );
		assertEquals( 2.0, ref.x, 1e-8 );
		assertEquals( 2.0, ref.y, 1e-8 );

		p = Point.doublePoint( 0, -20 );
		ref = Point.reflect180( p );
		assertEquals( 0, ref.x, 1e-8 );
	}

	public void testEquals() {
		Point p1 = Point.doublePoint( -2, -2 );
		Point p2 = Point.doublePoint( -2, -2 );

		assertEquals( p1, p2 );
	}

}
