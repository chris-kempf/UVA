package com.kempf.algo.worldcode.dojo.sherlockagain;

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
			int N = reader.nextInt();
			int[] ns = new int[ N ];
			long[] sr = new long[ N ];
			long sum = 0;

			for ( int n = 0; n < N; ++n ) {
				ns[n] = reader.nextInt();
				sum += ns[n];
				sr[n] = sum;
			}

			long[] sl = new long[ N ];
			sum = 0;
			for ( int n = N - 1; n >= 0; --n ) {
				sum += ns[n];
				sl[n] = sum;
			}

			boolean eqs = false;
			for ( int i = 0; i < N; ++i ) {
				if ( sr[i] == sl[i] ) {
					eqs = true;
				}
			}

			buffer.append( eqs ? "YES" : "NO" ).append( '\n' );
		}
		System.out.print( buffer );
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
