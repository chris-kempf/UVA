package com.kempf.uva12192;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.Arrays;
import java.util.StringTokenizer;

class CopyOfMain {
	private StringBuilder buffer = new StringBuilder( 16384 );
	private int[][] grid;

	void solve() throws IOException {
		FastIntInputReader reader = new FastIntInputReader( System.in );

		while ( true ) {
			int rows = reader.nextInt();
			int cols = reader.nextInt();

			if ( rows == 0 && cols == 0 ) {
				break;
			}

			grid = new int[ rows ][ cols ];
			for ( int r = 0; r < rows; ++r ) {
				for ( int c = 0; c < cols; ++c ) {
					grid[r][c] = reader.nextInt();
				}
			}

			int Q = reader.nextInt();
			for ( int q = 0; q < Q; ++q ) {
				buffer.append( N( reader.nextInt(), reader.nextInt(), rows, cols ) ).append( '\n' );
			}
		}

		System.out.print( buffer );
	}

	private int N( int min, int max, int rows, int cols ) {
		int[][] leftRight = new int[ rows ][ 2 ];

		for ( int r = 0; r < rows; ++r ) {
			leftRight[r][0] = getPlotEndPoint( r, min );
			leftRight[r][1] = getPlotEndPoint( r, max );
		}

		return processZones( leftRight, rows, min, max );
	}

	private int processZones( int[][] leftRight, int rows, int min, int max ) {
		int N = 0;

		for ( int r = 0; r < rows; ++r ) {
			if ( leftRight[r][0] == rows ) {
				continue;
			}

			if ( leftRight[r][0] == 0 && grid[r][0] < min ) {
				continue;
			}

			int area = 1;
			int lilr = r;
			int lilc = leftRight[r][0];
			
//			while ( lilr)
		}

		return N;
	}

	private int getPlotEndPoint( int row, int height ) {
		int idx = Arrays.binarySearch( grid[row], height );

		if ( idx < 0 ) {
			idx = -( idx + 1 );
		}

		return idx;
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
		CopyOfMain solver = new CopyOfMain();

		try {
			solver.solve();
		} catch ( Throwable t ) {
			t.printStackTrace();
		}
	}

}
