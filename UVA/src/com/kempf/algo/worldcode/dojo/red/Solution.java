package com.kempf.algo.worldcode.dojo.red;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.Arrays;
import java.util.StringTokenizer;

public class Solution {
	private StringBuilder buffer = new StringBuilder( 16384 );

	void solve() throws IOException {
		InputReader reader = new InputReader( System.in );
		int N = reader.nextInt();
		int[] cts = ct();
		int[] ans = ans( cts );

		for ( int n = 0; n < N; ++n ) {
			int b = reader.nextInt();
			buffer.append( ans[cts[b]] ).append( '\n' );
		}

		System.out.print( buffer );
	}

	private int[] ans( int[] ct ) {
		int max = ct[40];
		boolean[] ps = new boolean[ max + 1 ];
		Arrays.fill( ps, true );

		for ( int p = 2; p <= max; ++p ) {
			if ( ps[p] ) {
				for ( int mark = p + p; mark <= max; mark += p ) {
					ps[mark] = false;
				}
			}
		}

		int[] pc = new int[ max + 1 ];
		int primes = 0;
		for ( int p = 2; p <= max; ++p ) {
			if ( ps[p] ) {
				++primes;
			}

			pc[p] = primes;
		}

		return pc;
	}

	private int[] ct() {
		int[] cts = new int[ 41 ];

		cts[1] = 1;
		cts[2] = 1;
		cts[3] = 1;
		cts[4] = 2;

		for ( int c = 5; c < cts.length; ++c ) {
			cts[c] = cts[c - 1] + cts[c - 4];
		}

		return cts;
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
