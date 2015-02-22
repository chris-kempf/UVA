package com.kempf.uva107;

import java.io.IOException;
import java.util.StringTokenizer;

class Main {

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
				//				solve( heightFirst, workers );
				solve2( heightFirst, workers );
			}
		}
	}

	private void solve3( int heightFirst, int workers ) {
		int possible = Math.max( heightFirst, workers );

		while ( heightFirst % ( possible + 1 ) != 0 && workers % possible != 0 ) {

		}
	}

	private void solve2( int heightFirst, int workers ) {
		for ( double nExp = 0; nExp < 32; ++nExp ) {
			int N = (int) ( nExp < 1.0 ? 1 : Math.pow( workers, 1.0 / nExp ) );

			for ( double n1Exp = 0; n1Exp < 32; ++n1Exp ) {
				int Np1 = (int) ( n1Exp < 1.0 ? 1 : Math.pow( heightFirst, 1.0 / n1Exp ) );

				if ( N + 1 == Np1 ) {
					computeResults( N, heightFirst, workers );
					return;
				}
			}
		}
	}

	private void solve( int heightFirst, int workers ) {
		for ( int N = 1;; ++N ) {
			if ( workers == 1 ) {
				computeResults( N, heightFirst, workers );
				return;
			} else {
				if ( done( N, heightFirst, workers ) ) {
					computeResultsMoreThan1Worker( N, heightFirst, workers );
					return;
				}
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

	private static int getN( int height, int workers ) {
		int N = Math.max( height, workers );

		while ( true ) {
			if ( N % workers == 0 && height % ( N + 1 ) == 0 ) {
				return N;
			}

		}
	}

	private void computeResultsMoreThan1Worker( int N, int heightFirst, int workers ) {
		long totalHeight = heightFirst;
		long currentHeight = heightFirst;
		long totalCats = 1;
		long catsForRound = 1;

		while ( catsForRound != workers ) {
			catsForRound *= N;

			if ( catsForRound != workers ) {
				totalCats += catsForRound;
			}

			currentHeight /= ( N + 1 );
			totalHeight += currentHeight * catsForRound;
		}

		System.out.println( totalCats + " " + totalHeight );
	}

	private boolean done( int N, int height, int workers ) {
		int nPlus1 = N + 1;

		while ( height > 1 && workers > 1 ) {
			if ( height % nPlus1 != 0 && workers % N != 0 ) {
				return false;
			}

			height /= nPlus1;
			workers /= N;

			if ( height == 1 && workers == 1 ) {
				return true;
			}
		}

		return false;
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
