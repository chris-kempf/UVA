package com.kempf.uva153;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.math.BigInteger;

class Main {

	void solve() throws IOException {
		String perm;

		while ( ( perm = Main.readln() ) != null ) {
			if ( perm.startsWith( "#" ) ) {
				break;
			}

			perm = perm.trim();
			int[] inversionVector = getInversionVector( perm );
			System.out.println( String.format( "%10d", getPermutationNumber( inversionVector, perm ) ) );
		}
	}

	private int getPermutationNumber( int[] inversions, String perm ) {
		int factStart = inversions.length - 1;
		BigInteger factoradicNumber = BigInteger.ZERO;
		BigInteger[] factorialBases = getFactorialBases( perm );

		for ( int i = 0; i < inversions.length; ++i ) {
			if ( inversions[i] > 0 ) {
				factoradicNumber = factoradicNumber.add( factorial( factStart - i ).divide( factorialBases[i] ).multiply(
						BigInteger.valueOf( inversions[i] ) ) );
			}
		}

		return factoradicNumber.intValue() + 1;
	}

	private int getEvenExtra( String perm ) {
		return 0;
	}
	
	private BigInteger[] getFactorialBases( String perm ) {
		BigInteger[] bases = new BigInteger[ perm.length() ];

		for ( int i = 0; i < perm.length(); ++i ) {
			bases[i] = getFactorialBase( perm, i );
		}

		return bases;
	}

	private BigInteger getFactorialBase( String perm, int startIdx ) {
		int[] counts = getCounts( perm, startIdx );
		BigInteger base = BigInteger.ONE;
		
		for ( int i = 0; i < counts.length; ++i ) {
			if ( counts[i] > 0 ) {
				base = base.multiply( factorial( counts[i] ) );
			}
		}

		return base;
	}

	private int[] getCounts( String perm, int startIdx ) {
		int[] counts = new int[ 26 ];
		char[] chars = perm.toCharArray();

		for ( int i = startIdx; i < chars.length; ++i ) {
			++counts[chars[i] - 'a'];
		}

		return counts;
	}

	private BigInteger factorial( int n ) {
		BigInteger fact = BigInteger.ONE;

		for ( int i = 2; i <= n; ++i ) {
			fact = fact.multiply( BigInteger.valueOf( i ) );
		}

		return fact;
	}

	private int[] getInversionVector( String perm ) {
		int[] invs = new int[ perm.length() ];
		char[] permChars = perm.toCharArray();

		for ( int i = 0; i < permChars.length; ++i ) {
			int inversions = 0;

			for ( int j = i + 1; j < permChars.length; ++j ) {
				if ( permChars[i] > permChars[j] ) {
					++inversions;
				}
			}

			invs[i] = inversions;
		}

		return invs;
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
