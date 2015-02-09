package com.kempf.uva107;

import java.io.IOException;
import java.util.StringTokenizer;

class MainOriginal {

	void solve() {
		String input;
		StringTokenizer data;

		while ( ( input = MainOriginal.readln( 255 ) ) != null ) {
			data = new StringTokenizer( input );
			int heightFirst = Integer.parseInt( data.nextToken() );
			int workers = Integer.parseInt( data.nextToken() );

			if ( heightFirst == 0 && workers == 0 ) {
				return;
			}

			solveHat3( heightFirst, workers );
		}
	}

	private void solveHat3( int heightInitialCat, int workers ) {
		if ( heightInitialCat - workers == 1 ) {
			System.out.println( 1 + " " + heightInitialCat + workers );
			return;
		}

		if ( workers == 1 ) {
			calc( heightInitialCat - 1, 1, heightInitialCat, workers );
			return;
		}
		
		int testLimit = (int) Math.sqrt( Math.max( heightInitialCat, workers ) ) + 1;

		for ( int n = 1; n <= testLimit; ++n ) {
			long w = 1;
			long h = 1;

			for ( int k = 0; k < 31; ++k ) {
				if ( k == 0 ) {
					w = 1;
					h = 1;
				} else {
					w *= n;
					h *= ( n + 1 );
				}

				if ( h > heightInitialCat ) {
					break;
				}

				if ( h == heightInitialCat && workers == w ) {
					calc( n, k, heightInitialCat, workers );
					return;
				}
			}
		}
	}

	private void solveHat2( int heightInitialCat, int workers ) {
		int testLimit = (int) Math.sqrt( Math.max( heightInitialCat, workers ) ) + 1;

		for ( int n = 1; n <= testLimit; ++n ) {
			for ( int k = 0; k < 31; ++k ) {
				long works = (long) Math.pow( n, k );
				long height = (long) Math.pow( n + 1, k );

				if ( height > heightInitialCat ) {
					break;
				}

				if ( height == heightInitialCat && workers == works ) {
					calc( n, k, heightInitialCat, workers );
					return;
				}
			}
		}
	}

	private void calc( int n, int k, int initialHeight, int workers ) {
		int totalHeight = initialHeight;
		int curHeight = initialHeight;
		int nonWorker = initialHeight > 1 ? 1 : 0;

		int catsForRound = 1;
		while ( curHeight > 1 ) {
			int roundHeight = curHeight / ( n + 1 );
			catsForRound *= n;

			totalHeight += roundHeight * catsForRound;

			if ( roundHeight > 1 ) {
				nonWorker += catsForRound;
			}

			curHeight = roundHeight;
		}

		System.out.println( nonWorker + " " + totalHeight );
	}

	private void solveHat( int heightInitialCat, int workers ) {
		int maxN = (int) Math.sqrt( workers );

		for ( int n = 0; n <= maxN; ++n ) {
			for ( int x = 0; x < 32; ++x ) {
				long height = (long) Math.pow( n + 1, x );
				long cats = (long) Math.pow( n, x );

				if ( heightInitialCat == height && workers == cats ) {
					computeAndPrint( n, x, workers, heightInitialCat );
				}
			}
		}
	}

	private void computeAndPrint( int n, int x, int workers, int heightInitialCat ) {
		int totalHeight = workers;
		int totalCat = 1;
		int rn = n;
		int rn1 = ( n + 1 );

		for ( int r = 1; r <= x; ++r ) {
			totalCat += rn;
			rn *= n;
		}

		for ( int r = 1; r <= x; ++r ) {

		}

		System.out.println( totalCat - workers + " " + totalHeight );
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
		MainOriginal myWork = new MainOriginal();
		myWork.solve();
	}

}
