package com.kempf.uva10189;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.StringTokenizer;

class Main {

	private static final int[] dx = new int[] { -1, -1, -1, 0, 1, 1, 1, 0 };
	private static final int[] dy = new int[] { -1, 0, 1, 1, 1, 0, -1, -1 };

	void solve() throws IOException {
		String input;
		StringTokenizer data;

		int fieldId = 1;
		while ( ( input = Main.readln() ) != null ) {
			data = new StringTokenizer( input );
			int rows = Integer.parseInt( data.nextToken() );
			int cols = Integer.parseInt( data.nextToken() );

			if ( rows == 0 && cols == 0 ) {
				break;
			}

			if ( fieldId > 1 ) {
				System.out.println();
			}

			String[] mines = new String[ rows ];
			for ( int row = 0; row < rows; ++row ) {
				mines[row] = Main.readln().trim();
			}

			processField( fieldId, loadField( mines, rows, cols ), rows, cols );
			++fieldId;
		}
	}

	private void processField( int fieldId, boolean[][] mines, int rows, int cols ) {
		System.out.println( "Field #" + fieldId + ":" );
		StringBuilder buffer = new StringBuilder( mines.length * mines[0].length + mines.length );

		for ( int r = 0; r < rows; ++r ) {
			for ( int c = 0; c < cols; ++c ) {
				if ( mines[r][c] ) {
					buffer.append( '*' );
				} else {
					buffer.append( getCount( mines, r, c, rows, cols ) );
				}
			}

			buffer.append( '\n' );
		}

		System.out.print( buffer.toString() );
	}

	private int getCount( boolean[][] mines, int r, int c, int rows, int cols ) {
		int adjMineCount = 0;

		for ( int delIdx = 0; delIdx < dx.length; ++delIdx ) {
			int rIdx = dx[delIdx] + r;

			if ( rIdx >= 0 && rIdx < rows ) {
				int cIdx = dy[delIdx] + c;

				if ( cIdx >= 0 && cIdx < cols ) {
					if ( mines[rIdx][cIdx] ) {
						++adjMineCount;
					}
				}
			}
		}

		return adjMineCount;
	}

	private boolean[][] loadField( String[] field, int rows, int cols ) {
		boolean[][] mines = new boolean[ rows ][ cols ];

		for ( int r = 0; r < rows; ++r ) {
			char[] line = field[r].toCharArray();

			for ( int c = 0; c < cols; ++c ) {
				if ( line[c] == '*' ) {
					mines[r][c] = true;
				}
			}
		}

		return mines;
	}

	private String readNextNonEmptyLine() throws IOException {
		String input = Main.readln();

		while ( input.trim().isEmpty() ) {
			input = Main.readln();
		}

		return input;
	}

	private static BufferedReader br = new BufferedReader( new InputStreamReader( System.in ), 65536 );

	static String readln() throws IOException {
		return br.readLine();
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
