package com.kempf.uva12060;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.StringTokenizer;

class Main {

	void solve() throws IOException {
		String input;
		StringTokenizer data;
		int caseId = 1;

		while ( ( input = readNextNonEmptyLine() ) != null ) {
			data = new StringTokenizer( input );

			int n = Integer.parseInt( data.nextToken() );
			if ( n == 0 ) {
				break;
			}

			Fraction total = new Fraction( 0 );
			while ( data.hasMoreTokens() ) {
				total = total.add( new Fraction( Integer.parseInt( data.nextToken() ) ) );
			}

			total = total.mult( new Fraction( 1, n ) );
			printFraction( caseId, total );
			++caseId;
		}
	}

	private void printFraction( int caseId, Fraction avg ) {
		System.out.println( "Case " + caseId + ":" );

		int mixed = avg.num / avg.denom;

		if ( avg.isWholeNumber() ) {
			if ( mixed < 0 ) {
				mixed = -mixed;
				System.out.print( "- " );
			}

			System.out.println( mixed );
		} else {
			Fraction fractionalPart = avg.sub( new Fraction( mixed ) );

			if ( avg.num / avg.denom == 0 ) {
				String numString = fractionalPart.getNumString();
				if ( fractionalPart.isNegative() ) {
					numString = "  " + numString;
				}

				System.out.println( numString );
				if ( fractionalPart.isNegative() ) {
					System.out.println( "- " + fractionalPart.getBar() );
				} else {
					System.out.println( fractionalPart.getBar() );
				}

				String denomString = fractionalPart.getDenomString();
				if ( fractionalPart.isNegative() ) {
					denomString = "  " + denomString;
				}

				System.out.println( denomString );
			} else {
				if ( mixed < 0 ) {
					mixed = -mixed;
				}
				String mixedStr = String.valueOf( mixed );

				if ( fractionalPart.isNegative() ) {
					mixedStr = "- " + mixedStr;
				}

				int offset = mixedStr.length();
				String numString = fractionalPart.getNumString();
				numString = Fraction.pack( numString, offset + numString.length() );

				String denomString = fractionalPart.getDenomString();
				denomString = Fraction.pack( denomString, offset + denomString.length() );

				System.out.println( numString );
				System.out.println( mixedStr + fractionalPart.getBar() );
				System.out.println( denomString );
			}
		}
	}

	private static class Fraction {
		private int num;
		private int denom;

		public Fraction( int num ) {
			this( num, 1 );
		}

		public Fraction( int num, int denom ) {
			this.num = num;
			this.denom = denom;

			lowestTerms();
		}

		public static String pack( String str, int len ) {
			while ( str.length() < len ) {
				str = ' ' + str;
			}

			return str;
		}

		public String getNumString() {
			int posNum = num < 0 ? -num : num;
			return pack( String.valueOf( posNum ), String.valueOf( denom ).length() );
		}

		public boolean isNegative() {
			return num < 0;
		}

		public String getDenomString() {
			return String.valueOf( denom );
		}

		public String getBar() {
			String bar = "";
			int len = String.valueOf( denom ).length();

			while ( bar.length() < len ) {
				bar += "-";
			}

			return bar;
		}

		public boolean isWholeNumber() {
			return num % denom == 0;
		}

		public Fraction add( Fraction other ) {
			return new Fraction( num * other.denom + other.num * denom, denom * other.denom );
		}

		public Fraction mult( Fraction other ) {
			return new Fraction( num * other.num, denom * other.denom );
		}

		public Fraction sub( Fraction other ) {
			return new Fraction( num * other.denom - other.num * denom, denom * other.denom );
		}

		private void lowestTerms() {
			int gcd = gcd( num, denom );
			num /= gcd;
			denom /= gcd;

			if ( denom < 0 ) {
				num = -num;
				denom = -denom;
			}
		}

		private int gcd( int a, int b ) {
			while ( b != 0 ) {
				int temp = b;
				b = a % b;
				a = temp;
			}

			return a;
		}
	}

	private String readNextNonEmptyLine() throws IOException {
		String input = Main.readln();

		while ( input.trim().isEmpty() ) {
			input = Main.readln();
		}

		return input;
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
