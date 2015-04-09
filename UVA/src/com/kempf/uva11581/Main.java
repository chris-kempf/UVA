package com.kempf.uva11581;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

class Main {
	private static final int[] dr = new int[] { -1, 0, 1, 0 };
	private static final int[] dc = new int[] { 0, -1, 0, 1 };

	void solve() throws IOException {
		int cases = Integer.parseInt( Main.readln() );
		Main.readln();

		for ( int testCase = 0; testCase < cases; ++testCase ) {
			byte[][] targetGrid = loadGrid();
			int transforms = targetGrid.length * targetGrid[0].length + 1;
			GF target = new GF( targetGrid );

			if ( target.allZeros() ) {
				System.out.println( -1 );
				continue;
			}

			GF next = target;
			for ( int i = 1; i < transforms; ++i ) {
				next = f( next.grid );

				if ( next.allZeros() ) {
					System.out.println( i - 1 );
					break;
				}
			}
		}
	}

	private GF f( byte[][] g ) {
		int nRows = g.length;
		int nCols = g[0].length;
		byte[][] next = new byte[ nRows ][ nCols ];

		for ( int r = 0; r < nRows; ++r ) {
			for ( int c = 0; c < nCols; ++c ) {
				int gfVal = 0;

				for ( int dIdx = 0; dIdx < dr.length; ++dIdx ) {
					int nr = r + dr[dIdx];
					int nc = c + dc[dIdx];

					if ( nr >= 0 && nr < nRows && nc >= 0 && nc < nCols ) {
						gfVal += g[nr][nc];
					}
				}

				next[r][c] = (byte) ( gfVal % 2 );
			}
		}

		return new GF( next );
	}

	byte[][] loadGrid() throws IOException {
		List<String> rows = new ArrayList<String>();
		String input;

		while ( ( input = Main.readln() ) != null ) {
			input = input.trim();
			if ( input.isEmpty() ) {
				break;
			}

			rows.add( input );
		}

		int nRows = rows.size();
		int nCols = rows.get( 0 ).length();

		byte[][] grid = new byte[ nRows ][ nCols ];

		for ( int r = 0; r < nRows; ++r ) {
			char[] chars = rows.get( r ).toCharArray();

			for ( int c = 0; c < nCols; ++c ) {
				grid[r][c] = (byte) ( chars[c] == '1' ? 1 : 0 );
			}
		}

		return grid;
	}

	private static final class GF {
		private byte[][] grid;

		public GF( byte[][] grid ) {
			this.grid = grid;
		}

		public boolean allZeros() {
			for ( int r = 0; r < grid.length; ++r ) {
				for ( int c = 0; c < grid[0].length; ++c ) {
					if ( grid[r][c] != 0 ) {
						return false;
					}
				}
			}

			return true;
		}

		@Override
		public int hashCode() {
			final int prime = 31;
			int result = 1;
			result = prime * result + Arrays.hashCode( grid );
			return result;
		}

		@Override
		public boolean equals( Object obj ) {
			if ( this == obj )
				return true;
			if ( obj == null )
				return false;
			if ( getClass() != obj.getClass() )
				return false;
			GF other = (GF) obj;
			if ( !Arrays.deepEquals( grid, other.grid ) )
				return false;
			return true;
		}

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
