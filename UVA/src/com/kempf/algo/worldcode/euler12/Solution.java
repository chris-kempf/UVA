package com.kempf.algo.worldcode.euler12;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.StringTokenizer;

public class Solution {
	private StringBuilder buffer = new StringBuilder( 16384 );

	void solve() throws IOException {
		InputReader reader = new InputReader( System.in );
		int T = reader.nextInt();

		for ( int t = 0; t < T; ++t ) {
			int n = f( reader.nextInt() );
			buffer.append( n * ( n + 1 ) / 2 ).append( '\n' );
		}

		System.out.print( buffer );
	}

	private int f( int N ) {
		int cnt = 0;

		for ( int i = 1; cnt <= N; i++ ) {
			if ( i % 2 == 0 ) {
				cnt = count( i / 2 ) * count( i + 1 );
			} else {
				cnt = count( i ) * count( ( i + 1 ) / 2 );
			}

			if ( cnt > N ) {
				return i;
			}
		}

		return 0;
	}

	private int count( int n ) {
		int result = 0;
		for ( int i = 1; i * i <= n; i++ ) {
			if ( n % i == 0 ) {
				result += 2;

				if ( n / i == i ) {
					result--;
				}
			}
		}

		return result;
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
