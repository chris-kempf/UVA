package com.kempf.uva10116;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.StringTokenizer;

class Main {
	private StringBuilder buffer = new StringBuilder( 16384 );
	private int rows;
	private int cols;
	private int startCol;
	private char[][] grid;

	void solve() throws IOException {
		InputReader reader = new InputReader( System.in );

		while ( true ) {
			rows = reader.nextInt();
			cols = reader.nextInt();
			startCol = reader.nextInt();

			if ( rows == 0 && cols == 0 && startCol == 0 ) {
				break;
			}

			grid = new char[ rows ][];
			for ( int r = 0; r < rows; ++r ) {
				grid[r] = reader.next().toCharArray();
			}

			moveBot();
		}

		System.out.print( buffer );
	}

	private void moveBot() {
		int[][] steps = new int[ rows ][ cols ];
		int r = 0;
		int c = startCol - 1;
		steps[r][c] = 1;
		int totalSteps = 1;

		while ( true ) {
			char dir = grid[r][c];
			++totalSteps;

			switch ( dir ) {
				case 'W' :
					--c;
					break;
				case 'E' :
					++c;
					break;
				case 'N' :
					--r;
					break;
				default:
					++r;
			}

			if ( c < 0 || c == cols || r < 0 || r == rows ) {
				buffer.append( totalSteps - 1 ).append( " step(s) to exit\n" );
				return;
			}

			++steps[r][c];
			if ( steps[r][c] == 3 ) {
				--steps[r][c];
				outputCycle( steps );
				return;
			}
		}
	}

	private void outputCycle( int[][] steps ) {
		int reg = 0;
		int cycle = 0;

		for ( int r = 0; r < rows; ++r ) {
			for ( int c = 0; c < cols; ++c ) {
				if ( steps[r][c] == 1 ) {
					++reg;
				}

				if ( steps[r][c] == 2 ) {
					++cycle;
				}
			}
		}

		buffer.append( reg ).append( " step(s) before a loop of " ).append( cycle ).append( " step(s)\n" );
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
