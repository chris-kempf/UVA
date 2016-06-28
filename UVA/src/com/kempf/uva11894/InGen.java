package com.kempf.uva11894;

import java.util.ArrayList;
import java.util.List;
import java.util.Random;

import com.kempf.uva11894.Main.Point;

public class InGen {
	private static final int CASES = 20;
	private static Random randy = new Random( System.currentTimeMillis() );

	public static void main( String[] args ) {
		System.out.println( CASES );

		for ( int i = 0; i < CASES; ++i ) {
			int P = intInRange( 100, 5000 );
			System.out.println( P );

			List<Point> ps = new ArrayList<Point>();
			for ( int p = 0; p < P; ++p ) {
				Point pt = new Point( intInRange( -750, 750 ), intInRange( -750, 750 ) );
				ps.add( pt );
				System.out.println( pt.x + " " + pt.y );
			}

			Point offset = new Point( intInRange( -100, 100 ), intInRange( -100, 100 ) );
			for ( Point p : ps ) {
				if ( i % 2 == 0 ) {
					Point rot = p.rotate90().rotate90();
					System.out.println( offset.x + rot.x + " " + ( offset.y + rot.y ) );
				} else {
					System.out.println( intInRange( -750, 750 ) + " " + intInRange( -750, 750 ) );
				}
			}
		}
	}

	private static int intInRange( int lo, int hi ) {
		return randy.nextInt( hi - lo + 1 ) + lo;
	}

}
