package com.kempf.uva11473;

import org.junit.Test;

import com.kempf.uva11473.Main.Point;
import com.kempf.uva11473.Main.RoadSegment;

/**
 * @author anacharsis
 * @since Jun 28, 2016
 */

public class TestMain {

	@Test
	public void testMid() {
		RoadSegment seg = new RoadSegment( new Point( 0, 0 ), new Point( 10, 10 ) );
		Point online = seg.pointAt( 3.33 );
		System.out.println( online.x + " " + online.y );

		online = seg.pointAt( 5.6568542494923801952067548968388 );
		System.out.println( online.x + " " + online.y );

		online = seg.pointAt( 0 );
		System.out.println( online.x + " " + online.y );
	}
}
