package com.kempf.uva185;

import java.io.IOException;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;

class Main {
	private static final String CORRECT = "Correct";
	private static final String INCORRECT = "Incorrect";

	void solve() {
		String input;

		while ( ( input = Main.readln( 255 ) ) != null ) {
			input = input.trim();

			if ( input.trim().startsWith( "#" ) ) {
				break;
			}

			int idx = input.indexOf( '+' );

			RomanNumber addendOne = new RomanNumber( input.substring( 0, idx ) );
			int start = idx + 1;
			idx = input.indexOf( '=' );
			RomanNumber addendTwo = new RomanNumber( input.substring( start, idx ) );
			RomanNumber sum = new RomanNumber( input.substring( idx + 1 ) );

			if ( addendOne.getNumber() + addendTwo.getNumber() == sum.getNumber() ) {
				System.out.println( CORRECT );
			} else {
				System.out.println( INCORRECT );
			}
		}
	}

	public boolean isNormalRomanSum() {

		return false;
	}

	private static class ArabicSum {

		public Result getResult( String addendOne, String addendTwo, String sum ) {

			return Result.Unset;
		}

		private Set<Character> getUsedNumerals( String addendOne, String addendTwo, String sum ) {
			Set<Character> numerals = new HashSet<Character>();

			addNumerals( addendOne, numerals );
			addNumerals( addendTwo, numerals );
			addNumerals( sum, numerals );

			return numerals;
		}

		private void addNumerals( String num, Set<Character> numerals ) {
			for ( char numeral : num.toCharArray() ) {
				numerals.add( numeral );
			}
		}

		private Set<Character> getLeadingNumerals( String addendOne, String addendTwo, String sum ) {
			Set<Character> leadingNumerals = new HashSet<Character>();

			leadingNumerals.add( addendOne.charAt( 0 ) );
			leadingNumerals.add( addendTwo.charAt( 0 ) );
			leadingNumerals.add( sum.charAt( 0 ) );

			return leadingNumerals;
		}
	}

	private static enum Result {
		Impossible( "impossible" ), Ambiguous( "ambiguous" ), Valid( "valid" ), Unset( "unset" );

		private String description;

		public String getDescription() {
			return description;
		}

		private Result( String desc ) {
			this.description = desc;
		}

	}

	private static class RomanNumber {
		private static Map<Character, NumeralValue> numeralToValue = new HashMap<Character, NumeralValue>();

		static {
			numeralToValue.put( 'I', new NumeralValue( 1, Column.Left ) );
			numeralToValue.put( 'V', new NumeralValue( 5, Column.Right ) );
			numeralToValue.put( 'X', new NumeralValue( 10, Column.Left ) );
			numeralToValue.put( 'L', new NumeralValue( 50, Column.Right ) );
			numeralToValue.put( 'C', new NumeralValue( 100, Column.Left ) );
			numeralToValue.put( 'D', new NumeralValue( 500, Column.Right ) );
			numeralToValue.put( 'M', new NumeralValue( 1000, Column.Left ) );
		}

		private static final int INVALID = -1;
		private String number;
		private int asNormalRoman = INVALID;
		private int asSubtractedRoman = INVALID;

		public RomanNumber( String number ) {
			this.number = number;

			init();
		}

		public boolean isValid() {
			return asNormalRoman != INVALID || asSubtractedRoman != INVALID;
		}

		public int getNumber() {
			return asNormalRoman != INVALID ? asNormalRoman : asSubtractedRoman;
		}

		private void init() {
			if ( isDecreasing() ) {
				calcNormal();
			} else {
				calcWithSubtraction();
			}
		}

		private void calcWithSubtraction() {

		}

		private void calcNormal() {
			asNormalRoman = 0;

			for ( int i = 0; i < number.length(); ++i ) {
				NumeralValue next = numeralToValue.get( number.charAt( i ) );
				asNormalRoman += next.value;
			}
		}

		private boolean isDecreasing() {
			NumeralValue current = numeralToValue.get( number.charAt( 0 ) );

			for ( int i = 1; i < number.length(); ++i ) {
				NumeralValue next = numeralToValue.get( number.charAt( i ) );

				if ( next.value > current.value ) {
					return false;
				}
			}

			return true;
		}

		private static enum Column {
			Left, Right
		}

		private static class NumeralValue {
			private int value;
			private Column column;

			public NumeralValue( int value, Column column ) {
				this.value = value;
				this.column = column;
			}

		}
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
