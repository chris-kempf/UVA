package com.kempf.uva160;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.math.BigInteger;
import java.util.ArrayList;
import java.util.List;
import java.util.StringTokenizer;

class Main {

	void solve() throws IOException {
		String input;
		StringTokenizer data;

		List<Integer> primes = primesTo100();
		while ( ( input = Main.readln() ) != null ) {
			data = new StringTokenizer( input );
			int fact = Integer.parseInt( data.nextToken() );

			if ( fact == 0 ) {
				break;
			}

			getPrimes( fact, primes );
		}
	}

	private void getPrimes( int fact, List<Integer> primes ) {
		int[] primeCounts = new int[ fact + 1 ];

		BigInteger factorial = getFactorial( fact );
		for ( int pIdx = 0; pIdx < primes.size(); ++pIdx ) {
			int nextPrime = primes.get( pIdx );

			if ( nextPrime >= primeCounts.length ) {
				break;
			}

			int primeCount = 0;
			BigInteger nextPrimeBiggie = BigInteger.valueOf( nextPrime );
			while ( factorial.mod( nextPrimeBiggie ).equals( BigInteger.ZERO ) ) {
				++primeCount;
				factorial = factorial.divide( nextPrimeBiggie );
			}

			primeCounts[nextPrime] = primeCount;
		}

		print( primeCounts, fact, primes );
	}

	private void print( int[] primeCounts, int fact, List<Integer> primes ) {
		System.out.print( String.format( "%3d! =", fact ) );
		int numsOnLine = 0;

		for ( int prime : primes ) {
			if ( prime > fact ) {
				break;
			}

			if ( numsOnLine == 15 ) {
				System.out.println();
				System.out.print( "      " );
			}

			System.out.print( String.format( "%3d", primeCounts[prime] ) );
			++numsOnLine;
		}

		System.out.println();
	}

	private BigInteger getFactorial( int fact ) {
		BigInteger faq = BigInteger.ONE;

		for ( int i = 2; i <= fact; ++i ) {
			faq = faq.multiply( BigInteger.valueOf( i ) );
		}

		return faq;
	}

	private List<Integer> primesTo100() {
		int[] sieve = new int[ 100 ];

		for ( int i = 2; i < sieve.length; ++i ) {
			for ( int j = i + i; j < sieve.length; j += i ) {
				sieve[j] = 1;
			}
		}

		List<Integer> primes = new ArrayList<Integer>();
		for ( int i = 2; i < sieve.length; ++i ) {
			if ( sieve[i] == 0 ) {
				primes.add( i );
			}
		}

		return primes;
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
