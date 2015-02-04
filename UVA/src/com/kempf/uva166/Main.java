package com.kempf.uva166;

import java.io.IOException;
import java.util.StringTokenizer;

class Main {
	private static int[] VALUES = new int[] { 5, 10, 20, 50, 100, 200 };
	private static int[] SHOPKEEPER_CHANGE = new int[] { 10000, 10000, 10000, 10000, 10000, 10000, };

	void solve() {
		String input;
		StringTokenizer data;

		while ( ( input = Main.readln( 255 ) ) != null ) {
			int[] myChange = new int[ 6 ];

			data = new StringTokenizer( input );
			for ( int i = 0; i < myChange.length; ++i ) {
				myChange[i] = Integer.parseInt( data.nextToken() );
			}

			if ( allZeros( myChange ) ) {
				break;
			}

			int target = (int) Math.round( Double.parseDouble( data.nextToken() ) * 100 );
			int minCoins = Integer.MAX_VALUE;

			for ( int payWith = target; payWith <= 500; payWith += 5 ) {
				ChangeResult mine = makeChange( myChange, payWith );

				if ( mine.madeChange ) {
					ChangeResult shopKeeper = makeChange( SHOPKEEPER_CHANGE, payWith - target );
					int transaction = mine.getCoins() + shopKeeper.getCoins();

					if ( transaction < minCoins ) {
						minCoins = transaction;
					}
				}
			}

			System.out.println( String.format( "%3d", minCoins ) );
		}
	}

	private boolean allZeros( int[] is ) {
		for ( int i : is ) {
			if ( i != 0 ) {
				return false;
			}
		}

		return true;
	}

	private ChangeResult makeChange( int[] available, int target ) {
		int coins = 0;

		for ( int cIdx = VALUES.length - 1; cIdx >= 0; --cIdx ) {
			int curDenom = VALUES[cIdx];

			if ( target >= curDenom && available[cIdx] > 0 ) {
				int needed = target / curDenom;
				int used = available[cIdx] >= needed ? needed : available[cIdx];

				target -= used * curDenom;
				coins += used;
			}
		}

		return new ChangeResult( coins, target == 0 );
	}

	private static class ChangeResult {
		private final int coins;
		private final boolean madeChange;

		public ChangeResult( int coins, boolean madeChange ) {
			this.coins = coins;
			this.madeChange = madeChange;
		}

		public int getCoins() {
			return coins;
		}

		public boolean madeChange() {
			return madeChange;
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
