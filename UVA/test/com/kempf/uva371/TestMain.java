package com.kempf.uva371;

import junit.framework.TestCase;

public class TestMain extends TestCase {

	public void testAck1() {
		Main main = new Main();

		System.out.println( main.ackerman( 10 ) );
		System.out.println( main.ackerman( 13 ) );
		System.out.println( main.ackerman( 14 ) );
		System.out.println( main.ackerman( 19 ) );
		System.out.println( main.ackerman( 32 ) );
		System.out.println( main.ackerman( 9 ) );
		System.out.println( main.ackerman( 18 ) );
		System.out.println( main.ackerman( 7 ) );
	}

	public void testAck2() {
		Main main = new Main();

		for ( int i = 1; i <= 20; ++i ) {
			if ( i == 18 ) {
				System.out.println( main.ackerman( 18 ) );
			} else {
				main.ackerman( i );
			}
		}
	}
}
