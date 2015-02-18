package com.kempf.uva185;

import java.io.IOException;
import java.util.Arrays;
import java.util.HashMap;
import java.util.HashSet;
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

	private static class Substitution {
		private int[] perm;

		public Substitution( int[] perm ) {
			this.perm = perm;
		}

		@Override
		public int hashCode() {
			final int prime = 31;
			int result = 1;
			result = prime * result + Arrays.hashCode( perm );
			return result;
		}

		@Override
		public boolean equals( Object obj ) {
			if ( this == obj )
				return true;
			if ( obj == null )
				return false;
			if ( getClass() != obj.getClass() )
				return false;
			Substitution other = (Substitution) obj;
			if ( !Arrays.equals( perm, other.perm ) )
				return false;
			return true;
		}

	}

	private static class SubstitutionPossibilities {
		private Map<Integer, Set<Substitution>> numeralsToSubs = new HashMap<Integer, Set<Substitution>>();

		public SubstitutionPossibilities() {
			init();
		}

		private void init() {
			initMap();
			PermutationGenerator permGen = new DijkstrasPermutationGenerator( getPermArray() );

			while ( permGen.hasNextPermutation() ) {
				Permutation perm = permGen.nextPermutation();
				int[] indices = perm.getPermIndices();

				for ( int len = 1; len <= 10; ++len ) {
					numeralsToSubs.get( len ).add( getSubForLength( len, indices ) );
				}
			}

		}

		private Substitution getSubForLength( int len, int[] perm ) {
			int[] sub = new int[ len ];
			System.arraycopy( perm, 0, sub, 0, len );
			return new Substitution( sub );
		}

		private int[] getPermArray() {
			int[] perms = new int[ 10 ];

			for ( int i = 0; i < perms.length; ++i ) {
				perms[i] = i;
			}

			return perms;
		}

		private void initMap() {
			numeralsToSubs.put( 1, new HashSet<Substitution>() );
			numeralsToSubs.put( 2, new HashSet<Substitution>() );
			numeralsToSubs.put( 3, new HashSet<Substitution>() );
			numeralsToSubs.put( 4, new HashSet<Substitution>() );
			numeralsToSubs.put( 5, new HashSet<Substitution>() );
			numeralsToSubs.put( 6, new HashSet<Substitution>() );
			numeralsToSubs.put( 7, new HashSet<Substitution>() );
			numeralsToSubs.put( 8, new HashSet<Substitution>() );
			numeralsToSubs.put( 9, new HashSet<Substitution>() );
			numeralsToSubs.put( 10, new HashSet<Substitution>() );
		}
	}

	private static class ValidSum {
		private int one;
		private int two;
		private int sum;

		public ValidSum( int one, int two, int sum ) {
			this.one = one;
			this.two = two;
			this.sum = sum;
		}

		@Override
		public int hashCode() {
			final int prime = 31;
			int result = 1;
			result = prime * result + one;
			result = prime * result + sum;
			result = prime * result + two;
			return result;
		}

		@Override
		public boolean equals( Object obj ) {
			if ( this == obj )
				return true;
			if ( obj == null )
				return false;
			if ( getClass() != obj.getClass() )
				return false;
			ValidSum other = (ValidSum) obj;
			if ( one != other.one )
				return false;
			if ( sum != other.sum )
				return false;
			if ( two != other.two )
				return false;
			return true;
		}

	}

	private static class ArabicSum {

		public Result getResult( String addendOne, String addendTwo, String sum ) {
			Map<Character, Integer> charToPermIndex = getUsedNumerals( addendOne, addendTwo, sum );
			char[] one = addendOne.toCharArray();
			char[] two = addendTwo.toCharArray();
			char[] three = sum.toCharArray();
			Set<Character> leadingNumerals = getLeadingNumerals( addendOne, addendTwo, sum );
			PermutationGenerator permGen = new DijkstrasPermutationGenerator( getPermArray() );
			int validSums = 0;
			Set<ValidSum> validSumSet = new HashSet<ValidSum>();

			while ( permGen.hasNextPermutation() ) {
				Permutation perm = permGen.nextPermutation();

				if ( haveZerosAsLeadingNumeral( perm, leadingNumerals, charToPermIndex ) ) {
					continue;
				}
				if ( isPermValidAssignment( perm, one, two, three, charToPermIndex, validSumSet ) ) {
					++validSums;
				}
			}

			if ( validSums == 0 ) {
				return Result.Impossible;
			} else if ( validSums == 1 ) {
				return Result.Valid;
			}

			return Result.Ambiguous;
		}

		private boolean haveZerosAsLeadingNumeral( Permutation perm, Set<Character> leadingNumerals, Map<Character, Integer> charToPermIndex ) {
			for ( char c : leadingNumerals ) {
				if ( perm.getPermIndices()[charToPermIndex.get( c )] == 0 ) {
					return true;
				}
			}

			return false;
		}

		private int[] getPermArray() {
			int[] perms = new int[ 10 ];

			for ( int i = 0; i < perms.length; ++i ) {
				perms[i] = i;
			}

			return perms;
		}

		private boolean isPermValidAssignment( Permutation perm, char[] one, char[] two, char[] sum, Map<Character, Integer> charToPermIndex,
				Set<ValidSum> validSumSet ) {
			int oneInt = getNumber( perm, one, charToPermIndex );
			int twoInt = getNumber( perm, two, charToPermIndex );
			int onePlusTwo = oneInt + twoInt;
			int sumValue = getNumber( perm, sum, charToPermIndex );

			if ( onePlusTwo == sumValue ) {
				ValidSum validSum = new ValidSum( oneInt, twoInt, sumValue );

				if ( !validSumSet.contains( validSum ) ) {
					validSumSet.add( validSum );
					return true;
				}
			}
			
			return false;
		}

		private int getNumber( Permutation perm, char[] num, Map<Character, Integer> charToPermIndex ) {
			int mult = 1;
			int number = 0;

			for ( int i = num.length - 1; i >= 0; --i ) {
				int indexOfChar = charToPermIndex.get( num[i] );
				number += perm.getPermIndices()[indexOfChar] * mult;
				mult *= 10;
			}

			return number;
		}

		private Map<Character, Integer> getUsedNumerals( String addendOne, String addendTwo, String sum ) {
			Set<Character> numerals = new HashSet<Character>();

			addNumerals( addendOne, numerals );
			addNumerals( addendTwo, numerals );
			addNumerals( sum, numerals );

			Map<Character, Integer> numeralToPermIndex = new HashMap<Character, Integer>();
			int idx = 0;
			for ( char c : numerals ) {
				numeralToPermIndex.put( c, idx++ );
			}

			return numeralToPermIndex;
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

	private static class DijkstrasPermutationGenerator implements PermutationGenerator {
		private int[] indices;
		private int i;
		private int j;

		public DijkstrasPermutationGenerator( int[] indices ) {
			this.indices = indices;
		}

		@Override
		public boolean hasNextPermutation() {
			int N = indices.length;
			i = N - 1;
			while ( i > 0 && indices[i - 1] >= indices[i] ) {
				--i;
			}

			j = N;

			while ( i > 0 && j > 0 && indices[j - 1] <= indices[i - 1] ) {
				--j;
			}

			return i > 0 && j > 0;
		}

		@Override
		public Permutation nextPermutation() {
			swap( i - 1, j - 1 );

			i++;
			j = indices.length;
			while ( i < j ) {
				swap( i - 1, j - 1 );
				i++;
				j--;
			}

			return new Permutation( indices );
		}

		private void swap( int i, int j ) {
			int temp = indices[i];
			indices[i] = indices[j];
			indices[j] = temp;
		}

	}

	private static class Permutation {
		private final int[] permIndices;

		public Permutation( int[] permIndices ) {
			this.permIndices = permIndices;
		}

		public int[] getPermIndices() {
			return permIndices;
		}

		@Override
		public String toString() {
			return "Permutation [permIndices=" + Arrays.toString( permIndices ) + "]";
		}

		@Override
		public int hashCode() {
			final int prime = 31;
			int result = 1;
			result = prime * result + Arrays.hashCode( permIndices );
			return result;
		}

		@Override
		public boolean equals( Object obj ) {
			if ( this == obj )
				return true;
			if ( obj == null )
				return false;
			if ( getClass() != obj.getClass() )
				return false;
			Permutation other = (Permutation) obj;
			if ( !Arrays.equals( permIndices, other.permIndices ) )
				return false;
			return true;
		}

	}

	private static interface PermutationGenerator {

		public boolean hasNextPermutation();

		public Permutation nextPermutation();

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
