package com.kempf.uva11003;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.Arrays;
import java.util.StringTokenizer;

class Main3 {
	private static final int UNSET = -1;

	private StringBuilder buffer = new StringBuilder( 16384 );
	private int[][] memo;
	protected int N;
	protected int[] weights;
	protected int[] maxLoads;

	void solve() throws IOException {
		InputReader reader = new InputReader( System.in );

		while ( ( N = reader.nextInt() ) != 0 ) {
			weights = new int[ 1000 ];
			maxLoads = new int[ 1000 ];

			for ( int i = 0; i < N; ++i ) {
				weights[i] = reader.nextInt();
				maxLoads[i] = reader.nextInt();
			}

			buffer.append( maxStack() ).append( '\n' );
		}

		System.out.print( buffer );
	}

	private int maxStack() {
		memo = new int[ N + 1 ][ N + 1 ];
		for ( int i = 1; i < N; ++i ) {
			memo[i][1] = maxLoads[i-1];
		}

		int max = 1;

		for ( int i = 1; i <= N; ++i ) {
			for ( int j = 0; j < 3001; ++j ) {
				if ( memo[i - 1][j] > 0 ) {
					if ( j - weights[i] >= 0 ) {
						int k = Math.min( maxLoads[i], j - weights[i] );
						memo[i][k] = Math.max( memo[i][k], memo[i][j] );

						if ( memo[i][k] > max ) {
							max = memo[i][k];
						}
					} else {
						memo[i][j] = Math.max( memo[i][j], memo[i - 1][j] );
					}
				}
			}
		}

		return max;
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

	public static void main( String args[] ) {
		Main3 solver = new Main3();

		try {
			solver.solve();
		} catch ( Throwable t ) {
			t.printStackTrace();
		}
	}

}
