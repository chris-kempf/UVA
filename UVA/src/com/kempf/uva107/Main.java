package com.kempf.uva107;

import java.io.IOException;
import java.util.HashMap;
import java.util.Map;
import java.util.StringTokenizer;

class Main {

	void solve() {
		String input;
		StringTokenizer data;
		Map<CatKey, CatResults> catToResults = loadCatMap();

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
				CatKey key = new CatKey( heightFirst, workers );
				CatResults results = catToResults.get( key );
				System.out.println( results.totalCats + " " + results.totalHeight );
			}
		}
	}

	private Map<CatKey, CatResults> loadCatMap() {
		Map<CatKey, CatResults> catToN = new HashMap<CatKey, CatResults>();
		int heightLim = (int) Math.sqrt( Integer.MAX_VALUE );

		for ( int N = 2; N < heightLim; ++N ) {
			for ( int level = 1; level < 32; ++level ) {
				long heightInitial = (long) Math.pow( ( N + 1 ), level );
				long workers = (long) Math.pow( N, level );

				if ( heightInitial > Integer.MAX_VALUE ) {
					break;
				}
				//				if ( N == 6 && level == 3 ) {
				//
				//				}
				catToN.put( new CatKey( (int) heightInitial, (int) workers ), computeCatResults( level, (int) heightInitial, (int) workers ) );
			}
		}

		return catToN;
	}

	private CatResults computeCatResults( int N, int heightFirst, int workers ) {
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

		return new CatResults( totalCats, totalHeight );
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

	private static class CatResults {
		private long totalCats;
		private long totalHeight;

		public CatResults( long totalCats, long totalHeight ) {
			this.totalCats = totalCats;
			this.totalHeight = totalHeight;
		}

	}

	private static class CatKey {
		private int heightFirst;
		private int numWorkers;

		public CatKey( int heightFirst, int numWorkers ) {
			this.heightFirst = heightFirst;
			this.numWorkers = numWorkers;
		}

		@Override
		public int hashCode() {
			final int prime = 31;
			int result = 1;
			result = prime * result + heightFirst;
			result = prime * result + numWorkers;
			return result;
		}

		@Override
		public boolean equals( Object obj ) {
			if ( this == obj )
				return true;
			if ( obj == null )
				return false;
			if ( getClass() != obj.getClass() )
				return false;
			CatKey other = (CatKey) obj;
			if ( heightFirst != other.heightFirst )
				return false;
			if ( numWorkers != other.numWorkers )
				return false;
			return true;
		}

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
