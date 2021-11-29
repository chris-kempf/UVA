package com.kempf.uva11786;

import static org.junit.Assert.assertEquals;

import org.junit.Test;

import com.kempf.uva11786.Main.Delta;
import com.kempf.uva11786.Main.Topography;

public class MainTest {

	@Test
	public void testTopologyDelta() {
		Topography t = new Topography( "__///" );

		assertEquals( Delta.Flat, t.getDelta( 0 ) );
		assertEquals( Delta.Flat, t.getDelta( 1 ) );
		assertEquals( Delta.Up, t.getDelta( 2 ) );
		assertEquals( Delta.Up, t.getDelta( 3 ) );
		assertEquals( Delta.Up, t.getDelta( 4 ) );

		t = new Topography( "\\\\\\" );
		assertEquals( Delta.Down, t.getDelta( 0 ) );
		assertEquals( Delta.Down, t.getDelta( 1 ) );
		assertEquals( Delta.Down, t.getDelta( 2 ) );
	}

	@Test
	public void testTopology() {
		Topography t = new Topography( "__///" );

		assertEquals( 0, t.getElevation( 0 ) );
		assertEquals( 0, t.getElevation( 1 ) );
		assertEquals( 0, t.getElevation( 2 ) );
		assertEquals( 1, t.getElevation( 3 ) );
		assertEquals( 2, t.getElevation( 4 ) );
		assertEquals( 3, t.getElevation( 5 ) );

		t = new Topography( "\\\\////" );
		assertEquals( 2, t.getElevation( 0 ) );
		assertEquals( 1, t.getElevation( 1 ) );
		assertEquals( 0, t.getElevation( 2 ) );
		assertEquals( 1, t.getElevation( 3 ) );
		assertEquals( 2, t.getElevation( 4 ) );
		assertEquals( 3, t.getElevation( 5 ) );
	}

	@Test
	public void testTopologyElevation() {
		Topography t = new Topography( "\\\\\\///" );

		int elevation = t.getElevation( 0 );
		assertEquals( 3, elevation );
		assertEquals( 6, t.getNextXAtElevation( elevation, 0 ) );
	}

	@Test
	public void testArea1() {
		Topography t = new Topography( "\\\\\\///" );

		int area = t.getArea( 0 );
		assertEquals( 5, area );

		area += t.getArea( 1 );
		assertEquals( 8, area );

		area += t.getArea( 2 );
		assertEquals( 9, area );

		area += t.getArea( 3 );
		area += t.getArea( 4 );
		area += t.getArea( 5 );
		assertEquals( 9, area );
	}

	@Test
	public void testArea2() {
		Topography t = new Topography( "/////" );

		int area = t.getArea( 0 );
		area += t.getArea( 1 );
		area += t.getArea( 2 );
		area += t.getArea( 3 );
		area += t.getArea( 4 );

		assertEquals( 0, area );
	}

}
