package com.kempf.uva104;

import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import java.util.StringTokenizer;

class Main {
	private static final String NONE = "no arbitrage sequence exists";
	private static final double EPS = 0.01;

	void solve() {
		String input;
		StringTokenizer data;

		while ( ( input = Main.readln( 255 ) ) != null ) {
			data = new StringTokenizer( input );
			int rows = Integer.parseInt( data.nextToken() );
			double[][] fxRates = grid( rows );

			input = Main.readln( 255 );
			data = new StringTokenizer( input );
			int maxChanges = Integer.parseInt( data.nextToken() );
			double[][] rollingExchanges = new double[ rows ][ maxChanges ];
			int[][] exchanges = new int[ rows ][ maxChanges + 1 ];
			for ( int i = 0; i < rows; ++i ) {
				exchanges[i][0] = i;
			}

			for ( int exchange = 1; exchange <= maxChanges; ++exchange ) {
				for ( int startingCurrency = 0; startingCurrency < rows; ++startingCurrency ) {
					double value = 1.0;

					if ( exchange != 0 ) {
						value = rollingExchanges[startingCurrency][exchange];
					}

					int lastExchangedCurrency = exchanges[startingCurrency][exchange - 1];
					for ( int otherCurrency = 0; otherCurrency < rows; ++otherCurrency ) {
						if ( otherCurrency != lastExchangedCurrency ) {
							
						}
					}
				}
			}
			for ( int i = 0; i < fxRates.length; ++i ) {
				for ( int j = 0; j < fxRates.length; ++j ) {
					System.out.print( fxRates[i][j] + " " );
				}

				System.out.println();
			}
		}
	}

	private double[][] grid( int rows ) {
		double[][] grid = new double[ rows ][ rows ];

		for ( int i = 0; i < rows; ++i ) {
			StringTokenizer data = new StringTokenizer( Main.readln( 255 ) );

			for ( int j = 0; j < rows; ++j ) {
				if ( i == j ) {
					grid[i][j] = 1.0;
				} else {
					grid[i][j] = Double.parseDouble( data.nextToken().trim() );
				}
			}
		}

		return grid;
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
