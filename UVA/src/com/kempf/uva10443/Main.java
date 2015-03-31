package com.kempf.uva10443;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.StringTokenizer;

class Main {
	private static final int[] dr = new int[] { -1, 0, 1, 0 };
	private static final int[] dc = new int[] { 0, 1, 0, -1 };

	void solve() throws IOException {
		StringTokenizer data;
		int cases = Integer.parseInt( Main.readln() );

		for ( int i = 0; i < cases; ++i ) {
			if ( i > 0 ) {
				System.out.println();
			}

			data = new StringTokenizer( Main.readln() );

			int rows = Integer.parseInt( data.nextToken() );
			int cols = Integer.parseInt( data.nextToken() );

			if ( rows == 0 || cols == 0 ) {
				continue;
			}
			int days = Integer.parseInt( data.nextToken() );
			LifeForm[][] currentForm = loadForms( rows, cols );

			for ( int day = 0; day < days; ++day ) {
				LifeForm[][] afterBattle = new LifeForm[ rows ][ cols ];

				for ( int r = 0; r < rows; ++r ) {
					for ( int c = 0; c < cols; ++c ) {
						afterBattle[r][c] = winner( r, c, currentForm );
					}
				}

				currentForm = afterBattle;
			}

			printResults( currentForm );
		}
	}

	private void printResults( LifeForm[][] forms ) {
		StringBuilder buffer = new StringBuilder( forms.length * forms[0].length + forms.length );

		for ( int r = 0; r < forms.length; ++r ) {
			for ( int c = 0; c < forms[0].length; ++c ) {
				buffer.append( forms[r][c] );
			}

			buffer.append( '\n' );
		}

		System.out.print( buffer.toString() );
	}

	private LifeForm winner( int r, int c, LifeForm[][] forms ) {
		LifeForm cur = forms[r][c];

		switch ( cur ) {
			case P :
				return atLeastOneSurrounds( r, c, forms, LifeForm.S, LifeForm.P );
			case R :
				return atLeastOneSurrounds( r, c, forms, LifeForm.P, LifeForm.R );
			default:
				return atLeastOneSurrounds( r, c, forms, LifeForm.R, LifeForm.S );
		}
	}

	private LifeForm atLeastOneSurrounds( int r, int c, LifeForm[][] forms, LifeForm target, LifeForm defaultReturn ) {
		for ( int delIdx = 0; delIdx < 4; ++delIdx ) {
			int nr = r + dr[delIdx];
			int nc = c + dc[delIdx];

			if ( nr >= 0 && nr < forms.length && nc >= 0 && nc < forms[0].length ) {
				if ( forms[nr][nc] == target ) {
					return target;
				}
			}
		}

		return defaultReturn;
	}

	private LifeForm[][] loadForms( int rows, int cols ) throws IOException {
		LifeForm[][] grid = new LifeForm[ rows ][ cols ];

		for ( int r = 0; r < rows; ++r ) {
			char[] row = Main.readln().trim().toCharArray();

			for ( int c = 0; c < row.length; ++c ) {
				grid[r][c] = LifeForm.fromChar( row[c] );
			}
		}

		return grid;
	}

	private static enum LifeForm {
		R {
			public boolean beats( LifeForm other ) {
				return other == S;
			}
		},
		P {
			public boolean beats( LifeForm other ) {
				return other == R;
			}
		},
		S {
			public boolean beats( LifeForm other ) {
				return other == P;
			}
		};

		public static LifeForm fromChar( char c ) {
			switch ( c ) {
				case 'P' :
					return P;
				case 'S' :
					return S;
				default:
					return R;
			}
		}

		public abstract boolean beats( LifeForm other );
	}

	/*
	Rocks always defeat Scissors, Scissors always defeat Papers, and Pa-
	pers always defeat Rocks.
	*/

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
