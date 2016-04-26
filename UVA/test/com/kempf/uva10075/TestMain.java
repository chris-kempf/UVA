package com.kempf.uva10075;

import static org.junit.Assert.*;

import org.junit.Test;

import com.kempf.uva10075.Main.Airport;

public class TestMain {

	@Test
	public void testLatitudeMath() {
		Airport a = new Airport( 23.98, -1 );
		Airport b = new Airport( 45.98, -1 );

		assertEquals( 22.0, a.shortestLatitudeDelta( b ), 1e-8 );

		a = new Airport( -23.98, -1 );
		b = new Airport( -45.98, -1 );
		assertEquals( 22.0, a.shortestLatitudeDelta( b ), 1e-8 );

		a = new Airport( -12.0, -1 );
		b = new Airport( 12, -1 );
		assertEquals( 24.0, a.shortestLatitudeDelta( b ), 1e-8 );

		a = new Airport( -85.0, -1 );
		b = new Airport( 85, -1 );
		assertEquals( 170.0, a.shortestLatitudeDelta( b ), 1e-8 );
	}

	@Test
	public void testLongitudeMath() {
		Airport a = new Airport( 23.98, 6 );
		Airport b = new Airport( 45.98, -6 );
		assertEquals( 12.0, a.shortestLongitudeDelta( b ), 1e-8 );

		a = new Airport( -23.98, -90 );
		b = new Airport( -45.98, 90 );
		assertEquals( 180.0, a.shortestLongitudeDelta( b ), 1e-8 );

		a = new Airport( -12.0, -180 );
		b = new Airport( 12, 180 );
		assertEquals( 0.0, a.shortestLongitudeDelta( b ), 1e-8 );

		a = new Airport( -85.0, 90.0 );
		b = new Airport( 85, -90.0 );
		assertEquals( 180.0, a.shortestLongitudeDelta( b ), 1e-8 );

		a = new Airport( -85.0, 135.0 );
		b = new Airport( 85, -135.0 );
		assertEquals( 90.0, a.shortestLongitudeDelta( b ), 1e-8 );
	}

	@Test
	public void testDist() {
		Airport a = new Airport( 23.8500, 90.4000 );
		Airport b = new Airport( 22.2500, 91.8333 );
		System.out.println( a.shortestLatitudeDelta( b ) );
		System.out.println( a.shortestLongitudeDelta( b ) );

		System.out.println( a.dist( b ) );
	}
}
