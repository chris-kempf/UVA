package com.kempf.uva400;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.Arrays;
import java.util.StringTokenizer;

class Main {

	void solve() throws IOException {
		String input;

		while ( ( input = Main.readln() ) != null ) {
			int files = Integer.parseInt( input.trim() );
			String[] names = new String[ files ];
			int maxL = 0;

			for ( int i = 0; i < files; ++i ) {
				names[i] = Main.readln();

				if ( names[i].length() > maxL ) {
					maxL = names[i].length();
				}
			}
			Arrays.sort( names );

			int left = 60 - maxL;
			int cols = 1 + left / ( maxL + 2 );
			StringBuilder buffer = new StringBuilder( 6000 );
			pack( buffer, 60, '-' );
			System.out.println( buffer );

			String[][] grid = getGrid( names, cols );
			for ( int i = 0; i < grid.length; ++i ) {
				int len = 0;
				buffer.setLength( 0 );

				for ( int j = 0; j < cols; ++j ) {
					if ( grid[i][j] == null ) {
						break;
					}

					if ( j < cols - 1 ) {
						len += maxL + 2;
					} else {
						len += maxL;
					}

					buffer.append( grid[i][j] );
					while ( buffer.length() < len ) {
						buffer.append( ' ' );
					}
				}

				System.out.println( buffer );
			}
		}
	}

	private String[][] getGrid( String[] names, int cols ) {
		int len = names.length / cols;
		if ( names.length % cols != 0 ) {
			++len;
		}
		
		String[][] grid = new String[ len ][ cols ];
		int idx = 0;

		for ( int col = 0; col < cols; ++col ) {
			for ( int row = 0; row < len && idx < names.length; ++row ) {
				grid[row][col] = names[idx++];
			}
		}

		return grid;
	}

	private void pack( StringBuilder buffer, int len, char pack ) {
		while ( buffer.length() < len ) {
			buffer.append( pack );
		}
	}

	private static BufferedReader br = new BufferedReader( new InputStreamReader( System.in ), 65536 );

	static String readln() throws IOException {
		return br.readLine();
	}

	static class InputReader {
		private BufferedReader reader;
		private StringTokenizer tokenizer;

		public InputReader( InputStream stream ) {
			reader = new BufferedReader( new InputStreamReader( stream ) );
			tokenizer = null;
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

	public static void main( String args[] ) {
		Main solver = new Main();

		try {
			solver.solve();
		} catch ( Throwable t ) {
			t.printStackTrace();
		}
	}

}
