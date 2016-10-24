package com.kempf.algo.worldcode.sears.B;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.StringTokenizer;

public class Solution {
	private static final char[] alpha = "abcdefghijklmnopqrstuvwxyz".toCharArray();

	private StringBuilder buffer = new StringBuilder( 16384 );

	void solve() throws IOException {
		InputReader reader = new InputReader( System.in );
		int T = reader.nextInt();
		StringBuilder ham = new StringBuilder( 100000 );

		for ( int t = 0; t < T; ++t ) {
			String s = reader.next();
			int K = reader.nextInt();
			int hamIdx = 0;
			boolean[] changed = new boolean[ s.length() ];

			while ( K > 0 ) {
				ham.setLength( 0 );

				if ( hamIdx == 0 ) {
					for ( int i = 0, len = s.length(); i < len; ++i ) {
						if ( !changed[i] && K > 0 && s.charAt( i ) != alpha[hamIdx] ) {
							ham.append( alpha[hamIdx] );
							--K;
							changed[i] = true;
						} else {
							ham.append( s.charAt( i ) );
						}
					}
				} else {
					ham.append( s );
					for ( int i = s.length() - 1; i >= 0; --i ) {
						if ( !changed[i] && K > 0 && s.charAt( i ) != alpha[hamIdx] ) {
							ham.delete( i, i + 1 );
							ham.insert( i, alpha[hamIdx] );
							--K;
						} else {
							ham.delete( i, i + 1 );
							ham.insert( i, s.charAt( i ) );
						}
					}
				}

				++hamIdx;
				s = ham.toString();
			}

			buffer.append( s ).append( '\n' );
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
