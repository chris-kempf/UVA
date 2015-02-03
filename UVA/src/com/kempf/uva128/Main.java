package com.kempf.uva128;

import java.io.IOException;
import java.io.InputStreamReader;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

class Main {
	private static final int G = 34943;

	void solve2() {
		Text input = null;

		while ( ( input = Main.readln( 65999 ) ) != null ) {
			if ( input.isEmpty() ) {
				System.out.println( "00 00" );
				continue;
			}

			if ( input.buffer[0] == '#' ) {
				break;
			}

			calc( input.buffer, input.length );
		}
	}

	void solve() throws IOException {
		String input = null;

		while ( ( input = Main.anotherReadln() ) != null ) {

			if ( input.startsWith( "#" ) ) {
				break;
			}

			calc2( input.toCharArray(), input.length() );
		}
	}

	private void calc2( char[] mess, int length ) {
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

	private void calc( byte[] mess, int length ) {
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

	private static class Text {
		private byte[] buffer;
		private int length;

		public Text( byte[] buffer, int length ) {
			this.buffer = buffer;
			this.length = length;
		}

		public boolean isEmpty() {
			return length == 0;
		}

	}

	public static String anotherReadln() throws IOException {
		InputStreamReader reader = new InputStreamReader( System.in );

		StringBuilder buffer = new StringBuilder( 1024 );
		while ( true ) {
			char c = (char) reader.read();

			if ( c < 0 || c == 10 ) {
				return buffer.toString();
			}

			if ( c != 13 ) {
				buffer.append( c );
			}
		}
	}

	private static class InputReader {
		private List<String> input;
		private int idx = 0;

		public InputReader() {
			input = new ArrayList<String>();
			Scanner inputScanner = new Scanner( System.in );

			while ( inputScanner.hasNextLine() ) {
				String nextLine = inputScanner.nextLine();

				if ( nextLine.startsWith( "#" ) ) {
					break;
				}

				input.add( inputScanner.nextLine() );
			}

			inputScanner.close();
		}

		public String getNextInput() {
			return input.get( idx++ );
		}

		public boolean hasMoreInput() {
			return idx < input.size();
		}
	}

	static String readln2() {
		Scanner sc = new Scanner( System.in );

		try {
			if ( sc.hasNextLine() ) {
				return sc.nextLine();
			}

			return null;
		} finally {
			sc.close();
		}
	}

	static Text readln( int maxLength ) {
		byte lin[] = new byte[ maxLength ];
		int length = 0, car = -1;

		try {
			while ( length < maxLength ) {
				car = System.in.read();

				if ( car < 0 || car == 10 )
					break;

				if ( car != 13 ) {
					lin[length++] += car;
				}
			}
		} catch ( IOException e ) {
			return ( null );
		}

		if ( car < 0 && length == 0 ) {
			return null;
		}

		return new Text( lin, length );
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
