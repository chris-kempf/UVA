package com.kempf.algo.worldcode.dojo.missing;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.StringTokenizer;

public class Solution {
	private StringBuilder buffer = new StringBuilder( 16384 );
	private InputReader reader;

	void solve() throws IOException {
		reader = new InputReader( System.in );
		int N = reader.nextInt();
		int[] nct = new int[ 10001 ];
		count( nct, N );

		int M = reader.nextInt();
		int[] mct = new int[ 10001 ];
		count( mct, M );

		boolean appened = false;
		for ( int i = 1; i <= 10000; ++i ) {
			if ( mct[i] != nct[i] ) {
				if ( appened ) {
					buffer.append( ' ' );
				}

				buffer.append( i );
				appened = true;
			}
		}

		buffer.append( '\n' );
		System.out.print( buffer );
	}

	private void count( int[] cts, int N ) {
		for ( int n = 0; n < N; ++n ) {
			++cts[reader.nextInt()];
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
