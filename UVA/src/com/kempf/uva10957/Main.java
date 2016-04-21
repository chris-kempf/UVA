package com.kempf.uva10957;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.HashSet;
import java.util.Set;
import java.util.StringTokenizer;

class Main {
	private StringBuilder buffer = new StringBuilder( 16384 );
	private int[][] suds;

	void solve() throws IOException {
		InputReader reader = new InputReader( System.in );
		int serial = 1;

		while ( true ) {
			int first = reader.nextInt();

			if ( first == -1 ) {
				break;
			}

			buffer.append( "Case " ).append( serial++ ).append( ": " );
			suds = new int[ 9 ][ 9 ];
			suds[0][0] = first;
			for ( int i = 1; i < 81; ++i ) {
				suds[i / 9][i % 9] = reader.nextInt();
			}

			buffer.append( new Sudoku( suds ).classify() ).append( ".\n" );
		}

		System.out.print( buffer );
	}

	private static class Sudoku {
		private int[][] grid;
		private int sols;
		private boolean bail;
		private int subs;

		public Sudoku( int[][] grid ) {
			this.grid = grid;
		}

		private PuzzleStatus classify() {
			if ( !isLegal() ) {
				return PuzzleStatus.Illegal;
			}

			backtrack( 0, 0 );

			if ( sols == 0 ) {
				return PuzzleStatus.Impossible;
			} else if ( sols > 1 ) {
				return PuzzleStatus.Ambiguous;
			}

			return PuzzleStatus.Unique;
		}

		private void backtrack( int row, int col ) {
			if ( !bail ) {
				if ( row > 8 ) {
					++sols;
					if ( sols > 1 ) {
						bail = true;
						return;
					}
				} else {
					int original = grid[row][col];

					int nr = row;
					int nc = col + 1;

					if ( nc == 9 ) {
						nc = 0;
						++nr;
					}

					if ( original != 0 ) {
						backtrack( nr, nc );
					} else {
						for ( int p : pos( row, col ) ) {
							grid[row][col] = p;
							backtrack( nr, nc );
							grid[row][col] = original;
						}
					}
				}
			}
		}

		private Set<Integer> pos( int row, int col ) {
			Set<Integer> pos = fullPos();

			for ( int c = 0; c < 9; ++c ) {
				if ( grid[row][c] != 0 ) {
					pos.remove( grid[row][c] );
				}
			}

			for ( int r = 0; r < 9; ++r ) {
				if ( grid[r][col] != 0 ) {
					pos.remove( grid[r][col] );
				}
			}

			int rs = ( row / 3 ) * 3;
			int cs = ( col / 3 ) * 3;
			for ( int r = rs; r < rs + 3; ++r ) {
				for ( int c = cs; c < cs + 3; ++c ) {
					if ( grid[r][c] != 0 ) {
						pos.remove( grid[r][c] );
					}
				}
			}

			return pos;
		}

		private Set<Integer> fullPos() {
			Set<Integer> pos = new HashSet<Integer>();

			for ( int i = 1; i < 10; ++i ) {
				pos.add( i );
			}

			return pos;
		}

		private boolean isLegal() {
			return colsPass() && rowsPass() && blocksPass();
		}

		private boolean blocksPass() {
			for ( int row = 0; row < 9; row += 3 ) {
				for ( int col = 0; col < 9; col += 3 ) {
					int[] cts = new int[ 10 ];

					for ( int r = 0; r < 3; ++r ) {
						for ( int c = 0; c < 3; ++c ) {
							if ( grid[row + r][col + c] != 0 ) {
								int numeral = grid[row + r][col + c];

								if ( cts[numeral] > 0 ) {
									return false;
								} else {
									++cts[numeral];
								}
							}
						}
					}
				}
			}

			return true;
		}

		private boolean colsPass() {
			for ( int c = 0; c < 9; ++c ) {
				int[] cts = new int[ 10 ];

				for ( int r = 0; r < 9; ++r ) {
					if ( grid[r][c] != 0 ) {
						int numeral = grid[r][c];

						if ( cts[numeral] > 0 ) {
							return false;
						} else {
							++cts[numeral];
						}
					}
				}
			}

			return true;
		}

		private boolean rowsPass() {
			for ( int r = 0; r < 9; ++r ) {
				int[] cts = new int[ 10 ];

				for ( int c = 0; c < 9; ++c ) {
					if ( grid[r][c] != 0 ) {
						int numeral = grid[r][c];

						if ( cts[numeral] > 0 ) {
							return false;
						} else {
							++cts[numeral];
						}
					}
				}
			}

			return true;
		}
	}

	private static enum PuzzleStatus {
		Unique, Ambiguous, Illegal, Impossible;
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
