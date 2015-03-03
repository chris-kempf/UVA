package com.kempf.uva107;

import java.io.IOException;
import java.util.StringTokenizer;

class Main {
	private static final double EPS = 0.000000001;

	void solve() {
		String input;
		StringTokenizer data;

		while ( ( input = Main.readln( 255 ) ) != null ) {
			data = new StringTokenizer( input );
			int heightFirst = Integer.parseInt( data.nextToken() );
			int workers = Integer.parseInt( data.nextToken() );

			if ( heightFirst == 0 && workers == 0 ) {
				return;
			}

			if ( heightFirst == 1 && workers == 1 ) {
				System.out.println( "0 1 " );
			} else {
				lastStandOfSuess2( heightFirst, workers );
			}
		}
	}

	private void lastStandOfSuess2( int height, int workers ) {
		int maxN = Math.max( height, workers );

		int left = 0;
		int N = maxN / 2;
		int right = maxN;

		BinarySearchStep step = BinarySearchStep.Start;
		while ( ( step = checkN( N, height, workers ) ) != BinarySearchStep.Middle ) {
			if ( step == BinarySearchStep.Left ) {
				right = N;
				N = ( left + right ) / 2;
			} else {
				left = N;
				N = ( right + N ) / 2;
			}
		}
	}

	private BinarySearchStep checkN( int N, int height, int workers ) {
		int nPlus1 = N + 1;

		while ( height > 1 && workers > 1 ) {
			height /= nPlus1;
            workers /= N;
		}

		
		return BinarySearchStep.Left;
	}

	private void lastStandOfSuess( double height, double workers ) {
		for ( double k = 1; k < 31; ++k ) {
			double workerRoot = Math.pow( workers, 1.0 / k );
			int NFromWorkers = Math.abs( Math.round( workerRoot ) - workerRoot ) < EPS ? (int) Math.round( workerRoot ) : (int) workerRoot;
			double heightRoot = Math.pow( height, 1.0 / k );
			int NFromHeight = Math.abs( Math.round( heightRoot ) - heightRoot ) < EPS ? (int) Math.round( heightRoot ) - 1 : (int) heightRoot - 1;

			if ( NFromWorkers == NFromHeight ) {
				computeResults( NFromWorkers, (int) height, (int) workers );
				return;
			}
		}
	}

	private void computeResults( int N, int heightFirst, int workers ) {
		long totalHeight = heightFirst;
		long currentHeight = heightFirst;
		long totalCats = 1;
		long catsForRound = 1;

		while ( currentHeight > 1 ) {
			catsForRound *= N;

			currentHeight /= ( N + 1 );
			totalHeight += currentHeight * catsForRound;

			if ( currentHeight != 1 ) {
				totalCats += catsForRound;
			}
		}

		System.out.println( totalCats + " " + totalHeight );
	}

	private static enum BinarySearchStep {
		Left, Middle, Right, Start
	}

	static String readln( int maxLg ) {
		byte lin[] = new byte[ maxLg ];
		int lg = 0, car = -1;

		try {
			while ( lg < maxLg ) {
				car = System.in.read();
				if ( ( car < 0 ) || ( car == '\n' ) )
					break;
				lin[lg++] += car;
			}
		} catch ( IOException e ) {
			return ( null );
		}

		if ( ( car < 0 ) && ( lg == 0 ) )
			return ( null );
		return ( new String( lin, 0, lg ) );
	}

	public static void main( String args[] ) {
		Main myWork = new Main();
		myWork.solve();
	}

}
