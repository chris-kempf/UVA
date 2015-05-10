package com.kempf.uva447;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.StringTokenizer;

class Main {
	private static final String ASS_20 = "********************\n";

	void solve() throws IOException {
		String input;
		StringTokenizer tokey;
		StringBuilder buffer = new StringBuilder( 8096 );
		int cases = Integer.parseInt( Main.readln().trim() );
		Main.readln();

		for ( int i = 0; i < cases; ++i ) {
			if ( i > 0 ) {
				System.out.println();
			}

			buffer.setLength( 0 );
			int years = Integer.parseInt( Main.readln().trim() );
			boolean[][] moonbase = new boolean[ 20 ][ 20 ];

			while ( ( input = Main.readln() ) != null ) {
				if ( input.isEmpty() ) {
					break;
				}

				tokey = new StringTokenizer( input );
				int row = Integer.parseInt( tokey.nextToken() ) - 1;
				int col = Integer.parseInt( tokey.nextToken() ) - 1;

				moonbase[row][col] = true;
			}

			buffer.append( ASS_20 );
		
			for ( int j = 0; j < years; ++j ) {
				printBase( moonbase, buffer );
				moonbase = terraform( moonbase );
				buffer.append( ASS_20 );
			}

			System.out.print( buffer );
		}
	}

	private void printBase( boolean[][] grid, StringBuilder buffer ) {
		for ( int i = 0; i < 20; ++i ) {
			for ( int j = 0; j < 20; ++j ) {
				if ( grid[i][j] ) {
					buffer.append( 'O' );
				} else {
					buffer.append( ' ' );
				}
			}

			buffer.append( '\n' );
		}
	}

	private boolean[][] terraform( boolean[][] grid ) {
		boolean[][] newbase = new boolean[ 20 ][ 20 ];

		for ( int i = 0; i < 20; ++i ) {
			for ( int j = 0; j < 20; ++j ) {
				newbase[i][j] = grid[i][j];
				int neighbors = 0;

				for ( int k = 0; k < dr.length; ++k ) {
					int r = i + dr[k];
					int c = j + dc[k];

					if ( r >= 0 && r < 20 && c >= 0 && c < 20 ) {
						if ( grid[r][c] ) {
							++neighbors;
						}
					}
				}
				
				if ( neighbors <= 1 || neighbors >= 4 ) {
					newbase[i][j] = false;
				} else if ( neighbors == 3 ) {
					newbase[i][j] = true;
				}
			}
		}

		return newbase;
	}

	private static final int[] dr = new int[] { -1, 0, 1, 1, 1, 0, -1, -1 };
	private static final int[] dc = new int[] { -1, -1, -1, 0, 1, 1, 1, 0 };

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
