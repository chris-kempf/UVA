package com.kempf.uva10287;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.StringTokenizer;

class Main {

	void solve() throws IOException {
		FastIntInputReader reader = new FastIntInputReader( System.in );
		StringBuilder buffer = new StringBuilder( 8096 );

		int cases = reader.nextInt();

		for ( int i = 0; i < cases; ++i ) {
			int N = reader.nextInt();
			int[][] grid = new int[ N ][ N ];
			for ( int r = 0; r < N; ++r ) {
				for ( int c = 0; c < N; ++c ) {
					grid[r][c] = reader.nextInt();
				}
			}

			buffer.append( matrix( grid, N ) ).append( '\n' );
		}

		System.out.print( buffer );
	}

	private int matrix( int[][] grid, int N ) {
		int max = 0;
		int N2 = 2 * N;

		for ( int left = 0; left < N; ++left ) {
			int[] rs = new int[ N2 ];

			int end = left + N;
			for ( int right = left; right < end; ++right ) {
				int adjIdx = right % N;

				for ( int r = 0; r < N2; ++r ) {
					rs[r] += grid[r % N][adjIdx];
				}

				for ( int s = 0; s < N; ++s ) {
					int cur = kandane( rs, s, s + N );

					if ( cur > max ) {
						max = cur;
					}
				}
			}
		}

		return max;
	}

	public int kandane( int[] ints, int start, int end ) {
		int maxSoFar = 0;
		int maxEndingHere = 0;

		for ( int i = start; i < end; i++ ) {
			maxEndingHere = maxEndingHere + ints[i];

			if ( maxEndingHere < 0 ) {
				maxEndingHere = 0;
			}
			if ( maxEndingHere > maxSoFar ) {
				maxSoFar = maxEndingHere;
			}
		}

		return maxSoFar;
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
