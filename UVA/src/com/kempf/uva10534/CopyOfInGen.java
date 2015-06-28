package com.kempf.uva10534;

public class CopyOfInGen {
	private static final int LEN = 10001;

	public static void main( String[] args ) {
		for ( int j = 0; j < 10; ++j ) {
			int del = 1;
			System.out.println( LEN );
			int seq = 1;

			for ( int i = 0; i < LEN; ++i ) {
				System.out.print( seq + " " );

				seq += del;
				if ( ( i + 1 ) % 100 == 0 ) {
					System.out.println();
				}

				if ( seq == LEN / 2 + 1 ) {
					del = -1;
				}
			}

			System.out.println();
		}

		System.out.println( -1 );
	}

}
