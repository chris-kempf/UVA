package com.kempf.algo.worldcode.ins1;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.StringTokenizer;

public class Solution {
	private StringBuilder buffer = new StringBuilder( 16384 );

	void solve() throws IOException {
		InputReader reader = new InputReader( System.in );
		int N = reader.nextInt();

		int[] a = new int[ N ];
		for ( int i = 0; i < N; ++i ) {
			a[i] = reader.nextInt();
		}

		int targ = a[N - 1];
		boolean sorted = false;
		int n = N - 1;

		while ( !sorted && n > 0 ) {
			if ( targ < a[n - 1] ) {
				a[n] = a[n - 1];
			} else {
				a[n] = targ;
				sorted = true;
			}

			append( N, a );
			--n;
		}

		if ( !sorted ) {
			a[0] = targ;
			append( N, a );
		}
		
		System.out.print( buffer );
	}

	private void append( int N, int[] a ) {
		for ( int i = 0; i < N; ++i ) {
			if ( i > 0 ) {
				buffer.append( ' ' );
			}
			buffer.append( a[i] );
		}
		buffer.append( '\n' );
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
