package com.kempf.uva530;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.StringTokenizer;

class Main {

	void solve() throws IOException {
		InputReader reader = new InputReader( System.in );

		while ( true ) {
			int n = reader.nextInt();
			int k = reader.nextInt();

			if ( n == 0 && k == 0 ) {
				break;
			}

			nChooseK( n, k );
		}
	}

	private void nChooseK( int n, int k ) {
		if ( k == 0 ) {
			System.out.println( 1 );
		} else if ( n == k ) {
			System.out.println( 1 );
		} else {
			long num = n;
			long denom = 1;
			long last = 1;

			if ( k > n / 2 ) {
				k = n - k;
			}
			
			for ( int i = 1; i <= k; ++i ) {
				Fraction res = new Fraction( last, 1 ).mult( new Fraction( num, denom ) );
				last = res.num;
				--num;
				++denom;
			}

			System.out.println( last );
		}
	}

	private static class Fraction {
		private long num;
		private long denom;

		public Fraction( long num, long denom ) {
			this.num = num;
			this.denom = denom;

			lowestTerms();
		}

		public Fraction sub( Fraction other ) {
			return new Fraction( num * other.denom - denom * other.num, denom * other.denom );
		}

		public Fraction div( Fraction other ) {
			return new Fraction( num * other.denom, denom * other.num );
		}

		public Fraction mult( Fraction other ) {
			return new Fraction( num * other.num, denom * other.denom );
		}

		public Fraction add( Fraction other ) {
			return new Fraction( num * other.denom + denom * other.num, denom * other.denom );
		}

		private void lowestTerms() {
			long gcd = gcd( Math.abs( num ), Math.abs( denom ) );

			num /= gcd;
			denom /= gcd;
		}

		private long gcd( long a, long b ) {
			while ( b != 0 ) {
				long t = b;
				b = a % b;
				a = t;
			}

			return a;
		}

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
