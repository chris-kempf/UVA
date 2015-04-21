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

			long slices = cuts * ( cuts + 1 ) / 2;
			System.out.println( slices + 1 );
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
