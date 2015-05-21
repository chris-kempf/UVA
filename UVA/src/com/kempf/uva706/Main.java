package com.kempf.uva706;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.StringTokenizer;

class Main {

	void solve() throws IOException {
		InputReader reader = new InputReader( System.in );
		int size;
		String num;
		StringBuilder buffer = new StringBuilder( 4096 );

		while ( true ) {
			size = reader.nextInt();
			num = reader.next();

			if ( size == 0 && num.equals( "0" ) ) {
				break;
			}

			buffer.setLength( 0 );
			Digit[] digits = getDigits( num );

			for ( int row = 0; row < 5; ++row ) {
				for ( int h = 0; h < ( row % 2 == 0 ? 1 : size ); ++h ) {
					for ( int didx = 0; didx < digits.length; ++didx ) {
						Digit next = digits[didx];

						buffer.append( next.getLeadingChar( row ) );
						for ( int i = 0; i < size; ++i ) {
							buffer.append( next.getMiddleChar( row ) );
						}

						buffer.append( next.getLastChar( row ) );

						if ( didx < digits.length - 1 ) {
							buffer.append( ' ' );
						}
					}

					buffer.append( '\n' );
				}
			}

			System.out.println( buffer );
		}
	}

	private Digit[] getDigits( String num ) {
		Digit[] digits = new Digit[ num.length() ];

		for ( int i = 0; i < num.length(); ++i ) {
			digits[i] = Digit.forDigit( num.charAt( i ) - '0' );
		}

		return digits;
	}

	private static enum Digit {
		Zero(
				new char[][] { " - ".toCharArray(), "| |".toCharArray(), "   ".toCharArray(), "| |".toCharArray(), " - ".toCharArray() } ),
		One(
				new char[][] { "   ".toCharArray(), "  |".toCharArray(), "   ".toCharArray(), "  |".toCharArray(), "   ".toCharArray() } ),
		Two(
				new char[][] { " - ".toCharArray(), "  |".toCharArray(), " - ".toCharArray(), "|  ".toCharArray(), " - ".toCharArray() } ),
		Three(
				new char[][] { " - ".toCharArray(), "  |".toCharArray(), " - ".toCharArray(), "  |".toCharArray(), " - ".toCharArray() } ),
		Four(
				new char[][] { "   ".toCharArray(), "| |".toCharArray(), " - ".toCharArray(), "  |".toCharArray(), "   ".toCharArray() } ),
		Five(
				new char[][] { " - ".toCharArray(), "|  ".toCharArray(), " - ".toCharArray(), "  |".toCharArray(), " - ".toCharArray() } ),
		Six(
				new char[][] { " - ".toCharArray(), "|  ".toCharArray(), " - ".toCharArray(), "| |".toCharArray(), " - ".toCharArray() } ),
		Seven(
				new char[][] { " - ".toCharArray(), "  |".toCharArray(), "   ".toCharArray(), "  |".toCharArray(), "   ".toCharArray() } ),
		Eight(
				new char[][] { " - ".toCharArray(), "| |".toCharArray(), " - ".toCharArray(), "| |".toCharArray(), " - ".toCharArray() } ),
		Nine(
				new char[][] { " - ".toCharArray(), "| |".toCharArray(), " - ".toCharArray(), "  |".toCharArray(), " - ".toCharArray() } );

		public char getLeadingChar( int row ) {
			return desc[row][0];
		}

		public char getMiddleChar( int row ) {
			return desc[row][1];
		}

		public char getLastChar( int row ) {
			return desc[row][2];
		}

		public static Digit forDigit( int dig ) {
			switch ( dig ) {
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
				default:
					return Nine;
			}
		}

		private char[][] desc;

		private Digit( char[][] desc ) {
			this.desc = desc;
		}
	}

	static class InputReader {
		private BufferedReader reader;
		private StringTokenizer tokenizer;

		public InputReader( InputStream stream ) {
			reader = new BufferedReader( new InputStreamReader( stream ) );
			tokenizer = null;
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

		public int nextInt() {
			String next = next();

			if ( next == null ) {
				return -1;
			}

			return Integer.parseInt( next );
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
