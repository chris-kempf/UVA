package com.kempf.uva10006;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.ArrayList;
import java.util.List;
import java.util.StringTokenizer;

class Main {
	private static final int MAX = 65000;
	private static boolean[] cars;

	static {
		cars = new boolean[ MAX ];
		boolean[] nonCands = new boolean[ MAX ];

		int numPerfs = (int) Math.round( Math.sqrt( MAX ) );
		List<Integer> ps = primesToN( MAX );
		for ( int i = 2; i <= numPerfs; ++i ) {
			int perf = i * i;

			for ( int j = perf; j < MAX; j += perf ) {
				nonCands[j] = true;
			}
		}

		for ( int i = 3; i < MAX; i += 2 ) {
			if ( nonCands[i] ) {
				continue;
			}

			if ( ps.contains( i ) ) {
				continue;
			}

			boolean passPTest = true;

			for ( int p : ps ) {
				if ( p > i ) {
					break;
				} else {
					if ( i % p == 0 ) {
						if ( ( i - 1 ) % ( p - 1 ) != 0 ) {
							passPTest = false;
							break;
						}
					}
				}
			}

			if ( passPTest ) {
				cars[i] = true;
			}
		}
	}

	void solve() throws IOException {
		InputReader reader = new InputReader( System.in );
		int N;
		StringBuilder buffer = new StringBuilder( 16384 );

		while ( ( N = reader.nextInt() ) != 0 ) {
			if ( cars[N] ) {
				buffer.append( "The number " + N + " is a Carmichael number." );
			} else {
				buffer.append( N ).append( " is normal." );
			}

			buffer.append( '\n' );
		}

		System.out.print( buffer );
	}

	private static List<Integer> primesToN( int N ) {
		List<Integer> primes = new ArrayList<Integer>();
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

	static class InputReader {
		private BufferedReader reader;
		private StringTokenizer tokenizer;

		public InputReader( InputStream stream ) {
			reader = new BufferedReader( new InputStreamReader( stream ) );
			tokenizer = null;
		}

		public String readln() throws IOException {
			return reader.readLine();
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
