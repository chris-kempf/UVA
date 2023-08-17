package com.kempf.uva10714;

import java.util.Scanner;

/**
  * @created Aug 16, 2023
  * @author ckempf
  */
public class Main {
	public static void main( String[] args ) {
		Scanner scanner = new Scanner( System.in );
		int numCases = scanner.nextInt();

		for ( int i = 0; i < numCases; i++ ) {
			int poleLength = scanner.nextInt();
			int numAnts = scanner.nextInt();
			int[] antPositions = new int[ numAnts ];

			for ( int j = 0; j < numAnts; j++ ) {
				antPositions[j] = scanner.nextInt();
			}

			int earliestTime = computeEarliestTime( poleLength, antPositions );
			int latestTime = computeLatestTime( poleLength, antPositions );

			System.out.println( earliestTime + " " + latestTime );
		}

		scanner.close();
	}

	private static int computeEarliestTime( int poleLength, int[] antPositions ) {
		int earliestTime = 0;
		for ( int position : antPositions ) {
			earliestTime = Math.max( earliestTime, Math.min( position, poleLength - position ) );
		}
		return earliestTime;
	}

	private static int computeLatestTime( int poleLength, int[] antPositions ) {
		int latestTime = 0;
		for ( int position : antPositions ) {
			latestTime = Math.max( latestTime, Math.max( position, poleLength - position ) );
		}
		return latestTime;
	}
}
