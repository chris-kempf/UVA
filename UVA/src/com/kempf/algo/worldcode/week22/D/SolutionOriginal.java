package com.kempf.algo.worldcode.week22.D;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.Arrays;
import java.util.StringTokenizer;

public class SolutionOriginal {
	private static final long MOD = 1000000007;

	void solve() throws IOException {
		InputReader reader = new InputReader( System.in );
		int N = reader.nextInt();
		boolean[] ps = sieve( N );
		int[] ns = new int[ N ];

		for ( int n = 0; n < N; ++n ) {
			ns[n] = reader.nextInt();
		}

		long ways = 1;
		for ( int k = 1; k <= N; ++k ) {
			int n = ns[k - 1];

			if ( n == -1 ) {
				ways *= k;
				ways %= MOD;
			} else if ( n >= k ) {
				ways = 0;
				break;
			}
		}

		System.out.println( ways );
	}

	private boolean[] sieve( int N ) {
		boolean[] ps = new boolean[ N + 1 ];
		Arrays.fill( ps, true );
		ps[0] = false;
		ps[1] = false;

		int lim = (int) Math.ceil( Math.sqrt( N ) );
		for ( int inc = 2; inc <= lim; ++inc ) {
			for ( int comp = inc + inc; comp <= N; comp += inc ) {
				ps[comp] = false;
			}
		}

		return ps;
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
		new SolutionOriginal().solve();
	}

}
