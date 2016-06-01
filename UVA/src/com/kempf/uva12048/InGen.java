package com.kempf.uva12048;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Random;

import com.kempf.uva12048.Main.DeltaThetaWithPivotPointComparator;
import com.kempf.uva12048.Main.Point;

public class InGen {
	private static final int CASES = 5;
	private static Random randy = new Random( System.currentTimeMillis() );

	public static void main( String[] args ) {
		System.out.println( CASES );

		for ( int i = 0; i < CASES; ++i ) {
			int P = intInRange( 500, 1000 );
			System.out.println( P );
			List<Point> ps = ps( P );

			Point pivot = ps.remove( 0 );
			Collections.sort( ps, new DeltaThetaWithPivotPointComparator( pivot ) );
			System.out.println( pivot.getX() + " " + pivot.getY() );
			for ( Point p : ps ) {
				System.out.println( p.getX() + " " + p.getY() );
			}

			int Q = intInRange( 500, 1000 );
			System.out.println( Q );
			for ( int q = 0; q < Q; ++q ) {
				Point p = p( 2000 );
				System.out.println( p.getX() + " " + p.getY() );
			}
		}
	}

	private static List<Point> ps( int P ) {
		List<Point> ps = new ArrayList<Point>();

		for ( int p = 0; p < P; ++p ) {
			ps.add( p( 1000 ) );
		}

		return ps;
	}

	private static Point p( int max ) {
		return new Point( intInRange( 0, max ), intInRange( 0, max ) );
	}

	private static int intInRange( int lo, int hi ) {
		return randy.nextInt( hi - lo + 1 ) + lo;
	}

}
