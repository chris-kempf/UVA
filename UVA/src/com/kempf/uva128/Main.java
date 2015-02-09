package com.kempf.uva128;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;

class Main {
	private static final int G = 34943;

	void solve() throws IOException {
		String input = null;

		while ( ( input = Main.readln() ) != null ) {

			if ( input.startsWith( "#" ) ) {
				break;
			}

			calc( input.toCharArray(), input.length() );
		}
	}

	private void calc( char[] mess, int length ) {
		long crc = 0;

		int b = 0;
		for ( int i = 0; i < length + 2; ++i ) {
			b = 0;

			if ( i < mess.length ) {
				b = mess[i];
			}

			crc = ( ( crc << 8 ) + b ) % G;
		}

		crc = ( G - crc ) % G;
		System.out.printf( "%02X %02X\n", crc / 256, crc % 256 );
	}

	private static BufferedReader br = new BufferedReader( new InputStreamReader( System.in ) );

	static String readln() throws IOException {
		return br.readLine();
	}

	public static void main( String args[] ) {
		Main myWork = new Main();

		try {
			myWork.solve();
		} catch ( IOException e ) {
			e.printStackTrace();
		}
	}

}
