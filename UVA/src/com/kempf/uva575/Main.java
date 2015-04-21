package com.kempf.uva575;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;

class Main {

	private static long[] placeVals;

	static {
		placeVals = new long[ 32 ];
		placeVals[0] = 1;

		long placeVal = 4;
		for ( int i = 1; i < 32; ++i ) {
			placeVals[i] = placeVal - 1;
			placeVal *= 2;
		}

	}

	void solve() throws IOException {
		String input;

		while ( ( input = Main.readln() ) != null ) {
			input = input.trim();
			if ( input.equals( "0" ) ) {
				break;
			}

			long dec = 0;

			int len = input.length();
			for ( int i = len - 1; i >= 0; --i ) {
				long pVal = input.charAt( i ) - '0';

				dec += pVal * placeVals[len - i - 1];
			}

			System.out.println( dec );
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
