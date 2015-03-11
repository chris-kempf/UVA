package com.kempf.uva135;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;

class Main {

	void solve() throws IOException {
		String input;

		while ( ( input = readNextNonEmptyLine() ) != null ) {
			processRect( Integer.parseInt( input.trim() ) );
		}
	}

	private void processRect( int k ) {
		RectGrid grid = new RectGrid( k );

		for ( int row = 0; row < grid.n; ++row ) {
			int placed = 0;

			for ( int col = 0; col < grid.n; ++col ) {
				if ( grid.grid[row][col] == 1 ) {
					System.out.print( col + 1 );

					if ( placed < k - 1 ) {
						System.out.print( " " );
					}
					
					++placed;
				}
			}
		}
	}

	private static class RectGrid {
		private int k;
		private int n;
		private int[][] grid;

		public RectGrid( int k ) {
			this.k = k;
			n = k * k - k + 1;
			grid = new int[ n ][ n ];

			grid[0][0] = 1;
			place();
		}

		private void place() {
			for ( int s = 1; s <= k; ++s ) {
				for ( int t = ( s - 1 ) * ( k - 1 ) + 1; t < s * ( k - 1 ) + 1; ++t ) {
					grid[s][t] = 1;
					grid[t][s] = 1;
				}
			}

			for ( int u = 0; u <= k - 1; ++u ) {
				for ( int v = 0; v <= k - 1; ++v ) {
					int s = u * ( k - 1 ) + 1;
					int t = v * ( k - 1 ) + 1;

					for ( int w = 0; w < k - 2; ++w ) {
						grid[s + ( w + ( u - 1 ) * ( v - 1 ) ) % ( k - 1 )][t + w] = 1;
					}
				}
			}
		}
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
