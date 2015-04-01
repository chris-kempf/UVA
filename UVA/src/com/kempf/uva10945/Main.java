package com.kempf.uva10945;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;

class Main {
	private static final String IS_PAL = "You won't be eaten!";
	private static final String NOT_PAL = "Uh oh..";

	void solve() throws IOException {
		String possiblePal;

		while ( ( possiblePal = Main.readln() ) != null ) {
			possiblePal = possiblePal.trim().toUpperCase();

			if ( "DONE".equals( possiblePal ) ) {
				break;
			}

			if ( isPal( possiblePal ) ) {
				System.out.println( IS_PAL );
			} else {
				System.out.println( NOT_PAL );
			}
		}
	}

	private boolean isPal( String pos ) {
		pos = strip( pos );
		int len = pos.length();

		for ( int i = 0; i < len; ++i ) {
			if ( pos.charAt( i ) != pos.charAt( len - i - 1 ) ) {
				return false;
			}
		}

		return true;
	}

	private String strip( String pos ) {
		StringBuilder buffer = new StringBuilder( pos.length() );

		for ( char c : pos.toCharArray() ) {
			if ( Character.isAlphabetic( c ) ) {
				buffer.append( c );
			}
		}

		return buffer.toString();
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
