package com.kempf.uva10079;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;

class Main {

	void solve() throws IOException {
		String input;

		while ( ( input = Main.readln() ) != null ) {
			long cuts = Long.parseLong( input.trim() );

			if ( cuts < 0 ) {
				break;
			}

			double csq = cuts * cuts;
			double halfx = 0.5 * cuts;
			long slices = (long) Math.ceil( 0.5 * csq + halfx + 1.0 );
			System.out.println( slices );
		}
	}

	private static BufferedReader br = new BufferedReader( new InputStreamReader( System.in ), 65536 );

	static String readln() throws IOException {
		return br.readLine();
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
