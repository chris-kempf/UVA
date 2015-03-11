package com.kempf.uva135;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;

class MainOriginal {

	void solve() throws IOException {
		String input;

		while ( ( input = readNextNonEmptyLine() ) != null ) {
			processRect( Integer.parseInt( input.trim() ) );
		}
	}

	private void processRect( int k ) {
		RectGrid grid = new RectGrid( k );

		for ( int row = 0; row < grid.n; ++row ) {
			System.out.println( grid.rows[row].getLayoutForRow() );
		}
	}

	private static class RectGrid {
		private int n;
		private GridRow[] rows;

		public RectGrid( int k ) {
			n = k * k - k + 1;
			rows = new GridRow[ n ];

			for ( int row = 0; row < n; ++row ) {
				rows[row] = new GridRow( k );
			}

			place();
		}

		private void place() {
			for ( int row = 0; row < n; ++row ) {
				GridRow gridRow = rows[row];
				int startCol = gridRow.getFirstColumnToPlace();
				boolean placedAllForRow = false;

				while ( !placedAllForRow ) {
					for ( int col = startCol; col < n && !gridRow.placedAll(); ++col ) {
						if ( canPlaceAt( row, col ) ) {
							gridRow.placeNext( col );
						}
					}

					if ( gridRow.placedAll() ) {
						placedAllForRow = true;
					} else {
						startCol = gridRow.getFirstColumnToPlace();
						gridRow.resetRow();

						if ( startCol == n ) {
							gridRow.firstColumnToPlace = 0;
							rows[row - 1].resetRow();
							placedAllForRow = true;
							row -= 2;
						}
					}
				}
			}
		}

		private boolean canPlaceAt( int row, int col ) {
			GridRow bottomRow = rows[row];

			if ( bottomRow.placedNone() ) {
				return true;
			}

			for ( int rowIdx = row - 1; rowIdx >= 0; --rowIdx ) {
				if ( rows[rowIdx].isColumnUsed( col ) ) {
					GridRow upperRow = rows[rowIdx];

					for ( int colIdx = col - 1; colIdx >= 0; --colIdx ) {
						if ( upperRow.isColumnUsed( colIdx ) && bottomRow.isColumnUsed( colIdx ) ) {
							return false;
						}
					}
				}
			}

			return true;
		}

	}

	private static class GridRow {
		private static final int UNSET = -1;

		private int k;
		private int[] cols;
		private int placeIdx;
		private int firstColumnToPlace;

		public GridRow( int k ) {
			this.k = k;
			cols = new int[ k ];

			resetRow();
		}

		public String getLayoutForRow() {
			String row = "";
			for ( int i = 0; i < k; ++i ) {
				row += cols[i] + 1;

				if ( i < k - 1 ) {
					row += " ";
				}
			}

			return row;
		}

		public int getFirstColumnToPlace() {
			return firstColumnToPlace;
		}

		public boolean placedNone() {
			return placeIdx == 0;
		}

		public void placeNext( int col ) {
			if ( placeIdx == 0 ) {
				++firstColumnToPlace;
			}

			cols[placeIdx++] = col;
		}

		public boolean placedAll() {
			return placeIdx == k;
		}

		public boolean isColumnUsed( int col ) {
			for ( int i = 0; i < k; ++i ) {
				if ( cols[i] == UNSET ) {
					break;
				}

				if ( cols[i] == col ) {
					return true;
				}
			}

			return false;
		}

		public void resetRow() {
			for ( int col = 0; col < k; ++col ) {
				cols[col] = UNSET;
			}

			placeIdx = 0;
		}

	}

	private String readNextNonEmptyLine() throws IOException {
		String input = MainOriginal.readln();

		while ( input.trim().isEmpty() ) {
			input = MainOriginal.readln();
		}

		return input;
	}

	private static BufferedReader br = new BufferedReader( new InputStreamReader( System.in ), 65536 );

	static String readln() throws IOException {
		return br.readLine();
	}

	public static void main( String args[] ) {
		MainOriginal solver = new MainOriginal();

		try {
			solver.solve();
		} catch ( Throwable t ) {
			t.printStackTrace();
		}
	}

}
