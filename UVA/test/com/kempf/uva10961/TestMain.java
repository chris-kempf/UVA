package com.kempf.uva10961;

import junit.framework.TestCase;

import com.kempf.uva10961.Main.Bearing;
import com.kempf.uva10961.Main.Location;
import com.kempf.uva10961.Main.PathSegment;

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

	public void testDistance() {
		Location loc = new Location( 1, 10 );
		Location other = new Location( 20, 10 );
		assertEquals( 19, loc.distance( other ) );

		other = new Location( 1, 567 );
		assertEquals( 557, loc.distance( other ) );
	}

	public void testSegment() {
		Location start = new Location( 1, 10 );
		Location end = new Location( 6, 10 );
		PathSegment segment = new PathSegment( start, end, 5 );
		assertEquals( 10, segment.endTime );
		assertEquals( Bearing.South, segment.bearing );
	}

	public void testSegmentTimeOverlap() {
		Location start = new Location( 1, 10 );
		Location end = new Location( 6, 10 );
		PathSegment one = new PathSegment( start, end, 5 );
		PathSegment two = new PathSegment( start, end, 7 );

		assertTrue( one.timeOverlap( two ) );

		two = new PathSegment( start, end, 10 );
		assertTrue( one.timeOverlap( two ) );

		two = new PathSegment( start, end, 11 );
		assertFalse( one.timeOverlap( two ) );
	}

//	public void testCrossingSegmentOverlapTimeAndSpace() {
//		Location start1 = new Location( 1, 10 );
//		Location end1 = new Location( 6, 10 );
//		PathSegment one = new PathSegment( start1, end1, 5 );
//
//		Location start2 = new Location( 3, 7 );
//		Location end2 = new Location( 3, 13 );
//
//		PathSegment two = new PathSegment( start2, end2, 4 );
//		assertTrue( one.intersectionTime( two ) );
//	}
//
//	public void testCrossingSegmentOverlapSpace1() {
//		Location start1 = new Location( 1, 10 );
//		Location end1 = new Location( 6, 10 );
//		PathSegment one = new PathSegment( start1, end1, 5 );
//
//		Location start2 = new Location( 3, 7 );
//		Location end2 = new Location( 3, 13 );
//		PathSegment two = new PathSegment( start2, end2, 6 );
//
//		assertFalse( one.intersectionTime( two ) );
//	}
//
//	public void testCrossingSegmentOverlapSpace2() {
//		Location start1 = new Location( 2, 3 );
//		Location end1 = new Location( 6, 3 );
//		PathSegment one = new PathSegment( start1, end1, 5 );
//
//		Location start2 = new Location( 4, 4 );
//		Location end2 = new Location( 4, 1 );
//		PathSegment two = new PathSegment( start2, end2, 6 );
//
//		assertTrue( one.intersectionTime( two ) );
//	}
//
//	public void testSameLineNorthSouthIntersection() {
//		Location start1 = new Location( 1, 10 );
//		Location end1 = new Location( 6, 10 );
//		PathSegment one = new PathSegment( start1, end1, 5 );
//
//		Location start2 = new Location( 1, 10 );
//		Location end2 = new Location( 6, 10 );
//		PathSegment two = new PathSegment( start2, end2, 5 );
//
//		assertTrue( one.intersectionTime( two ) );
//	}
//
//	public void testSameLineNorthSouthIntersection2() {
//		Location start1 = new Location( 1, 10 );
//		Location end1 = new Location( 6, 10 );
//		PathSegment one = new PathSegment( start1, end1, 5 );
//
//		Location start2 = new Location( 4, 10 );
//		Location end2 = new Location( 1, 10 );
//		PathSegment two = new PathSegment( start2, end2, 5 );
//
//		assertTrue( two.intersectionTime( one ) );
//	}
//
//	public void testCollinear() {
//		Location B = new Location( 1, 10 );
//		Location C = new Location( 6, 10 );
//
//		Location A = new Location( 4, 10 );
//		assertTrue( A.collinear( B, C ) );
//
//		A = new Location( 45, 10 );
//		assertTrue( A.collinear( B, C ) );
//
//		A = new Location( 1000000000, 10 );
//		assertTrue( A.collinear( B, C ) );
//
//		A = new Location( 1000000000, 11 );
//		assertFalse( A.collinear( B, C ) );
//	}
}
