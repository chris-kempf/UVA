package com.kempf.uva185;

import java.io.IOException;
import java.util.HashMap;
import java.util.Map;
import java.util.StringTokenizer;

class Main {

	void solve() {
		String input;
		StringTokenizer data;

		while ( ( input = Main.readln( 255 ) ) != null ) {
			if ( input.trim().startsWith( "#" ) ) {
				break;
			}

			data = new StringTokenizer( input );
			String sum = data.nextToken();

		}
	}

	public boolean isNormalRomanSum() {

		return false;
	}

	private static class ArabicSum {
		private static enum Result {
			Impossible( "impossible" ), Ambiguous( "ambiguous" ), Valid( "valid" );

			private String desc;

			private Result( String desc ) {
				this.desc = desc;
			}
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

		private void init() {
			if ( isDecreasing() ) {
				calcNormal();
			}
		}

		private void calcNormal() {
			asNormalRoman = 0;

			for ( int i = 1; i < number.length(); ++i ) {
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
