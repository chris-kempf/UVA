package com.kempf.uva185;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.PrintWriter;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

import junit.framework.TestCase;

import com.kempf.uva185.Main.ArabicSum;
import com.kempf.uva185.Main.Result;
import com.kempf.uva185.Main.RomanNumber;
import com.kempf.uva185.Main.Substitution;
import com.kempf.uva185.Main.SubstitutionHelper;
import com.kempf.uva185.Main.SubstitutionManager;

public class TestMain extends TestCase {

	public void testSubstitution() {
		Substitution sub = new Substitution();
		assertEquals( 10, sub.unSubbedNumbers().size() );
		assertEquals( 0, sub.getSub( (char) 0 ) );

		sub.addSub( 'I', 2 );
		assertEquals( 2, sub.getSub( 'I' ) );
	}

	public void testSubstitutionEquality() {
		Substitution sub1 = new Substitution();
		sub1.addSub( 'M', 1 );
		sub1.addSub( 'X', 9 );
		sub1.addSub( 'C', 8 );

		Substitution sub2 = new Substitution();
		sub2.addSub( 'M', 1 );
		sub2.addSub( 'X', 9 );
		sub2.addSub( 'C', 8 );

		assertEquals( sub2, sub1 );

		Substitution sub3 = new Substitution();
		sub3.addSub( 'M', 8 );
		sub3.addSub( 'X', 9 );
		sub3.addSub( 'C', 1 );
		assertNotSame( sub2, sub3 );
	}

	public void testSubManager() {
		SubstitutionManager manager = new SubstitutionManager( "XX", "XX", "MXC" );
		Substitution sub = new Substitution();
		sub.addSub( 'M', 1 );
		sub.addSub( 'X', 9 );
		sub.addSub( 'C', 8 );

		assertTrue( manager.validForSub( sub ) );

		sub = new Substitution();
		sub.addSub( 'M', 8 );
		sub.addSub( 'X', 9 );
		sub.addSub( 'C', 1 );
		assertFalse( manager.validForSub( sub ) );
	}

	public void testSubManagerTwo() {
		SubstitutionManager manager = new SubstitutionManager( "X", "X", "X" );
		Substitution sub = new Substitution();
		sub.addSub( 'X', 1 );

		assertFalse( manager.validForSub( sub ) );
	}

	public void testSubHelper() {
		SubstitutionHelper helper = new SubstitutionHelper();

		Substitution sub = new Substitution();
		sub.addSub( 'M', 1 );
		Set<Character> leading = new HashSet<Character>();
		Set<Character> romans = new HashSet<Character>();
		List<Substitution> subList = helper.getValidSubs( sub, romans, leading );

		assertEquals( 1, subList.size() );

		romans.add( 'I' );
		romans.add( 'M' );
		subList = helper.getValidSubs( sub, romans, leading );
		assertEquals( 10, subList.size() );

		romans.add( 'V' );
		assertEquals( 73, helper.getValidSubs( sub, romans, leading ).size() );

		leading.add( 'V' );
		leading.add( 'I' );
	}

	public void testRomanNumber() {
		assertEquals( 1993, new RomanNumber( "MDCCCCLXXXXIII" ).getNumber() );
		assertEquals( 1993, new RomanNumber( "MXMIII" ).getNumber() );
		assertEquals( 294, new RomanNumber( "CCXCIV" ).getNumber() );
		assertEquals( 299, new RomanNumber( "CCXCIX" ).getNumber() );
		assertEquals( 299, new RomanNumber( "CCIC" ).getNumber() );
	}

	public void testArabicSum() {
		ArabicSum sum = new ArabicSum();

		assertSame( Result.Valid, sum.getResult( "XX", "XX", "MXC" ) );
		assertSame( Result.Ambiguous, sum.getResult( "V", "V", "X" ) );
		assertSame( Result.Impossible, sum.getResult( "X", "X", "XX" ) );
		assertSame( Result.Impossible, sum.getResult( "MXMIII", "CCXCIX", "MCMXCIII" ) );
	}

	public void testGenerateTestFile() {
		try {
			List<RomanNumber> romans = getNumerals();
			PrintWriter input = new PrintWriter( new FileWriter( "rsc/input.txt" ) );

			ArabicSum sum = new ArabicSum();
			int romSum = 0;
			int ambigArabic = 0;
			int impossibleArabic = 0;
			int validArabic = 0;
			for ( int i = 0; i < 100; ++i ) {
				RomanNumber one = romans.get( i );
           
				for ( int j = 0; j < 100; ++j ) {
					RomanNumber two = romans.get( j );

					for ( int k = 0; k < 100; ++k ) {
						RomanNumber three = romans.get( k );

						if ( one.getNumber() + two.getNumber() == three.getNumber() && romSum < 100 ) {
							++romSum;
							input.println( one.getNumberString() + "+" + two.getNumberString() + "=" + three.getNumberString() );
							continue;
						}

						Result res = sum.getResult( one.getNumberString(), two.getNumberString(), three.getNumberString() );

						if ( res == Result.Ambiguous && ambigArabic < 100 ) {
							input.println( one.getNumberString() + "+" + two.getNumberString() + "=" + three.getNumberString() );
							++ambigArabic;
						}

						if ( res == Result.Impossible && impossibleArabic < 100 ) {
							input.println( one.getNumberString() + "+" + two.getNumberString() + "=" + three.getNumberString() );
							++impossibleArabic;
						}

						if ( res == Result.Valid && validArabic < 100 ) {
							input.println( one.getNumberString() + "+" + two.getNumberString() + "=" + three.getNumberString() );
							++validArabic;
						}
					}
				}
			}

			input.close();
		} catch ( Throwable t ) {
			t.printStackTrace();
		}
	}

	public void testRomanSums() {
		List<RomanNumber> romans = getNumerals();

		for ( int i = 75; i < 80; ++i ) {
			RomanNumber one = romans.get( i );

			for ( int j = 85; j < 90; ++j ) {
				RomanNumber two = romans.get( j );

				for ( int k = 160; k < 170; ++k ) {
					RomanNumber three = romans.get( k );
					System.out.println( one.getNumberString() + "+" + two.getNumberString() + "=" + three.getNumberString() );
				}
			}
		}
	}

	private List<RomanNumber> getNumerals() {
		List<RomanNumber> numbers = new ArrayList<RomanNumber>();
		try {
			BufferedReader reader = new BufferedReader( new FileReader( "rsc/roms.txt" ) );
			String line = null;

			while ( ( line = reader.readLine() ) != null ) {
				line = line.trim();

				if ( line.isEmpty() ) {
					continue;
				}

				String[] numChunks = line.split( " " );
				numbers.add( new RomanNumber( numChunks[1] ) );
			}

			reader.close();
		} catch ( Throwable t ) {
			t.printStackTrace();
		}

		return numbers;
	}

}
