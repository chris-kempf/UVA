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

					System.out.println( hexPair( crc / 256 ) + " " + hexPair( crc % 256 ) );
					newline = false;
					crc = 0;
				} else {
					crc = ( ( crc << 8 ) | buffer[i] ) % G;
				}
			}
		}
	}

	private static String hexPair( int num ) {
		return hex( num / 16 ) + hex( num % 16 );
	}

	private static String hex( int num ) {
		switch ( num ) {
			case 0 :
				return "0";
			case 1 :
				return "1";
			case 2 :
				return "2";
			case 3 :
				return "3";
			case 4 :
				return "4";
			case 5 :
				return "5";
			case 6 :
				return "6";
			case 7 :
				return "7";
			case 8 :
				return "8";
			case 9 :
				return "9";
			case 10 :
				return "A";
			case 11 :
				return "B";
			case 12 :
				return "C";
			case 13 :
				return "D";
			case 14 :
				return "E";
			default:
				return "F";
		}
	}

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
