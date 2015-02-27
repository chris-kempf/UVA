package com.kempf.uva160;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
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

		for ( int pIdx = 0; pIdx < primes.size(); ++pIdx ) {
			int nextPrime = primes.get( pIdx );

			for ( int i = nextPrime; i < primeCounts.length; i += nextPrime ) {
				++primeCounts[nextPrime];
			}
		}

		for ( int prime : primes ) {
			if ( prime > fact ) {
				break;
			}

			System.out.print( primeCounts[prime] + " " );
		}

		System.out.println();
	}

	private List<Integer> primesTo100() {
		int[] sieve = new int[ 100 ];

		for ( int i = 2; i < sieve.length; ++i ) {
			for ( int j = i * i; j < sieve.length; j *= i ) {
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
