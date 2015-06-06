package com.kempf.uva11085;

import java.io.BufferedReader;

import java.io.IOException;

import java.io.InputStream;

import java.io.InputStreamReader;

import java.util.ArrayList;

import java.util.List;

import java.util.StringTokenizer;

class Main {

	private static int[] dr = new int[] { -1, -1, 1, 1 };

	private static int[] dc = new int[] { 1, -1, -1, 1 };

	void solve() throws IOException {

		InputReader reader = new InputReader( System.in );

		QueenManager manager = new QueenManager();

		int caseId = 1;

		while ( true ) {

			int[] qrs = new int[ 8 ];

			boolean eof = false;

			for ( int j = 0; j < 8; ++j ) {

				qrs[j] = reader.nextInt() - 1;

				if ( qrs[j] < 0 ) {

					eof = true;

					break;

				}

			}

			if ( eof ) {

				break;

			}

			processQueens( manager, caseId++, qrs );

		}

	}

	private void processQueens( QueenManager manager, int caseId, int[] rows ) {

		int minMoves = Integer.MAX_VALUE;

		for ( QueenSolution sol : manager.getSolutions() ) {

			int cur = sol.getMoves( rows );

			if ( cur < minMoves ) {

				minMoves = cur;

			}

		}

		System.out.println( String.format( "Case %d: %d", caseId, minMoves ) );

	}

	private static class QueenSolution {

		private int[] rows;

		public QueenSolution( int[] rows ) {
			this.rows = rows;
		}

		public int getMoves( int[] rows ) {
			int moves = 0;

			for ( int i = 0; i < rows.length; ++i ) {
				if ( rows[i] != this.rows[i] ) {
					++moves;
				}
			}

			return moves;

		}

	}

	private static class QueenManager {

		private List<QueenSolution> sols = new ArrayList<QueenSolution>();

		public QueenManager() {

			init();

		}

		public List<QueenSolution> getSolutions() {

			return sols;

		}

		private void init() {

			backtrack( new boolean[ 8 ][ 8 ], 0, 0 );

		}

		private void backtrack( boolean[][] board, int r, int c ) {

			if ( validState( board ) ) {

				if ( c < 8 ) {

					int nr = r + 1;

					int nc = c;

					if ( nr == 8 ) {

						nr = 0;

						++nc;

					}

					board[r][c] = true;

					backtrack( board, nr, nc );

					board[r][c] = false;

					backtrack( board, nr, nc );

				} else {

					if ( countQueens( board ) == 8 ) {

						int[] sol = new int[ 8 ];

						for ( int col = 0; col < 8; ++col ) {

							for ( int row = 0; row < 8; ++row ) {

								if ( board[row][col] ) {

									sol[col] = row;

									break;

								}

							}

						}

						sols.add( new QueenSolution( sol ) );

					}

				}

			}

		}

		private int countQueens( boolean[][] board ) {

			int queens = 0;

			for ( int r = 0; r < 8; ++r ) {

				for ( int c = 0; c < 8; ++c ) {

					if ( board[r][c] ) {

						++queens;

					}

				}

			}

			return queens;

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

						++colCount;

					}

				}

				if ( rowCount > 1 || colCount > 1 ) {

					return false;

				}

			}

			return true;

		}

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
