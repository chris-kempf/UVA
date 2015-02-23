package com.kempf.uva153;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;

class MainOriginal {

	void solve() throws IOException {
		String perm;

		while ( ( perm = readNextNonEmptyLine() ) != null ) {
			if ( perm.startsWith( "#" ) ) {
				break;
			}

			perm = perm.trim();
			int[] inversionVector = getInversionVector( perm );
			System.out.println( String.format( "%10d", getPermutationNumber( inversionVector, perm ) ) );
		}
	}

	private long getPermutationNumber( int[] inversions, String perm ) {
		int factStart = inversions.length - 1;
		long factoradicNumber = 0;
		long[] factorialBases = getFactorialBases( perm );

		for ( int i = 0; i < inversions.length; ++i ) {
			if ( inversions[i] > 0 ) {
				factoradicNumber += factorial( factStart - i ) / factorialBases[i] * inversions[i];
			}
		}

		return factoradicNumber + 1;
	}

	private long[] getFactorialBases( String perm ) {
		long[] bases = new long[ perm.length() ];

		for ( int i = 0; i < perm.length(); ++i ) {
			bases[i] = getFactorialBase( perm, i );
		}

		return bases;
	}

	private long getFactorialBase( String perm, int startIdx ) {
		int[] counts = new int[ 26 ];
		char[] chars = perm.toCharArray();

		for ( int i = startIdx; i < chars.length; ++i ) {
			++counts[chars[i] - 'a'];
		}

		long base = 1;
		for ( int i = 0; i < counts.length; ++i ) {
			if ( counts[i] > 0 ) {
				base *= factorial( counts[i] );
			}
		}

		return base;
	}

	private long factorial( int n ) {
		long fact = 1;

		for ( int i = 2; i <= n; ++i ) {
			fact *= i;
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

	private String readNextNonEmptyLine() throws IOException {
		String input = MainOriginal.readln();

		while ( input.trim().isEmpty() ) {
			input = MainOriginal.readln();
		}

		return input;
	}

	private static BufferedReader br = new BufferedReader( new InputStreamReader( System.in ), 65536 );

	static String readln() throws IOException {
		return br.readLine();
	}

	public static void main( String args[] ) {
		MainOriginal solver = new MainOriginal();

		try {
			solver.solve();
		} catch ( Throwable t ) {
			t.printStackTrace();
		}
	}

}
