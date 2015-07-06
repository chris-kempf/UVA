package com.kempf.uva10252;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.Arrays;
import java.util.StringTokenizer;

class Main {

	void solve() throws IOException {
		InputReader reader = new InputReader( System.in );

		String a;
		while ( ( a = reader.readln() ) != null ) {
			commonPerm( a.toCharArray(), reader.readln().toCharArray() );
		}
	}

	private void commonPerm( char[] a, char[] b ) {
		int A = a.length;
		int B = b.length;
		Arrays.sort( a );
		Arrays.sort( b );

		int[][] grid = new int[ A + 1 ][ B + 1 ];
		for ( int i = 1; i <= A; ++i ) {
			for ( int j = 1; j <= B; ++j ) {
				if ( a[i - 1] == b[j - 1] ) {
					grid[i][j] = grid[i - 1][j - 1] + 1;
				} else {
					grid[i][j] = Math.max( grid[i][j - 1], grid[i - 1][j] );
				}
			}
		}

		StringBuilder buffer = new StringBuilder( A );
		int curLen = 0;
		for ( int i = 1; i <= A; ++i ) {
			for ( int j = 1; j <= B; ++j ) {
				if ( grid[i][j] > curLen ) {
					curLen = grid[i][j];
					buffer.append( a[i-1] );
					break;
				}
			}
		}

		System.out.println( buffer );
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
