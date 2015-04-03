package com.kempf.uva637;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;

class Main {
	private static final String BLANK = "Blank";

	void solve() throws IOException {
		String input;

		while ( ( input = Main.readln() ) != null ) {
			int pages = Integer.parseInt( input.trim() );

			if ( pages == 0 ) {
				break;
			}

			processPrinting( pages );
		}
	}

	private void processPrinting( int pages ) {
		System.out.println( "Printing order for " + pages + " pages:" );
		int sheets = pages / 4;
		if ( pages % 4 != 0 ) {
			++sheets;
		}

		int pagesCovered = sheets * 4;
		for ( int sheet = 0; sheet < sheets; ++sheet ) {
			int frontLeft = pagesCovered - sheet * 2;
			int frontRight = sheet * 2 + 1;

			String frontLeftPrint = frontLeft > pages ? BLANK : String.valueOf( frontLeft );
			String frontRightPrint = String.valueOf( frontRight );
			System.out.println( String.format( "Sheet %d, front: %s, %s", sheet + 1, frontLeftPrint, frontRightPrint ) );

			int backLeft = ( sheet + 1 ) * 2;
			int backRight = pagesCovered - ( sheet + 1 ) * 2 + 1;

			String backLeftPrint = backLeft > pages || backLeft < 1 ? BLANK : String.valueOf( backLeft );
			String backRightPrint = backRight > pages || backRight < 1 ? BLANK : String.valueOf( backRight );

			if ( !( BLANK.equals( backLeftPrint ) && BLANK.equals( backRightPrint ) ) ) {
				System.out.println( String.format( "Sheet %d, back : %s, %s", sheet + 1, backLeftPrint, backRightPrint ) );
			}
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
