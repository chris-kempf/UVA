package com.kempf.uva10520;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.StringTokenizer;

class Main {
	private StringBuilder aux = new StringBuilder( 128 );
	private StringBuilder buffer = new StringBuilder( 16384 );

	void solve() throws IOException {
		InputReader reader = new InputReader( System.in );
		while ( true ) {
			int n = reader.nextInt();

			if ( n == -1 ) {
				break;
			}

			buffer.append( calc( n, reader.nextInt() )[1][n] ).append( '\n' );
		}

		System.out.print( buffer );
	}

	//	private int[][] topDown() {
	//
	//	}

	private int[][] calc( int n, int an ) {
		int[][] dp = new int[ n + 1 ][ n + 1 ];
		dp[n][1] = an;

		for ( int i = n; i > 0; --i ) {
			for ( int j = 1; j <= n; ++j ) {
				if ( i >= j ) {
					if ( i < n ) {
						int v1 = 0;

						if ( i < n ) {
							for ( int k = i + 1; k <= n; ++k ) {
								v1 = Math.max( v1, dp[k][1] + dp[k][j] );
							}
						}

						int v2 = 0;
						if ( j > 1 ) {
							for ( int k = 1; k < j; ++k ) {
								v2 = Math.max( v2, dp[i][k] + dp[n][k] );
							}
						}

						dp[i][j] = v1 + v2;
					}
				} else {
					int v = 0;
					for ( int k = i; k < j; ++k ) {
						v = Math.max( v, dp[i][k] + dp[k + 1][j] );
					}

					dp[i][j] = v;
				}
			}
		}

		return dp;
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
