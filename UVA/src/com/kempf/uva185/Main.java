package com.kempf.uva185;

import java.io.IOException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;

class Main {
	private static final String CORRECT = "Correct";
	private static final String INCORRECT = "Incorrect";

	void solve() {
		String input;
		ArabicSum arabicSum = new ArabicSum();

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
				System.out.println( CORRECT + " "
						+ arabicSum.getResult( addendOne.getNumberString(), addendTwo.getNumberString(), sum.getNumberString() ) );
			} else {
				System.out.println( INCORRECT + " "
						+ arabicSum.getResult( addendOne.getNumberString(), addendTwo.getNumberString(), sum.getNumberString() ) );
			}
		}
	}

	public boolean isNormalRomanSum() {

		return false;
	}

	protected static class Substitution {
		private static final int I = 0;
		private static final int V = 1;
		private static final int X = 2;
		private static final int L = 3;
		private static final int C = 4;
		private static final int D = 5;
		private static final int M = 6;
		private static final int UNSET = -1;

		private int[] subs = new int[ 7 ];

		public Substitution( Substitution other ) {
			for ( int i = 0; i < subs.length; ++i ) {
				subs[i] = other.subs[i];
			}
		}

		public Substitution() {
			for ( int i = 0; i < subs.length; ++i ) {
				subs[i] = UNSET;
			}
		}

		public Set<Integer> unSubbed() {
			Set<Integer> unused = initUnsubbed();

			for ( int i = 0; i < subs.length; ++i ) {
				if ( subs[i] != UNSET ) {
					unused.remove( subs[i] );
				}
			}

			return unused;
		}

		public Set<Character> subbedChars() {
			Set<Character> subbed = new HashSet<Character>();

			return subbed;
		}

		public boolean haveSub( char roman ) {
			return roman == 0 || subs[getSubIdx( roman )] != UNSET;
		}

		public int getSub( char roman ) {
			if ( roman == 0 ) {
				return 0;
			}

			return subs[getSubIdx( roman )];
		}

		public void addSub( char roman, int sub ) {
			subs[getSubIdx( roman )] = sub;
		}

		private Set<Integer> initUnsubbed() {
			Set<Integer> unused = new HashSet<Integer>();

			for ( int i = 0; i < 10; ++i ) {
				unused.add( i );
			}

			return unused;
		}

		private int getSubIdx( char roman ) {
			switch ( roman ) {
				case 'I' :
					return I;
				case 'V' :
					return V;
				case 'X' :
					return X;
				case 'L' :
					return L;
				case 'C' :
					return C;
				case 'D' :
					return D;
				default:
					return M;
			}
		}
	}

	private static class SubstitutionHelper {

		public List<Substitution> validSubs( Substitution current, char numeral ) {
			List<Substitution> subs = new ArrayList<Substitution>();
			Set<Integer> unused = current.unSubbed();

			for ( int one : unused ) {
				addSubIfValid( current, subs, numeral, one );
			}

			return subs;
		}

		private void addSubIfValid( Substitution current, List<Substitution> subs, char numeral, int subValue ) {
			if ( numeral != 0 ) {
				Substitution substitution = new Substitution( current );
				substitution.addSub( numeral, subValue );
				subs.add( substitution );
			}
		}

	}

	protected static class SubstitutionManager {
		private char[][] grid;
		private int subIdx;

		public SubstitutionManager( String addendOne, String addendTwo, String sum ) {
			int max = Math.max( addendOne.length(), Math.max( addendTwo.length(), sum.length() ) );
			initGrid( max + 1 );

			subIdx = max;
			init( addendOne, addendTwo, sum );
		}

		public Set<Character> getNextNumeralsToSub() {
			Set<Character> numerals = new HashSet<Character>();

			for ( int i = 0; i < grid.length; ++i ) {
				if ( grid[i][subIdx] != 0 ) {
					numerals.add( grid[i][subIdx] );
				}
			}

			--subIdx;
			return numerals;
		}

		public boolean validForSub( Substitution subs ) {
			int idx = grid[0].length - 1;
			boolean carry = false;

			for ( int i = idx; i > 0; --i ) {
				if ( subs.haveSub( grid[0][i] ) && subs.haveSub( grid[1][i] ) && subs.haveSub( grid[2][i] ) ) {
					int sum = subs.getSub( grid[0][i] ) + subs.getSub( grid[1][i] );

					if ( carry ) {
						++sum;
					}

					if ( sum % 10 != subs.getSub( grid[2][i] ) ) {
						return false;
					}

					if ( sum / 10 > 0 ) {
						carry = true;
					} else {
						carry = false;
					}
				}
			}

			return true;
		}

		private void initGrid( int len ) {
			grid = new char[ 3 ][ len ];

			for ( int i = 0; i < grid.length; ++i ) {
				for ( int j = 0; j < grid[i].length; ++j ) {
					grid[i][j] = 0;
				}
			}
		}

		private void init( String addendOne, String addendTwo, String sum ) {
			pack( 0, addendOne );
			pack( 1, addendTwo );
			pack( 2, sum );
		}

		private void pack( int idx, String roman ) {
			int len = roman.length();
			int loc = grid[idx].length - 1;
			int processed = 0;

			while ( processed < roman.length() ) {
				grid[idx][loc] = roman.charAt( len - processed - 1 );
				--loc;
				++processed;
			}
		}
	}

	private static class ArabicSum {

		public Result getResult( String addendOne, String addendTwo, String sum ) {
			SubstitutionManager manager = new SubstitutionManager( addendOne, addendTwo, sum );
			Set<Character> usedNumerals = getUsedNumerals( addendOne, addendTwo, sum );
			Set<Character> leadingNumerals = getLeadingNumerals( addendOne, addendTwo, sum );

			char[] one = addendOne.toCharArray();
			char[] two = addendTwo.toCharArray();
			char[] three = sum.toCharArray();

			int validSums = 0;

			if ( validSums == 0 ) {
				return Result.Impossible;
			} else if ( validSums == 1 ) {
				return Result.Valid;
			}

			return Result.Ambiguous;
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

		public String getNumberString() {
			return number;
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
