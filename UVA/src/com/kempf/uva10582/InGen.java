package com.kempf.uva10582;

import java.util.ArrayList;
import java.util.List;
import java.util.Random;

import com.kempf.uva10582.Main.LabrynthPiece;

public class InGen {
	private static final int COUNT = 125;
	private static final int MAX_ROW = 8;
	private static final int MAX_COL = 8;

	public static void main( String[] args ) {
		Random randy = new Random( System.currentTimeMillis() );
		System.out.println( COUNT );
		LabrynthPiece[] vs = LabrynthPiece.values();
		int lcount = vs.length;
		List<String[]> colsForRow = new ArrayList<String[]>();

		for ( int i = 0; i < COUNT; ++i ) {
			int rs = randy.nextInt( MAX_ROW ) + 1;
			int cs = randy.nextInt( MAX_COL ) + 1;
			String bar = getBarForCs( cs );

			if ( rs * cs < 64 ) {
				System.out.println();
				System.out.println( "" + rs + " " + cs );
				System.out.println( bar );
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

				System.out.println();
			} else {
				--i;
			}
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
