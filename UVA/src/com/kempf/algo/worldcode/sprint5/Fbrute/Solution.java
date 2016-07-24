package com.kempf.algo.worldcode.sprint5.Fbrute;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.StringTokenizer;

public class Solution {
	private StringBuilder buffer = new StringBuilder( 16384 );
	private StringBuilder pbuf;
	private String longestPal;

	void solve() throws IOException {
		InputReader reader = new InputReader( System.in );
		pbuf = new StringBuilder( 1024 );
		int Q = reader.nextInt();

		for ( int q = 0; q < Q; ++q ) {
			char[] a = reader.readln().trim().toCharArray();
			char[] b = reader.readln().trim().toCharArray();
			longestPal = "";

			for ( int i = 0; i < a.length; ++i ) {
				for ( int endi = a.length; endi > i; --endi ) {
					for ( int j = 0; j < b.length; ++j ) {
						for ( int endj = b.length; endj > j; --endj ) {
							pbuf.setLength( 0 );
							append( a, i, endi );
							append( b, j, endj );

							if ( isPal() ) {
								update( pbuf.toString() );
							}
						}
					}
				}
			}

			if ( longestPal.isEmpty() ) {
				buffer.append( "-1\n" );
			} else {
				buffer.append( longestPal ).append( '\n' );
			}
		}

		System.out.print( buffer );
	}

	private boolean isPal() {
		int len = pbuf.length();
		int half = len / 2;
		--len;

		for ( int i = 0; i < half; ++i ) {
			if ( pbuf.charAt( i ) != pbuf.charAt( len ) ) {
				return false;
			}

			--len;
		}

		return true;
	}

	private void append( char[] s, int start, int end ) {
		for ( int i = start; i < end; ++i ) {
			pbuf.append( s[i] );
		}
	}

	private void update( String candidate ) {
		if ( candidate.length() > longestPal.length() ) {
			longestPal = candidate;
		} else if ( candidate.length() == longestPal.length() && candidate.compareTo( longestPal ) < 0 ) {
			longestPal = candidate;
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
