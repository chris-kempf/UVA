package com.kempf.uva128;

import java.io.IOException;

class Main {
	private static final int G = 34943;

	void solve() {
		String input;

		while ( ( input = Main.readln( 70000 ) ) != null ) {
			if ( input.startsWith( "#" ) ) {
				break;
			}

			calc( input.trim() );
		}
	}

	private void calc( String message ) {
		long crc = 0;

		char[] mess = message.toCharArray();
		int b = 0;
		for ( int i = 0; i < mess.length + 2; ++i ) {
			b = 0;

			if ( i < mess.length ) {
				b = mess[i];
			}

			crc = ( ( crc << 8 ) + b ) % G;
		}

		crc = ( G - crc ) % G;
		System.out.printf( "%02X %02X\n", crc / 256, crc % 256 );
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

				if ( car == '#' ) {
					break;
				}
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
