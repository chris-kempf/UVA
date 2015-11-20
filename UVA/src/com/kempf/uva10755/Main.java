package com.kempf.uva10755;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.StringTokenizer;

class Main {
	private StringBuilder aux = new StringBuilder( 128 );
	private StringBuilder buffer = new StringBuilder( 16384 );
	private long[][][] farm;
	private long plotSum;
	private long[][] depthSums;
	private int depth;
	private int rows;
	private int cols;

	void solve() throws IOException {
		InputReader reader = new InputReader( System.in );
		int cases = reader.nextInt();

		for ( int i = 0; i < cases; ++i ) {
			plotSum = 0;
			plow( reader );

			for ( int dfront = 0; dfront < depth; ++dfront ) {
				for ( int dback = dfront; dback < depth; ++dback ) {

				}
			}
		}

		System.out.print( buffer );
	}

	private void mineTrash() {
		int max = 0;

		for ( int d = 0; d < depth; ++d ) {
			for ( int left = 0; left < cols; ++left ) {
				int[] rowSums = new int[ rows ];

				for ( int right = left; right < cols; ++right ) {
					for ( int m = 0; m < rows; ++m ) {
						rowSums[m] += farm[d][m][right];
					}

					int cur = kandane( rowSums );
					if ( cur > max ) {
						max = cur;
					}
				}
			}
		}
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

	private void plow( InputReader reader ) {
		depth = reader.nextInt();
		rows = reader.nextInt();
		cols = reader.nextInt();
		farm = new long[ depth ][ rows ][ cols ];

		for ( int d = 0; d < depth; ++d ) {
			for ( int r = 0; r < rows; ++r ) {
				for ( int c = 0; c < cols; ++c ) {
					farm[d][r][c] = reader.nextInt();
					plotSum += farm[d][r][c];
				}
			}
		}

		computeSums();
	}

	private void computeSums() {
		depthSums = new long[ rows ][ cols ];

		for ( int r = 0; r < rows; ++r ) {
			for ( int c = 0; c < cols; ++c ) {
				long ds = 0;

				for ( int d = 0; d < depth; ++d ) {
					ds += farm[d][r][c];
				}

				depthSums[r][c] = ds;
			}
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
