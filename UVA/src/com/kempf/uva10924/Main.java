package com.kempf.uva10924;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.HashSet;
import java.util.Set;
import java.util.StringTokenizer;

class Main {

	void solve() throws IOException {
		String input;
		Set<Integer> ps = primesToN( 4000 );
		ps.add( 1 );

		while ( ( input = Main.readln() ) != null ) {
			int val = 0;

			for ( char c : input.toCharArray() ) {
				if ( Character.isUpperCase( c ) ) {
					val += c - 'A' + 27;
				} else {
					val += c - 'a' + 1;
				}
			}

			if ( ps.contains( val ) ) {
				System.out.println( "It is a prime word." );
			} else {
				System.out.println( "It is not a prime word." );
			}
		}
	}

	private Set<Integer> primesToN( int N ) {
		Set<Integer> primes = new HashSet<Integer>();
		int[] sieve = new int[ N ];
		int limit = (int) Math.sqrt( N );

		for ( int i = 2; i < limit; ++i ) {
			for ( int j = i + i; j < N; j += i ) {
				sieve[j] = 1;
			}
		}

		for ( int i = 2; i < sieve.length; ++i ) {
			if ( sieve[i] == 0 ) {
				primes.add( i );
			}
		}

		return primes;
	}

	private static BufferedReader br = new BufferedReader( new InputStreamReader( System.in ), 65536 );

	static String readln() throws IOException {
		return br.readLine();
	}

	static class InputReader {
		private BufferedReader reader;
		private StringTokenizer tokenizer;

		public InputReader( InputStream stream ) {
			reader = new BufferedReader( new InputStreamReader( stream ) );
			tokenizer = null;
		}

		public String next() {
			while ( tokenizer == null || !tokenizer.hasMoreTokens() ) {
				try {
					tokenizer = new StringTokenizer( reader.readLine() );
				} catch ( Throwable e ) {
					return null;
				}

			}

			return tokenizer.nextToken();
		}

		public int nextInt() {
			String next = next();

			if ( next == null ) {
				return -1;
			}

			return Integer.parseInt( next );
		}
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
