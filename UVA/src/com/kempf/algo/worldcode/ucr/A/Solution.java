package com.kempf.algo.worldcode.ucr.A;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.StringTokenizer;

public class Solution {
	private StringBuilder buffer = new StringBuilder( 16384 );

	void solve() throws IOException {
		InputReader reader = new InputReader( System.in );
		long[] ns = new long[ 5 ];

		long max = 0;
		long min = Long.MAX_VALUE;

		for ( int i = 0; i < 5; ++i ) {
			ns[i] = reader.nextLong();
		}

		for ( int ex = 0; ex < 5; ++ex ) {
			long sum = 0;

			for ( int i = 0; i < 5; ++i ) {
				if ( i != ex ) {
					sum += ns[i];
				}
			}

			if ( sum > max ) {
				max = sum;
			}

			if ( sum < min ) {
				min = sum;
			}
		}

		buffer.append( min ).append( ' ' ).append( max ).append( '\n' );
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
