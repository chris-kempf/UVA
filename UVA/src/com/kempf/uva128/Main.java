package com.kempf.uva128;

import java.io.BufferedInputStream;
import java.io.IOException;

class Main {
	private static final int G = 34943;

	void solve() throws IOException {
		int bytes;
		int crc = 0;
		boolean newline = false;

		while ( ( bytes = readln() ) != -1 ) {
			for ( int i = 0; i < bytes; ++i ) {
				if ( buffer[i] == '#' ) {
					return;
				}

				if ( buffer[i] == '\r' ) {
					continue;
				} else if ( buffer[i] == '\n' ) {
					newline = true;
				}

				if ( newline ) {
					crc = ( ( crc << 8 ) + 0 ) % G;
					crc = ( ( crc << 8 ) + 0 ) % G;
					crc = ( G - crc ) % G;
					System.out.printf( "%02X %02X\n", crc / 256, crc % 256 );
					newline = false;
					crc = 0;
				} else {
					crc = ( ( crc << 8 ) + buffer[i] ) % G;
				}
			}
		}
	}

	//	private BufferedReader br = new BufferedReader( new InputStreamReader( System.in ), 65536 );
	private BufferedInputStream br = new BufferedInputStream( System.in, 65536 );
	private byte[] buffer = new byte[ 65536 ];

	private int readln() throws IOException {
		return br.read( buffer );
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
