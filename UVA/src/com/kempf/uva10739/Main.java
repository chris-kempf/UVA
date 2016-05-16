package com.kempf.uva10739;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.StringTokenizer;

class Main {
	private StringBuilder buffer = new StringBuilder( 16384 );

	void solve() throws IOException {
		InputReader reader = new InputReader( System.in );
		int cases = reader.nextInt();

		for ( int i = 1; i <= cases; ++i ) {
			String a = reader.next();
			buffer.append( "Case " ).append( i ).append( ": " ).append( pal( a ) ).append( '\n' );
		}

		System.out.print( buffer );
	}

	private int pal( String a ) {
		String b = rev( a );
		int[][] dp = new int[ a.length() + 1 ][ b.length() + 1 ];
		for ( int i = 0; i < dp.length; ++i ) {
			dp[i][0] = i;
			dp[0][i] = i;
		}

		int len = a.length();
		for ( int i = 1; i <= len; ++i ) {
			for ( int j = 1; j <= len; ++j ) {
				if ( a.charAt( i - 1 ) == b.charAt( j - 1 ) ) {
					dp[i][j] = dp[i - 1][j - 1];
				} else {
					dp[i][j] = Math.min( dp[i - 1][j - 1] + 1, Math.min( dp[i - 1][j] + 1, dp[i][j - 1] + 1 ) );
				}
			}
		}

		return dp[len][len] / 2;
	}

	private String rev( String s ) {
		StringBuilder buf = new StringBuilder( s.length() );

		for ( int i = s.length() - 1; i >= 0; --i ) {
			buf.append( s.charAt( i ) );
		}

		return buf.toString();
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

	static class FastIntInputReader {
		private BufferedReader reader;
		private int idx;
		private String next;
		private int len;

		public FastIntInputReader( InputStream stream ) {
			reader = new BufferedReader( new InputStreamReader( stream ) );
		}

		public void next() throws IOException {
			next = reader.readLine().trim();
			idx = 0;
			len = next.length();
		}

		public int nextInt() throws IOException {
			if ( next == null || idx >= len ) {
				next();
			}

			while ( idx < len && next.charAt( idx ) == ' ' ) {
				++idx;
			}

			int num = 0;
			char ch;
			boolean neg = false;
			while ( idx < len && ( ch = next.charAt( idx ) ) != ' ' ) {
				if ( ch == '-' ) {
					neg = true;
				} else {
					num *= 10;
					num += ch - 48;
				}

				++idx;
			}

			return neg ? -num : num;
		}
	}

	public static void main( String args[] ) throws IOException {
		new Main().solve();
	}

}
