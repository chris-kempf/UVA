package com.kempf.uva11151;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.StringTokenizer;

class Main2 {
	private StringBuilder aux = new StringBuilder( 128 );
	private StringBuilder buffer = new StringBuilder( 16384 );

	void solve() throws IOException {
		InputReader reader = new InputReader( System.in );
		int cases = reader.nextInt();

		/*
		 * largest(i,j) // largest pelindrom in between index i and j including i and j 
		= 1, where i=j 
		= largest(i+1,j-1)+2, where i!=j and string[i]==string[j] 
		= max( largest(i+1,j), largest(i,j-1) ) 
		 */
		for ( int i = 0; i < cases; ++i ) {
			String pal = reader.readln().trim().toUpperCase();
			int len = pal.length();
			int[][] dp = new int[ len ][ len ];

			for ( int j = 0; j < len; ++j ) {
				dp[j][j] = 1;
			}

			int max = 1;
			for ( int j = 0; j < len; ++j ) {
				for ( int k = j + 1; k < len; ++k ) {
					if ( pal.charAt( j ) == pal.charAt( k ) ) {
						dp[j][k] = dp[j + 1][k - 1] + 2;
					} else {
						dp[j][k] = Math.max( dp[j + 1][k], dp[j][k - 1] );
					}

					if ( dp[j][k] > max ) {
						max = dp[j][k];
					}
				}
			}

			buffer.append( max ).append( '\n' );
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
		new Main2().solve();
	}

}
