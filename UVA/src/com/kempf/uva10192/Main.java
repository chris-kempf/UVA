package com.kempf.uva10192;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.StringTokenizer;

class Main {

	void solve() throws IOException {
		InputReader reader = new InputReader( System.in );
		StringBuilder buffer = new StringBuilder( 8096 );
		int caseid = 1;

		while ( true ) {
			String it1 = reader.readln();

			if ( "#".equals( it1 ) ) {
				break;
			}

			buffer.append( "Case #" ).append( caseid++ ).append( ": you can visit at most " );
			String it2 = reader.readln();
			buffer.append( lcs( it1, it2 ) ).append( " cities.\n" );
		}

		System.out.print( buffer );
	}

	private int lcs( String it1, String it2 ) {
		int M = it1.length() + 1;
		int N = it2.length() + 1;
		int[][] grid = new int[ M ][ N ];

		for ( int i = 1; i < M; ++i ) {
			for ( int j = 1; j < N; ++j ) {
				char c1 = it1.charAt( i - 1 );
				char c2 = it2.charAt( j - 1 );

				if ( c1 == c2 ) {
					grid[i][j] = grid[i - 1][j - 1] + 1;
				} else {
					grid[i][j] = Math.max( grid[i - 1][j], grid[i][j - 1] );
				}
			}
		}

		return grid[M - 1][N - 1];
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
