package com.kempf.uva108;

import java.util.Random;

/**
 * @author ckemp_000
 * born on Jan 24, 2015
 */

public class KandanesAlgo {

	public int bestSeq( int nums ) {
		Random randy = new Random( System.currentTimeMillis() );

		int[] ints = new int[ nums ];
		for ( int i = 0; i < nums; ++i ) {
			ints[i] = randy.nextInt( 40 ) - 20;
		}

		return kandane( ints );
	}

	public int kandane( int[] ints ) {
		int maxSoFar = 0;
		int maxEndingHere = 0;

		for ( int i = 0; i < ints.length; i++ ) {
			maxEndingHere = maxEndingHere + ints[i];

			if ( maxEndingHere < 0 ) {
				maxEndingHere = 0;
			}
			if ( maxEndingHere > maxSoFar ) {
				maxSoFar = maxEndingHere;
			}
		}

		return maxSoFar;
	}

	public static class KandaneResult {
		private int length;
		private int startIdx;
		private int endIdx;

		public KandaneResult( int length, int startIdx, int endIdx ) {
			this.length = length;
			this.startIdx = startIdx;
			this.endIdx = endIdx;
		}

		@Override
		public String toString() {
			return "KandaneResult [length=" + length + ", startIdx=" + startIdx + ", endIdx=" + endIdx + "]";
		}

	}

	public static void main( String[] args ) {
		System.out.println( new KandanesAlgo().kandane( new int[] { -2, -3, 4, -1, -2, 1, 5, -3 } ) );
		System.out.println( new KandanesAlgo().kandane( new int[] { -2, 1, -3, 4, -1, 2, 1, -5, 4 } ) );
		
		new KandanesAlgo().bestSeq( 10 );
	}
}
