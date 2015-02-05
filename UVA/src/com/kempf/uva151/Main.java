package com.kempf.uva151;

import java.io.IOException;
import java.util.StringTokenizer;

class Main {

	void solve() {
		String input;
		StringTokenizer data;

		while ( ( input = Main.readln( 255 ) ) != null ) {
			data = new StringTokenizer( input );
			int N = Integer.parseInt( data.nextToken() );

			if ( N == 0 ) {
				break;
			}

			getMForN( N );
		}
	}

	private void getMForN( int N ) {
		for ( int m = 1;; ++m ) {
			int[] grid = getGrid( N );
			int idx = 1;
			int off = 1;

			while ( off < N ) {
				for ( int j = 0; j < m; ++j ) {
					++idx;
					if ( idx == grid.length ) {
						idx = 0;
					}

					if ( grid[idx] == 0 ) {
						--j;
					}
				}

				int nextOff = idx;
				grid[nextOff] = 0;
				++off;

				if ( off == N && nextOff == 13 ) {
					System.out.println( m );
					return;
				}
			}
		}
	}

	private int[] getGrid( int N ) {
		int[] grid = new int[ N + 1 ];

		for ( int i = 2; i < N + 1; ++i ) {
			grid[i] = 1;
		}

		return grid;
	}

	static String readln( int maxLg ) {
		byte lin[] = new byte[ maxLg ];
		int lg = 0, car = -1;

		try {
			while ( lg < maxLg ) {
				car = System.in.read();
				if ( ( car < 0 ) || ( car == '\n' ) )
					break;
				lin[lg++] += car;
			}
		} catch ( IOException e ) {
			return ( null );
		}

		if ( ( car < 0 ) && ( lg == 0 ) )
			return ( null );
		return ( new String( lin, 0, lg ) );
	}

	public static void main( String args[] ) {
		Main myWork = new Main();
		myWork.solve();
	}

}
