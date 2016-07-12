package com.kempf.algo.worldcode.dojo.maxsub;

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

		for ( int i = 0; i < T; ++i ) {
			int N = reader.nextInt();
			int maxContiguous = 0;
			int maxSoFar = 0;
			int totalPos = 0;
			int smallestNeg = Integer.MAX_VALUE;

			for ( int n = 0; n < N; ++n ) {
				int next = reader.nextInt();
				maxSoFar += next;
				
				if ( next > 0 ) {
					totalPos += next;
				} else if ( Math.abs( next ) < smallestNeg ) {
					smallestNeg = Math.abs( next );
				}

				if ( maxSoFar < 0 ) {
					maxSoFar = 0;
				}

				if ( maxSoFar > maxContiguous ) {
					maxContiguous = maxSoFar;
				}
			}

			if ( maxContiguous == 0 ) {
				buffer.append( -smallestNeg ).append( ' ' ).append( -smallestNeg ).append( '\n' );
			} else {
				buffer.append( maxContiguous ).append( ' ' ).append( totalPos ).append( '\n' );
			}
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
