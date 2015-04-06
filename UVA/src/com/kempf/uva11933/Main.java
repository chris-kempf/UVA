package com.kempf.uva11933;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;

class Main {

	void solve() throws IOException {
		String input;

		while ( ( input = Main.readln() ) != null ) {
			int num = Integer.parseInt( input.trim() );

			if ( num == 0 ) {
				break;
			}

			splitNum( num );
		}
	}

	private void splitNum( int num ) {
		String bits = Integer.toBinaryString( num );
		int len = bits.length();

		int a = 0;
		int b = 0;
		int mult = 1;
		boolean assignA = true;

		for ( int i = len - 1; i >= 0; --i ) {
			if ( bits.charAt( i ) == '1' ) {
				if ( assignA ) {
					a += mult;
					assignA = false;
				} else {
					b += mult;
					assignA = true;
				}
			}

			mult *= 2;
		}

		System.out.println( a + " " + b );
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
