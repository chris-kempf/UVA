package com.kempf.uva11470;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.StringTokenizer;

class Main {
	private StringBuilder buffer = new StringBuilder( 16384 );

	void solve() throws IOException {
		FastIntInputReader reader = new FastIntInputReader( System.in );
		int N;

		int caseid = 1;
		while ( ( N = reader.nextInt() ) != 0 ) {
			long[][] grid = new long[ N ][ N ];

			for ( int r = 0; r < N; ++r ) {
				for ( int c = 0; c < N; ++c ) {
					grid[r][c] = reader.nextInt();
				}
			}

			concentricSums( caseid++, N, grid );
		}

		System.out.print( buffer );
	}

	private void concentricSums( int caseid, int N, long[][] grid ) {
		int rings = N / 2 + N % 2;
		buffer.append( "Case " ).append( caseid ).append( ':' );

		for ( int ring = 0; ring < rings; ++ring ) {
			int rc1 = ring;
			int rc2 = N - ring - 1;

			long desRingu = sumRow( rc1, rc1, rc2 + 1, grid ) + sumRow( rc2, rc1, rc2 + 1, grid ) + sumCol( rc1, rc1, rc2 + 1, grid )
					+ sumCol( rc2, rc1, rc2 + 1, grid );
			desRingu -= ( grid[rc1][rc1] + grid[rc1][rc2] + grid[rc2][rc1] + grid[rc2][rc2] );

			if ( rc1 == rc2 ) {
				desRingu = grid[rc1][rc2];
			}

			buffer.append( ' ' ).append( desRingu );
		}

		buffer.append( '\n' );
	}

	private long sumCol( int c, int sr, int er, long[][] grid ) {
		long sum = 0;

		for ( int r = sr; r < er; ++r ) {
			sum += grid[r][c];
		}

		return sum;
	}

	private long sumRow( int r, int sc, int ec, long[][] grid ) {
		long sum = 0;

		for ( int c = sc; c < ec; ++c ) {
			sum += grid[r][c];
		}

		return sum;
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
