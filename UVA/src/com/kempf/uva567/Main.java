package com.kempf.uva567;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.StringTokenizer;

class Main {
	private static final int INF = 2000000;
	private StringBuilder buffer = new StringBuilder( 16384 );
	private int[][][] grid;

	void solve() throws IOException {
		InputReader reader = new InputReader( System.in );
		int serial = 1;

		while ( true ) {
			boolean done = false;
			grid = cleanGrid();

			for ( int v = 1; v <= 19 && !done; ++v ) {
				int adj = reader.nextInt();

				if ( adj < 0 ) {
					done = true;
					break;
				}

				for ( int i = 0; i < adj; ++i ) {
					int w = reader.nextInt();

					grid[w][v][0] = 1;
					grid[v][w][0] = 1;
				}
			}

			if ( done ) {
				break;
			}

			buffer.append( "Test Set #" ).append( serial++ ).append( '\n' );
			fw();
			int Q = reader.nextInt();
			for ( int q = 0; q < Q; ++q ) {
				int s = reader.nextInt();
				int t = reader.nextInt();

				buffer.append( s >= 10 ? s : " " + s ).append( " to " ).append( t >= 10 ? t : " " + t ).append( ": " ).append( grid[s][t][20] )
						.append( '\n' );
			}
			buffer.append( '\n' );
		}

		System.out.print( buffer );
	}

	private void fw() {
		for ( int k = 1; k < 21; ++k ) {
			for ( int i = 1; i < 21; ++i ) {
				for ( int j = 1; j < 21; ++j ) {
					grid[i][j][k] = Math.min( grid[i][j][k - 1], grid[i][k][k - 1] + grid[j][k][k - 1] );
				}
			}
		}
	}

	private int[][][] cleanGrid() {
		int[][][] grid = new int[ 21 ][ 21 ][ 21 ];

		for ( int i = 1; i <= 20; ++i ) {
			for ( int j = 1; j <= 20; ++j ) {
				if ( i == j ) {
					grid[i][j][0] = 0;
				} else {
					grid[i][j][0] = INF;
				}
			}
		}
		return grid;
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
