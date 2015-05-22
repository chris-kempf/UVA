package com.kempf.uva530;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.math.BigInteger;
import java.util.StringTokenizer;

class CopyOfMain {

	private static final int LEN = 2000;

	private static long[][] nk;

	static {
		nk = new long[ LEN ][ LEN ];
		for ( int i = 1; i < LEN; ++i ) {
			nk[i][1] = 1;
			nk[i][i] = 1;
		}

		for ( int n = 2; n < LEN; ++n ) {
			for ( int k = 2; k < n; ++k ) {
				nk[n][k] = nk[n - 1][k - 1] + nk[n - 1][k];
			}
		}
	}

	void solve() throws IOException {
		InputReader reader = new InputReader( System.in );

		while ( true ) {
			int n = reader.nextInt();
			int k = reader.nextInt();

			if ( n == 0 && k == 0 ) {
				break;
			}

			if ( k == 0 ) {
				System.out.println( 1 );
			} else if ( n == k ) {
				System.out.println( 1 );
			} else if ( k == 1 ) {
				System.out.println( n );
			} else if ( n + 1 >= LEN ) {
				calc( n, k );
			} else {
				System.out.println( nk[n + 1][k + 1] );
			}
		}
	}

	private void calc( int n, int k ) {
		BigInteger nFact = fallingFactorial( n, k );

		BigInteger kFact = fallingFactorial( k, 1 );
		System.out.println( nFact.divide( kFact ).toString() );
	}

	private BigInteger fallingFactorial( int n, int k ) {
		BigInteger fact = BigInteger.valueOf( n );
		--n;

		while ( n > k ) {
			fact = fact.multiply( BigInteger.valueOf( n ) );
			--n;
		}

		return fact;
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
		CopyOfMain solver = new CopyOfMain();

		try {
			solver.solve();
		} catch ( Throwable t ) {
			t.printStackTrace();
		}
	}

}
