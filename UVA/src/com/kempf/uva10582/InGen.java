package com.kempf.uva10582;

import java.util.ArrayList;
import java.util.List;
import java.util.Random;

import com.kempf.uva10582.Main.LabrynthPiece;

public class InGen {
	private static final int COUNT = 250;

	public static void main( String[] args ) {
		Random randy = new Random( System.currentTimeMillis() );
		System.out.println( COUNT );
		LabrynthPiece[] vs = LabrynthPiece.values();
		int lcount = vs.length;
		List<String[]> colsForRow = new ArrayList<String[]>();

		for ( int i = 0; i < COUNT; ++i ) {
			System.out.println();
			int rs = randy.nextInt( 20 ) + 2;
			int cs = randy.nextInt( 64 / rs ) + 2;
			String bar = getBarForCs( cs );

			System.out.println( "" + rs + " " + cs );
			System.out.println( bar );

			if ( rs * cs < 64 ) {
				for ( int r = 0; r < rs; ++r ) {
					colsForRow.clear();

					for ( int c = 0; c < cs; ++c ) {
						LabrynthPiece piece = vs[randy.nextInt( lcount )];

						if ( r == 0 && c == 0 || r == rs - 1 && c == cs - 1 ) {
							while ( piece != LabrynthPiece.LowerLeftCorner && piece != LabrynthPiece.UpperRightCorner ) {
								piece = vs[randy.nextInt( lcount )];
							}
						}

						colsForRow.add( LabrynthPiece.getPieceDescriptor( piece ) );
					}

					for ( int k = 0; k < 3; ++k ) {
						System.out.print( '+' );

						for ( int cidx = 0; cidx < cs; ++cidx ) {
							System.out.print( colsForRow.get( cidx )[k] + '+' );
						}

						System.out.println();
					}

					System.out.println( bar );
				}
			} else {
				--i;
			}
			
			System.out.println();
		}
	}

	private static String getBarForCs( int cs ) {
		String bar = "+";

		for ( int i = 0; i < cs; ++i ) {
			bar += "---+";
		}

		return bar;
	}

}
