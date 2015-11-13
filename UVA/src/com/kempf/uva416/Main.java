package com.kempf.uva416;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.StringTokenizer;

class Main {
	private static Digit[] digs = Digit.values();
	private StringBuilder buffer = new StringBuilder( 16384 );

	void solve() throws IOException {
		InputReader reader = new InputReader( System.in );
		int N;

		while ( ( N = reader.nextInt() ) != 0 ) {
			byte[][] leds = new byte[ N ][ 7 ];

			for ( int i = 0; i < N; ++i ) {
				leds[i] = loadLED( reader );
			}

			if ( haveCountdown( leds, N ) ) {
				buffer.append( "MATCH\n" );
			} else {
				buffer.append( "MISMATCH\n" );
			}
		}

		System.out.print( buffer );
	}

	private boolean haveCountdown( byte[][] leds, int N ) {
		int lastPossibleStart = N - 1;

		for ( int start = 9; start >= lastPossibleStart; --start ) {
			byte[] burned = new byte[ 7 ];
			Digit cur = Digit.forNum( start );
			int ord = cur.ordinal();
			boolean failed = false;

			for ( int i = 0; i < N; ++i ) {
				byte[] led = leds[i];

				if ( burnoutUsed( burned, led ) ) {
					failed = true;
					break;
				}

				if ( Digit.isConsistent( cur, led ) ) {
					++ord;
					Digit.logBurnouts( cur, led, burned );
					
					if ( ord > 9 ) {
						return true;
					}
					
					cur = digs[ord];
				} else {
					failed = true;
					break;
				}
			}

			if ( !failed ) {
				return true;
			}
		}

		return false;
	}

	private boolean burnoutUsed( byte[] burnouts, byte[] led ) {
		for ( int i = 0; i < led.length; ++i ) {
			if ( burnouts[i] == 1 && led[i] == 1 ) {
				return true;
			}
		}

		return false;
	}

	private byte[] loadLED( InputReader reader ) throws IOException {
		byte[] led = new byte[ 7 ];
		char[] cs = reader.next().toCharArray();

		for ( int i = 0; i < led.length; ++i ) {
			if ( cs[i] == 'Y' ) {
				led[i] = 1;
			}
		}

		return led;
	}

	protected static enum Digit {
		Nine(
				new byte[] { 1, 1, 1, 1, 0, 1, 1 } ),
		Eight(
				new byte[] { 1, 1, 1, 1, 1, 1, 1 } ),
		Seven(
				new byte[] { 1, 1, 1, 0, 0, 0, 0 } ),
		Six(
				new byte[] { 1, 0, 1, 1, 1, 1, 1 } ),
		Five(
				new byte[] { 1, 0, 1, 1, 0, 1, 1 } ),
		Four(
				new byte[] { 0, 1, 1, 0, 0, 1, 1 } ),
		Three(
				new byte[] { 1, 1, 1, 1, 0, 0, 1 } ),
		Two(
				new byte[] { 1, 1, 0, 1, 1, 0, 1 } ),
		One(
				new byte[] { 0, 1, 1, 0, 0, 0, 0 } ),
		Zero(
				new byte[] { 1, 1, 1, 1, 1, 1, 0 } );

		public static Digit forNum( int num ) {
			switch ( num ) {
				case 0 :
					return Zero;
				case 1 :
					return One;
				case 2 :
					return Two;
				case 3 :
					return Three;
				case 4 :
					return Four;
				case 5 :
					return Five;
				case 6 :
					return Six;
				case 7 :
					return Seven;
				case 8 :
					return Eight;
				case 9 :
					return Nine;
				default:
					return null;
			}
		}

		public static void logBurnouts( Digit dig, byte[] led, byte[] burned ) {
			for ( int i = 0; i < dig.led.length; ++i ) {
				if ( dig.led[i] == 1 && led[i] == 0 ) {
					burned[i] = 1;
				}
			}
		}

		public static boolean isConsistent( Digit dig, byte[] led ) {
			for ( int i = 0; i < dig.led.length; ++i ) {
				if ( dig.led[i] == 0 && led[i] == 1 ) {
					return false;
				}
			}

			return true;
		}

		private byte[] led;

		private Digit( byte[] led ) {
			this.led = led;
		}

	}

	static class InputReader {
		private BufferedReader reader;
		private StringTokenizer tokenizer;

		public InputReader( InputStream stream ) {
			reader = new BufferedReader( new InputStreamReader( stream ) );
			tokenizer = null;
		}

		public String readln() throws IOException {
			return reader.readLine();
		}

		public String next() {
			while ( tokenizer == null || !tokenizer.hasMoreTokens() ) {
				try {
					tokenizer = new StringTokenizer( reader.readLine() );
				} catch ( Throwable e ) {
					return null;
				}

			}

			return tokenizer.nextToken();
		}

		public double nextDouble() {
			String next = next();

			if ( next == null ) {
				return -1;
			}

			return Double.parseDouble( next );
		}

		public int nextInt() {
			String next = next();

			if ( next == null ) {
				return -1;
			}

			return Integer.parseInt( next );
		}
	}

	static class FastIntInputReader {
		private BufferedReader reader;
		private int idx;
		private String next;
		private int len;

		public FastIntInputReader( InputStream stream ) {
			reader = new BufferedReader( new InputStreamReader( stream ) );
		}

		public void next() throws IOException {
			next = reader.readLine().trim();
			idx = 0;
			len = next.length();
		}

		public int nextInt() throws IOException {
			if ( next == null || idx >= len ) {
				next();
			}

			while ( idx < len && next.charAt( idx ) == ' ' ) {
				++idx;
			}

			int num = 0;
			char ch;
			boolean neg = false;
			while ( idx < len && ( ch = next.charAt( idx ) ) != ' ' ) {
				if ( ch == '-' ) {
					neg = true;
				} else {
					num *= 10;
					num += ch - 48;
				}

				++idx;
			}

			return neg ? -num : num;
		}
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
