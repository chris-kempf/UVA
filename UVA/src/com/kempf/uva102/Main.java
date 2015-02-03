package com.kempf.uva102;

import java.io.IOException;
import java.util.Arrays;
import java.util.StringTokenizer;

class Main {
	private static final String[] POS = new String[] { "BGC", "BCG", "CBG", "CGB", "GCB", "GBC" };

	void solve() {
		String input;
		StringTokenizer data;
		Arrays.sort( POS );

		while ( ( input = Main.readln( 255 ) ) != null ) {
			int minMoves = Integer.MAX_VALUE;
			String order = POS[0];
			data = new StringTokenizer( input );
			Bin[] bins = loadBins( data );

			for ( String pos : POS ) {
				int moves = 0;

				for ( int i = 0; i < pos.length(); ++i ) {
					moves += bins[i].getMovesForColor( pos.charAt( i ) );
				}

				if ( moves < minMoves ) {
					minMoves = moves;
					order = pos;
				}
			}

			System.out.println( order + " " + minMoves );
		}
	}

	private Bin[] loadBins( StringTokenizer data ) {
		Bin[] bins = new Bin[ 3 ];

		for ( int i = 0; i < bins.length; ++i ) {
			bins[i] = new Bin( Integer.parseInt( data.nextToken() ), Integer.parseInt( data.nextToken() ), Integer.parseInt( data.nextToken() ) );
		}

		return bins;
	}

	private static class Bin {
		private int brown;
		private int green;
		private int clear;

		public Bin( int brown, int green, int clear ) {
			this.brown = brown;
			this.green = green;
			this.clear = clear;
		}

		private int getMovesForColor( char c ) {
			switch ( c ) {
				case 'B' :
					return green + clear;
				case 'G' :
					return brown + clear;
				case 'C' :
					return brown + green;
				default:
					return 0;
			}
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
