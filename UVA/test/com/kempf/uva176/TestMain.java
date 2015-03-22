package com.kempf.uva176;

import junit.framework.TestCase;

import com.kempf.uva176.Main.Address;
import com.kempf.uva176.Main.Direction;
import com.kempf.uva176.Main.Intersection;
import com.kempf.uva176.Main.Obstacle;
import com.kempf.uva176.Main.ObstacleManager;
import com.kempf.uva176.Main.RoadName;
import com.kempf.uva176.Main.RoadType;

public class TestMain extends TestCase {

	public void testObstacleCreation() {
		Obstacle obs1 = new Obstacle( 3244, 3899 );

		assertEquals( 3244, obs1.getStartAddress() );
		assertEquals( 3899, obs1.getEndAddress() );

		Obstacle obs2 = new Obstacle( 3899, 3244 );
		assertEquals( 3244, obs2.getStartAddress() );
		assertEquals( 3899, obs2.getEndAddress() );
	}

	public void testObstacleBlockage() {
		Obstacle obs1 = new Obstacle( 3244, 3899 );

		assertTrue( obs1.addressBlocked( 3300 ) );
		assertTrue( obs1.addressBlocked( 3400 ) );
		assertTrue( obs1.addressBlocked( 3244 ) );
		assertTrue( obs1.addressBlocked( 3899 ) );
	}

	public void testObstacleManagerOnIntersectionAndAddresses() {
		ObstacleManager manager = loadManager();

		Intersection start = new Intersection( "S17", "A13" );
		Address goal = new Address( RoadName.fromDesc( "S17" ), 1328 );
		assertFalse( manager.canReachAddressFromIntersection( start, goal ) );

		start = new Intersection( "S17", "A14" );
		assertTrue( manager.canReachAddressFromIntersection( start, goal ) );
		assertFalse( manager.canReachAddressFromIntersection( start, new Address( RoadName.fromDesc( "S17" ), 1326 ) ) );
	}

	public void testObstacleManagerOnStreets() {
		ObstacleManager manager = loadManager();

		Intersection start = new Intersection( RoadName.fromDesc( "S16" ), RoadName.fromDesc( "A13" ) );
		Intersection east = Intersection.nextInDirection( start, Direction.East );
		assertFalse( manager.canReachIntersectionFromIntersection( start, east ) );
		assertTrue( manager.canReachIntersectionFromIntersection( start, Intersection.nextInDirection( start, Direction.West ) ) );

		start = new Intersection( RoadName.fromDesc( "S16" ), RoadName.fromDesc( "A11" ) );
		Intersection west = Intersection.nextInDirection( start, Direction.West );
		assertFalse( manager.canReachIntersectionFromIntersection( start, east ) );
		assertTrue( manager.canReachIntersectionFromIntersection( start, Intersection.nextInDirection( start, Direction.East ) ) );

		start = new Intersection( "S17", "A14" );
		east = Intersection.nextInDirection( start, Direction.East );
		assertFalse( manager.canReachIntersectionFromIntersection( start, east ) );

		start = new Intersection( "S17", "A13" );
		west = Intersection.nextInDirection( start, Direction.West );
		assertFalse( manager.canReachIntersectionFromIntersection( start, west ) );

		east = Intersection.nextInDirection( start, Direction.East );
		assertFalse( manager.canReachIntersectionFromIntersection( start, east ) );

		start = new Intersection( "S18", "A33" );
		assertTrue( manager.canReachIntersectionFromIntersection( start, Intersection.nextInDirection( start, Direction.East ) ) );
		assertTrue( manager.canReachIntersectionFromIntersection( start, Intersection.nextInDirection( start, Direction.West ) ) );
	}

	public void testRoadName() {
		RoadName name1 = RoadName.fromDesc( "A23" );
		assertEquals( RoadType.Avenue, name1.getRoadType() );
		assertEquals( 23, name1.getRoadNum() );

		RoadName name2 = RoadName.fromDesc( "S49" );
		assertEquals( RoadType.Street, name2.getRoadType() );
		assertEquals( 49, name2.getRoadNum() );

		RoadName name3 = RoadName.fromDesc( "S456" );
		assertFalse( name3.isValid() );

		RoadName name4 = RoadName.fromDesc( "F456" );
		assertFalse( name4.isValid() );
	}

