package com.kempf.uva153;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.math.BigInteger;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

class Main {

	void solve() throws IOException {
		String perm;

		while ( ( perm = Main.readln() ) != null ) {
			if ( perm.startsWith( "#" ) ) {
				break;
			}

			System.out.println( String.format( "%10d", countPermutations( perm.trim() ) ) );
		}
	}

	private int countPermutations( String perm ) {
		if ( perm.length() == 1 ) {
			return 1;
		}

		char[] lets = perm.toCharArray();
		char first = lets[0];
		Arrays.sort( lets );
		int perms = 0;

		for ( char ch : uniqueSortedChars( perm ) ) {
			if ( ch < first ) {
				perms += countPerms( ch, lets );
			}
		}

		return perms + countPermutations( perm.substring( 1 ) );
	}

	private int countPerms( char charToRemove, char[] letters ) {
		int n = letters.length - 1;
		BigInteger factorialTop = factorial( n );
		int[] counts = getCounts( letters );
		--counts[charToRemove - 'a'];

		BigInteger factorialBottom = BigInteger.ONE;
		for ( int i = 0; i < counts.length; ++i ) {
			if ( counts[i] > 1 ) {
				factorialBottom = factorialBottom.multiply( factorial( counts[i] ) );
			}
		}

		return factorialTop.divide( factorialBottom ).intValue();
	}

	private List<Character> uniqueSortedChars( String perm ) {
		Set<Character> chars = new HashSet<Character>();

		for ( char c : perm.toCharArray() ) {
			chars.add( c );
		}

		List<Character> charList = new ArrayList<Character>( chars );
		Collections.sort( charList );
		return charList;
	}

	private int[] getCounts( char[] chars ) {
		int[] counts = new int[ 26 ];

		for ( int i = 0; i < chars.length; ++i ) {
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
