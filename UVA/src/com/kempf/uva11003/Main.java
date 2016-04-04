package com.kempf.uva11003;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.StringTokenizer;

class Main {
	private static final int MAX_LOAD = 3000;

	private StringBuilder buffer = new StringBuilder( 16384 );
	private int[][] memo;
	protected int N;
	protected int[] weights;
	protected int[] maxLoads;

	void solve() throws IOException {
		InputReader reader = new InputReader( System.in );

		while ( ( N = reader.nextInt() ) != 0 ) {
			weights = new int[ N ];
			maxLoads = new int[ N ];

			for ( int i = 0; i < N; ++i ) {
				weights[i] = reader.nextInt();
				maxLoads[i] = reader.nextInt();
			}

			buffer.append( maxStack() ).append( '\n' );
		}

		System.out.print( buffer );
	}

	private int maxStack() {
		memo = new int[ N ][ MAX_LOAD + 1 ];
		for ( int i = 0; i <= maxLoads[0]; ++i ) {
			memo[0][i] = 1;
		}

		for ( int i = 1; i < N; ++i ) {
			for ( int j = 0; j <= MAX_LOAD; j++ ) {
				int li = maxLoads[i];
				int wi = weights[i];
				if ( j <= li ) {
					memo[i][j] = 1;
				}

				memo[i][j] = Math.max( memo[i][j], memo[i - 1][j] );

				if ( j <= li && j + wi <= MAX_LOAD ) {
					memo[i][j] = Math.max( memo[i][j], memo[i - 1][j + wi] + 1 );
				}
			}
		}

		return memo[N - 1][0];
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
		Main solver = new Main();

		try {
			solver.solve();
		} catch ( Throwable t ) {
			t.printStackTrace();
		}
	}

}
