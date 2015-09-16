package com.kempf.uva960;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.HashSet;
import java.util.Set;
import java.util.StringTokenizer;

class Main {
	private static Set<Integer> ps;

	static {
		ps = primesToN( 20000 );
	}

	private StringBuilder aux = new StringBuilder( 128 );
	private StringBuilder buffer = new StringBuilder( 16384 );

	void solve() throws IOException {
		InputReader reader = new InputReader( System.in );
		int cases = reader.nextInt();

		for ( int i = 0; i < cases; ++i ) {
			int a = reader.nextInt();
			int b = reader.nextInt();

			boolean gaussianPrime = false;
			if ( a == 0 ) {
				if ( pMod4Equals3( Math.abs( b ) ) ) {
					gaussianPrime = true;
				}
			} else if ( b == 0 ) {
				if ( pMod4Equals3( Math.abs( a ) ) ) {
					gaussianPrime = true;
				}
			} else {
				int norm = a * a + b * b;

				if ( isPrime( norm ) ) {
					gaussianPrime = true;
				}
			}

			if ( gaussianPrime ) {
				buffer.append( "P\n" );
			} else {
				buffer.append( "C\n" );
			}
		}

		System.out.print( buffer );
	}

	private boolean isPrime( int N ) {
		int lim = (int) Math.sqrt( N ) + 1;
		if ( N % 2 == 0 && N != 2 ) {
			return false;
		}

		for ( int i = 3; i <= lim; i += 2 ) {
			if ( N % i == 0 ) {
				return false;
			}
		}

		return true;
	}

	private boolean pMod4Equals3( int p ) {
		return ps.contains( p ) && p % 4 == 3;
	}

	private static Set<Integer> primesToN( int N ) {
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

	static class FastIntInputReader {
		private BufferedReader reader;
		private int idx;
		private String next;
		private int len;

		public FastIntInputReader( InputStream stream ) {
			reader = new BufferedReader( new InputStreamReader( stream ) );
		}

		public void next() throws IOException {
			next = reader.readLine().trim();
			idx = 0;
			len = next.length();
		}

		public int nextInt() throws IOException {
			if ( next == null || idx >= len ) {
				next();
			}

			while ( idx < len && next.charAt( idx ) == ' ' ) {
				++idx;
			}

			int num = 0;
			char ch;
			boolean neg = false;
			while ( idx < len && ( ch = next.charAt( idx ) ) != ' ' ) {
				if ( ch == '-' ) {
					neg = true;
				} else {
					num *= 10;
					num += ch - 48;
				}

				++idx;
			}

			return neg ? -num : num;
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
