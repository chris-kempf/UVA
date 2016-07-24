package com.kempf.algo.worldcode.sprint5.F;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.StringTokenizer;

public class Solution {
	private StringBuilder buffer = new StringBuilder( 16384 );
	private String longestPal;

	void solve() throws IOException {
		InputReader reader = new InputReader( System.in );
		int Q = reader.nextInt();
		StringBuilder pbuf = new StringBuilder( 1024 );

		for ( int q = 0; q < Q; ++q ) {
			String a = reader.readln().trim();
			String b = rev( reader.readln().trim() );
			longestPal = initPal( a, b );

			int alen = a.length();
			int blen = b.length();

			for ( int i = 0; i < alen; ++i ) {
				for ( int end = alen; end > i; --end ) {
					int palLen = end - i;

					String sa = a.substring( i, end );

					int idx = b.indexOf( sa );
					if ( idx != -1 ) {
						String revedSa = rev( sa );

						pbuf.setLength( 0 );
						pbuf.append( sa );
						pbuf.append( revedSa );
						update( pbuf.toString() );
						pbuf.setLength( palLen );

						if ( i + palLen < alen ) {
							pbuf.append( a.charAt( end ) );
							pbuf.append( revedSa );
							update( pbuf.toString() );
							pbuf.setLength( palLen );
						}

						if ( idx + palLen < blen ) {
							pbuf.append( b.charAt( idx + palLen ) );
							pbuf.append( revedSa );
							update( pbuf.toString() );
							pbuf.setLength( palLen );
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

	private String initPal( String a, String b ) {

		return "";
	}

	private void update( String candidate ) {
		if ( candidate.length() > longestPal.length() ) {
			longestPal = candidate;
		} else if ( candidate.length() == longestPal.length() && candidate.compareTo( longestPal ) < 0 ) {
			longestPal = candidate;
		}
	}

	private String rev( String s ) {
		StringBuilder b = new StringBuilder( s.length() );

		for ( int i = s.length() - 1; i >= 0; --i ) {
			b.append( s.charAt( i ) );
		}

		return b.toString();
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