	public void testAveDirectionChanges() {
		RoadName ave1 = RoadName.fromDesc( "A23" );
		RoadName west = RoadName.next( ave1, Direction.West );
		RoadName east = RoadName.next( ave1, Direction.East );

		assertEquals( 24, west.getRoadNum() );
		assertEquals( 22, east.getRoadNum() );

		RoadName north = RoadName.next( ave1, Direction.North );
		RoadName south = RoadName.next( ave1, Direction.South );

		assertEquals( 23, north.getRoadNum() );
		assertEquals( 23, south.getRoadNum() );
	}

	public void testRoadChangesOffGrid() {
		RoadName ave1 = RoadName.fromDesc( "A49" );
		RoadName west = RoadName.next( ave1, Direction.West );
		assertFalse( west.isValid() );

		RoadName ave2 = RoadName.fromArgs( RoadType.Avenue, 0 );
		RoadName east = RoadName.next( ave2, Direction.East );
		assertFalse( east.isValid() );

		RoadName st1 = RoadName.fromArgs( RoadType.Street, 0 );
		RoadName north = RoadName.next( st1, Direction.North );
		assertFalse( north.isValid() );

		RoadName st2 = RoadName.fromArgs( RoadType.Street, 49 );
		RoadName south = RoadName.next( st2, Direction.South );
		assertFalse( south.isValid() );
	}

	public void testIntersection() {
		RoadName ave1 = RoadName.fromArgs( RoadType.Avenue, 22 );
		RoadName st1 = RoadName.fromArgs( RoadType.Street, 34 );
		Intersection intersection = new Intersection( st1, ave1 );

		Intersection south = Intersection.nextInDirection( intersection, Direction.South );
		assertEquals( RoadName.fromArgs( RoadType.Street, 35 ), south.getStreet() );
		assertEquals( RoadName.fromArgs( RoadType.Avenue, 22 ), south.getAve() );

		Intersection north = Intersection.nextInDirection( intersection, Direction.North );
		assertEquals( RoadName.fromArgs( RoadType.Street, 33 ), north.getStreet() );
		assertEquals( RoadName.fromArgs( RoadType.Avenue, 22 ), north.getAve() );

		Intersection east = Intersection.nextInDirection( intersection, Direction.East );
		assertEquals( RoadName.fromArgs( RoadType.Street, 34 ), east.getStreet() );
		assertEquals( RoadName.fromArgs( RoadType.Avenue, 21 ), east.getAve() );

		Intersection west = Intersection.nextInDirection( intersection, Direction.West );
		assertEquals( RoadName.fromArgs( RoadType.Street, 34 ), west.getStreet() );
		assertEquals( RoadName.fromArgs( RoadType.Avenue, 23 ), west.getAve() );
	}

	public void testAddressDistToIntersectionByDir() {
		Address address = new Address( RoadName.fromArgs( RoadType.Street, 35 ), 2403 );
		assertEquals( 1, address.distanceToIntersection( Direction.East ) );
		assertEquals( 48, address.distanceToIntersection( Direction.West ) );

		address = new Address( RoadName.fromArgs( RoadType.Avenue, 10 ), 1599 );
		assertEquals( 0, address.distanceToIntersection( Direction.South ) );
		assertEquals( 49, address.distanceToIntersection( Direction.North ) );
	}

	public void testAddressDistToIntersectionByInt() {
		Address address = new Address( RoadName.fromArgs( RoadType.Street, 35 ), 2403 );
		Intersection intersection = new Intersection( RoadName.fromArgs( RoadType.Street, 35 ), RoadName.fromArgs( RoadType.Avenue, 49 ) );
		assertEquals( 2497, address.distanceToIntersection( intersection ) );

		address = new Address( RoadName.fromArgs( RoadType.Avenue, 4 ), 2403 );
		intersection = new Intersection( RoadName.fromArgs( RoadType.Street, 1 ), RoadName.fromArgs( RoadType.Avenue, 4 ) );
		assertEquals( 2303, address.distanceToIntersection( intersection ) );

		intersection = new Intersection( RoadName.fromArgs( RoadType.Street, 24 ), RoadName.fromArgs( RoadType.Avenue, 34 ) );
		assertEquals( Address.NO_SIMPLE_PATH, address.distanceToIntersection( intersection ) );
	}

	private ObstacleManager loadManager() {
		ObstacleManager manager = new ObstacleManager();

		manager.addObstacle( "A11 1612 1720" );
		manager.addObstacle( "A12 1508 1636" );
		manager.addObstacle( "S16 1152 1250" );
		manager.addObstacle( "S17 1048 1134" );
		manager.addObstacle( "S17 1272 1326" );

		return manager;
	}
}
