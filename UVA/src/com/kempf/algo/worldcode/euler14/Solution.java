package com.kempf.algo.worldcode.euler14;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.StringTokenizer;

public class Solution {
	private StringBuilder buffer = new StringBuilder( 16384 );
	private int[] lens;
	private int[] bests;

	void solve() throws IOException {
		lens = new int[ 5000001 ];
		bests = new int[ 5000001 ];
		best( 5000000 );

		InputReader reader = new InputReader( System.in );
		int T = reader.nextInt();

		for ( int t = 0; t < T; ++t ) {
			buffer.append( best( reader.nextInt() ) ).append( '\n' );
		}

		System.out.print( buffer );
	}

	private int best( int n ) {
		if ( n == 1 ) {
			return 1;
		}

		if ( bests[n] != 0 ) {
			return bests[n];
		}
		
		int len = 0;
		int num = 0;
		for ( int i = 2; i <= n; ++i ) {
			if ( bests[i] == 0 ) {
				int clen = collatz( i );
				if ( clen >= len ) {
					len = clen;
					num = i;
				}

				bests[i] = num;
			}
		}

		return bests[n];
	}

	private int collatz( long n ) {
		if ( n == 1 ) {
			return 0;
		} else if ( n < lens.length && lens[(int) n] > 0 ) {
			return lens[(int) n];
		} else if ( n < lens.length ) {
			if ( n % 2 == 0 ) {
				return lens[(int) n] = 1 + collatz( n / 2 );
			} else {
				return lens[(int) n] = 1 + collatz( 3 * n + 1 );
			}
		} else {
			if ( n % 2 == 0 ) {
				return 1 + collatz( n / 2 );
			} else {
				return 1 + collatz( 3 * n + 1 );
			}
		}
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

		public double nextDouble() {
			String next = next();

			if ( next == null ) {
				return -1;
			}

			return Double.parseDouble( next );
		}

		public long nextLong() {
			String next = next();

			if ( next == null ) {
				return -1;
			}

			return Long.parseLong( next );
		}

		public int nextInt() {
			String next = next();

			if ( next == null ) {
				return -1;
			}

			return Integer.parseInt( next );
		}
	}

	public static void main( String args[] ) throws IOException {
		new Solution().solve();
	}

}
