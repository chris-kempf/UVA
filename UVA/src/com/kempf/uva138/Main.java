package com.kempf.uva138;

import java.io.IOException;

class Main {

	void solve() throws IOException {
		System.out.println( String.format( "%10d%10d", 6, 8 ) );
		System.out.println( String.format( "%10d%10d", 35, 49 ) );
		int houseNumber = 35;
		int lastNumber = 49;

		for ( int i = 2; i < 10; ++i ) {
			long nextN = houseNumber * 5;

			while ( true ) {
				long square = ( nextN * ( nextN + 1 ) ) / 2;
				long root = (long) Math.sqrt( square );

				if ( root * root == square ) {
					lastNumber = (int) nextN;
					long nextHouse = nextN * ( nextN + 1 );
					houseNumber = (int) Math.sqrt( nextHouse / 2 );
					break;
				} else {
					++nextN;
				}
			}

			System.out.println( String.format( "%10d%10d", houseNumber, lastNumber ) );
		}
	}

	public static void main( String args[] ) {
		Main solver = new Main();

		try {
			solver.solve();
		} catch ( Throwable t ) {
			t.printStackTrace();
		}
	}

}
