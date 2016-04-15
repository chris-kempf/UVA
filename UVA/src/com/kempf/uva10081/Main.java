package com.kempf.uva10081;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.StringTokenizer;

class Main {
	private double[][] memo;
	private StringBuilder buffer = new StringBuilder( 16384 );
	private int K;

	void solve() throws IOException {
		InputReader reader = new InputReader( System.in );

		while ( true ) {
			K = reader.nextInt();

			if ( K == -1 ) {
				break;
			}

			int N = reader.nextInt();
			memo = new double[ N + 1 ][ K + 1 ];
			for ( int i = 0; i <= K; ++i ) {
				memo[1][i] = 1;
			}

			if ( K == 0 ) {
				memo[N][K] = 1;
			} else {
				for ( int n = 2; n <= N; ++n ) {
					for ( int k = 0; k <= K; ++k ) {
						if ( k == 0 ) {
							memo[n][k] = memo[n - 1][k] + memo[n - 1][k + 1];
						} else if ( k == K ) {
							memo[n][k] = memo[n - 1][k - 1] + memo[n - 1][k];
						} else {
							memo[n][k] = memo[n - 1][k - 1] + memo[n - 1][k] + memo[n - 1][k + 1];
						}
					}
				}
			}

			double tights = 0.0;
			for ( int k = 0; k <= K; ++k ) {
				tights += memo[N][k];
			}

			double pos = Math.pow( K + 1, N );

			buffer.append( String.format( "%.5f%n", ( tights / pos ) * 100 ) );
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
		new Main().solve();
	}

}
