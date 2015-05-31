package com.kempf.uva750;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.ArrayList;
import java.util.List;
import java.util.StringTokenizer;

class CopyOfMain {
	private static int[] dr = new int[] { -1, -1, 1, 1 };
	private static int[] dc = new int[] { 1, -1, -1, 1 };
	private static final String HEADER1 = "SOLN         COLUMN";
	private static final String HEADER2 = " #           1 2 3 4 5 6 7 8";

	private List<String> queens = new ArrayList<String>();
	private StringBuilder buffer = new StringBuilder( 8 );

	void solve() throws IOException {
		InputReader reader = new InputReader( System.in );
		int cases = reader.nextInt();

		for ( int i = 1; i <= cases; ++i ) {
			int r = reader.nextInt() - 1;
			int c = reader.nextInt() - 1;

			boolean[][] board = loadBoard( r, c );
			queens.clear();
			backtrack( board, r, c, 0, 0 );
			printResults();
		}
	}

	private void printResults() {
		System.out.println( HEADER1 );
		System.out.println( HEADER2 );
		System.out.println();

		for ( int i = 1; i <= queens.size(); ++i ) {
			System.out.println( String.format( " %d        %s", i, queens.get( i - 1 ) ) );
		}
	}

	private void backtrack( boolean[][] board, int setR, int setC, int r, int c ) {
		if ( validState( board ) ) {
			
			
			int nr = r + 1;
			int nc = c;

			if ( nr == 8 ) {
				nr = 0;
				++nc;
			}

			if ( nc < 8 ) {
				if ( nc != setC ) {
					board[nr][nc] = true;
					backtrack( board, setR, setC, nr, nc );
					board[nr][nc] = false;
					backtrack( board, setR, setC, nr, nc );
				} else {
					backtrack( board, setR, setC, 0, nc + 1 );
				}
			} else {
				queens.add( getQueenRep( board ) );
			}
		}
	}

	private String getQueenRep( boolean[][] board ) {
		buffer.setLength( 0 );

		for ( int col = 0; col < 8; ++col ) {
			for ( int row = 0; row < 8; ++row ) {
				if ( board[row][col] ) {
					buffer.append( row + 1 ).append( ' ' );
					break;
				}
			}
		}

		buffer.setLength( 8 );
		return buffer.toString();
	}

	private boolean validState( boolean[][] board ) {
		return passesRowCheck( board ) && passesDiagonals( board );
	}

	private boolean passesDiagonals( boolean[][] board ) {
		for ( int r = 0; r < 8; ++r ) {
			for ( int c = 0; c < 8; ++c ) {
				if ( board[r][c] ) {
					for ( int delta = 1; delta < 8; ++delta ) {
						for ( int i = 0; i < dr.length; ++i ) {
							int nr = r + delta * dr[i];
							int nc = c + delta * dc[i];

							if ( nr >= 0 && nr < 8 && nc >= 0 && nc < 8 ) {
								if ( board[nr][nc] ) {
									return false;
								}
							}
						}
					}
				}
			}
		}

		return true;
	}

	private boolean passesRowCheck( boolean[][] board ) {
		for ( int r = 0; r < 8; ++r ) {
			int rowCount = 0;
			int colCount = 0;

			for ( int c = 0; c < 8; ++c ) {
				if ( board[r][c] ) {
					++rowCount;
				}

				if ( board[c][r] ) {

				}
			}

			if ( rowCount > 1 || colCount > 1 ) {
				return false;
			}
		}

		return true;
	}

	private boolean[][] loadBoard( int r, int c ) {
		boolean[][] grid = new boolean[ 8 ][ 8 ];
		grid[r][c] = true;
		return grid;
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
		CopyOfMain solver = new CopyOfMain();

		try {
			solver.solve();
		} catch ( Throwable t ) {
			t.printStackTrace();
		}
	}

}
