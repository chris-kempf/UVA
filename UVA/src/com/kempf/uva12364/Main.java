package com.kempf.uva12364;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.StringTokenizer;

class Main {
	private StringBuilder buffer = new StringBuilder( 16384 );

	void solve() throws IOException {
		InputReader reader = new InputReader( System.in );
		int digs;

		while ( ( digs = reader.nextInt() ) != 0 ) {
			if ( "S".equals( reader.next() ) ) {
				toBraille( reader.readln().trim().toCharArray(), digs );
			} else {
				char[][] bs = new char[ 3 ][];

				for ( int i = 0; i < 3; ++i ) {
					bs[i] = reader.readln().trim().toCharArray();
				}

				fromBraille( bs, digs );
			}
		}

		System.out.print( buffer );
	}

	private void fromBraille( char[][] bs, int numDigits ) {
		for ( int n = 0; n < numDigits; ++n ) {
			buffer.append( Braille.fromBumps( bs, n * 3 ).rep );
		}

		buffer.append( '\n' );
	}

	private void toBraille( char[] num, int numDigits ) {
		Braille[] bs = Braille.values();

		for ( int r = 0; r < 3; ++r ) {
			for ( int n = 0; n < numDigits; ++n ) {
				if ( n > 0 ) {
					buffer.append( ' ' );
				}

				Braille.appendRow( r, bs[num[n] - '0'], buffer );
			}

			buffer.append( '\n' );
		}
	}

	private static enum Braille {
		Zero( 14, 0 ),
		One( 1, 1 ),
		Two( 5, 2 ),
		Three( 3, 3 ),
		Four( 11, 4 ),
		Five( 9, 5 ),
		Six( 7, 6 ),
		Seven( 15, 7 ),
		Eight( 13, 8 ),
		Nine( 6, 9 );

		public static void appendRow( int row, Braille num, StringBuilder buffer ) {
			int mask = masks[row * 2];

			check( num.mask, mask, buffer );
			check( num.mask, mask << 1, buffer );
		}

		private static void check( int num, int mask, StringBuilder buffer ) {
			if ( ( num & mask ) == mask ) {
				buffer.append( '*' );
			} else {
				buffer.append( '.' );
			}
		}

		public static Braille fromBumps( char[][] bs, int idx ) {
			switch ( count( bs, idx ) ) {
				case 1 :
					return One;
				case 5 :
					return Two;
				case 3 :
					return Three;
				case 11 :
					return Four;
				case 9 :
					return Five;
				case 7 :
					return Six;
				case 15 :
					return Seven;
				case 13 :
					return Eight;
				case 6 :
					return Nine;
				case 14 :
					return Zero;
			}

			return null;
		}

		private static int count( char[][] bs, int idx ) {
			int v = 0;

			for ( int row = 0; row < 2; ++row ) {
				int mask = masks[row * 2];

				if ( bs[row][idx] == '*' ) {
					v += mask;
				}

				mask <<= 1;
				if ( bs[row][idx + 1] == '*' ) {
					v += mask;
				}
			}

			return v;
		}

		private int mask;
		private int rep;

		private Braille( int mask, int rep ) {
			this.mask = mask;
			this.rep = rep;
		}

		private static int[] masks = new int[] { 1, 2, 4, 8, 16, 32 };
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

		public long nextLong() {
			String next = next();

			if ( next == null ) {
				return -1;
			}

			return Long.parseLong( next );
		}

		public int nextInt() {
			String next = next();

			if ( next == null ) {
				return -1;
			}

			return Integer.parseInt( next );
		}
	}

	public static void main( String args[] ) throws IOException {
		new Main().solve();
	}

}
