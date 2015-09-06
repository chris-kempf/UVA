package com.kempf.uva10961;

import junit.framework.TestCase;

import com.kempf.uva10961.Main.Bearing;
import com.kempf.uva10961.Main.Location;

public class TestMain extends TestCase {

	public void testDir() {
		Location a = new Location( 1, 1 );
		assertEquals( Bearing.East, Bearing.bearing( a, new Location( 1, 10 ) ) );
		assertEquals( Bearing.South, Bearing.bearing( a, new Location( 25, 1 ) ) );

		Location b = new Location( 20, 20 );
		assertEquals( Bearing.West, Bearing.bearing( b, new Location( 20, 10 ) ) );
		assertEquals( Bearing.North, Bearing.bearing( b, new Location( 1, 20 ) ) );

		assertEquals( Bearing.None, Bearing.bearing( b, new Location( 20, 20 ) ) );
	}

}
