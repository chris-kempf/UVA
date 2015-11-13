package com.kempf.uva983;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.StringTokenizer;

class Main {
	private StringBuilder buffer = new StringBuilder( 16384 );

	void solve() throws IOException {
		InputReader reader = new InputReader( System.in );
		boolean first = true;

		while ( true ) {
			int N = reader.nextInt();

			if ( N == -1 ) {
				break;
			}

			if ( !first ) {
				buffer.append( '\n' );
			}

			int M = reader.nextInt();
			long[][] grid = new long[ N ][ N ];
			for ( int m = 0; m < N; ++m ) {
				for ( int n = 0; n < N; ++n ) {
					grid[m][n] = reader.nextInt();
				}
			}

			blur( grid, M, N );
			first = false;
		}

		System.out.print( buffer );
	}

	private void blur( long[][] grid, int M, int N ) {
		long[][] blurred = blurGrid( grid, N, M );
		long sum = 0;
		int len = blurred.length;

		for ( int r = 0; r < len; ++r ) {
			for ( int c = 0; c < len; ++c ) {
				sum += blurred[r][c];
				buffer.append( blurred[r][c] ).append( '\n' );
			}
		}

		buffer.append( sum ).append( '\n' );
	}

	private long[][] blurGrid( long[][] grid, int N, int M ) {
		long[][] sliding = new long[ N ][];

		for ( int r = 0; r < N; ++r ) {
			sliding[r] = slidingSum( grid[r], N, M );
		}

		long[][] blurred = new long[ N - M + 1 ][ N - M + 1 ];
		for ( int c = 0; c <= N - M; ++c ) {
			long[] colSums = new long[ N ];

			for ( int r = 0; r < N; ++r ) {
				colSums[r] = sliding[r][c];
			}

			long[] totalSums = slidingSum( colSums, N, M );
			for ( int r = 0; r <= N - M; ++r ) {
				blurred[r][c] = totalSums[r];
			}
		}

		return blurred;
	}

	private long[] slidingSum( long[] vals, int N, int M ) {
		long[] slide = new long[ N ];
		long sum = 0;

		for ( int c = 0; c < N; ++c ) {
			sum += vals[c];

			if ( c == M - 1 ) {
				slide[c - ( M - 1 )] = sum;
			} else if ( c >= M ) {
				sum -= vals[c - M];
				slide[c - ( M - 1 )] = sum;
			}
		}

		return slide;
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
