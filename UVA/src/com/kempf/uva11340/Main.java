package com.kempf.uva11340;

import java.io.IOException;

class Main {
	private static int MAX_LEN = 10001;

	void solve() throws IOException {
		int cases = Integer.parseInt( Main.readAsString( 255 ).trim() );

		for ( int article = 1; article <= cases; ++article ) {
			int K = Integer.parseInt( Main.readAsString( 255 ).trim() );

			int[] paid = new int[ 300 ];
			for ( int i = 0; i < K; ++i ) {
				ReadResults results = Main.readln( 255 );
				int idx = results.bytes[0] + 128;

				String payForChar = "";
				int numIdx = 2;
				while ( Character.isDigit( (char) results.bytes[numIdx] ) ) {
					payForChar += (char) results.bytes[numIdx];
					++numIdx;
				}

				paid[idx] = Integer.parseInt( payForChar );
			}

			int lines = Integer.parseInt( Main.readAsString( 255 ).trim() );
			long pay = 0;

			for ( int line = 0; line < lines; ++line ) {
				ReadResults results = Main.readln( MAX_LEN );
				byte[] cs = results.bytes;

				for ( int i = 0; i < results.len; ++i ) {
					pay += paid[cs[i] + 128];
				}
			}

			int cents = (int) ( pay % 100 );
			String centStr = String.valueOf( cents );
			if ( centStr.length() == 1 ) {
				centStr = '0' + centStr;
			}

			long dollars = pay / 100;
			System.out.println( dollars + "." + centStr + "$" );
		}
	}

	static String readAsString( int maxLg ) {
		byte lin[] = new byte[ maxLg ];
		int lg = 0, car = -1;

		try {
			while ( lg < maxLg ) {
				car = System.in.read();
				if ( ( car < 0 ) || ( car == '\n' ) )
					break;
				lin[lg++] += car;
			}
		} catch ( IOException e ) {
			return ( null );
		}

		if ( ( car < 0 ) && ( lg == 0 ) )
			return ( null );
		return ( new String( lin, 0, lg ) );
	}

	static ReadResults readln( int maxLg ) {
		int len = 0, car = -1;

		try {
			while ( len < maxLg ) {
				car = System.in.read();
				data[len++] = (byte) car;
				if ( ( car < 0 ) || ( car == '\n' ) ) {
					break;
				}
			}
		} catch ( IOException e ) {
			return ( null );
		}

		if ( ( car < 0 ) && ( len == 0 ) ) {
			return null;
		}

		return new ReadResults( len, data );
	}

	private static class ReadResults {
		private int len;
		private byte[] bytes;

		public ReadResults( int len, byte[] bytes ) {
			this.len = len;
			this.bytes = bytes;
		}

	}

	private static byte[] data = new byte[ MAX_LEN ];

	public static void main( String args[] ) {
		Main solver = new Main();

		try {
			solver.solve();
		} catch ( Throwable t ) {
			t.printStackTrace();
		}
	}

}
