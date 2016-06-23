package com.kempf.uva10585;

import static org.junit.Assert.assertEquals;

import org.junit.Test;

import com.kempf.uva10585.Main.Point;
import com.kempf.uva10585.Main2.Point.Quadrant;

public class TestMain {

	@Test
	public void testQuad() {
		assertEquals( Quadrant.I, Quadrant.fromCoords( 2, 4 ) );
		assertEquals( Quadrant.II, Quadrant.fromCoords( -2, 4 ) );
		assertEquals( Quadrant.III, Quadrant.fromCoords( -2, -4 ) );
		assertEquals( Quadrant.IV, Quadrant.fromCoords( 2, -4 ) );

		assertEquals( Quadrant.I, Quadrant.fromCoords( 2, 0 ) );
		assertEquals( Quadrant.I, Quadrant.fromCoords( 0, 0 ) );
		assertEquals( Quadrant.II, Quadrant.fromCoords( -2, 0 ) );
		assertEquals( Quadrant.IV, Quadrant.fromCoords( 0, -4 ) );
	}

	@Test
	public void testReflect() {
		Point p = new Point( 10, 5 );
		Point p180 = Point.reflect180( p );
		
		System.out.println( p180.x + "," + p180.y );
		
		p = new Point( 1, 1 );
		p180 = Point.reflect180( p );
		System.out.println( p180.x + "," + p180.y );
	}

	@Test
	public void testPolarSort1() {
		//		List<Point> pts = new ArrayList<Point>();
		//		pts.add( new Point( 1, 7 ) );
		//		pts.add( new Point( 4, 5 ) );
		//		pts.add( new Point( -5, -3 ) );
		//
		//		PolarComparator comp = new PolarComparator( new Point( 5, -3 ) );
		//		Collections.sort( pts, comp );
		//
		//		assertEquals( 4, pts.get( 0 ).x );
		//		assertEquals( -3, pts.get( 2 ).y );
		//		assertEquals( 1, pts.get( 1 ).x );
	}

	@Test
	public void testPolarSort2() {
		//		List<Point> pts = new ArrayList<Point>();
		//		pts.add( new Point( 5, 7 ) );
		//		pts.add( new Point( -5, -3 ) );
		//		pts.add( new Point( -28, -3 ) );
		//
		//		PolarComparator comp = new PolarComparator( new Point( 5, -3 ) );
		//		Collections.sort( pts, comp );
		//
		//		assertEquals( 5, pts.get( 0 ).x );
		//		assertEquals( -5, pts.get( 2 ).x );
		//		assertEquals( -28, pts.get( 1 ).x );
	}
}
