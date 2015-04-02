package com.kempf.uva579;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;

class Main {
	private static final double FULL_DEG = 360.0;
	private static final double HALF_DEG = FULL_DEG / 2.0;
	private static final double DEG_PER_HOUR = FULL_DEG / 12.0;
	private static final double DEG_PER_MIN = FULL_DEG / 60;

	void solve() throws IOException {
		String input;

		while ( ( input = Main.readln() ) != null ) {
			String[] hm = input.trim().split( ":" );

			int hour = Integer.parseInt( hm[0] );
			int mins = Integer.parseInt( hm[1] );

			if ( hour == 0 && mins == 0 ) {
				break;
			}

			if ( hour == 12 && mins == 0 ) {
				System.out.println( String.format( "%.3f", 0.0 ) );
				continue;
			}

			double hrDegs = hour * DEG_PER_HOUR + mins * 0.5;
			double minDegs = mins * DEG_PER_MIN;

			double bigger = hrDegs;
			double smaller = minDegs;

			if ( minDegs > hrDegs ) {
				bigger = minDegs;
				smaller = hrDegs;
			}

			double handAngle = bigger - smaller;

			if ( handAngle > HALF_DEG ) {
				handAngle = FULL_DEG - handAngle;
			}

			int num = (int) ( handAngle * 1000 );
			int whole = num / 1000;
			int decimal = num % 1000;
			String dStr = String.valueOf( decimal );

			while ( dStr.length() < 3 ) {
				dStr += '0';
			}
			System.out.println( whole + "." + dStr );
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
