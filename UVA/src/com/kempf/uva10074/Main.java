package com.kempf.uva10074;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.StringTokenizer;

class Main {
	private StringBuilder buffer = new StringBuilder( 16384 );

	void solve() throws IOException {
		InputReader reader = new InputReader( System.in );
		while ( true ) {
			int M = reader.nextInt();
			int N = reader.nextInt();

			if ( M == 0 && N == 0 ) {
				break;
			}

			int[][] grid = new int[ M ][ N ];
			for ( int m = 0; m < M; ++m ) {
				for ( int n = 0; n < N; ++n ) {
					if ( reader.nextInt() == 0 ) {
						grid[m][n] = 1;
					} else {
						grid[m][n] = -1000;
					}
				}
			}

			findPlot( grid, M, N );
		}

		System.out.print( buffer );
	}

	private void findPlot( int[][] grid, int M, int N ) {
		int max = 0;

		for ( int left = 0; left < N; ++left ) {
			int[] rowSums = new int[ M ];

			for ( int right = left; right < N; ++right ) {
				for ( int m = 0; m < M; ++m ) {
					rowSums[m] += grid[m][right];
				}

				int cur = kandane( rowSums );
				if ( cur > max ) {
					max = cur;
				}
			}
		}

		buffer.append( max ).append( '\n' );
	}

	private int kandane( int[] ints ) {
		int maxSoFar = 0;
		int maxEndingHere = 0;

		for ( int i = 0; i < ints.length; i++ ) {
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
