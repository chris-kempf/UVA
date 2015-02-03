package com.kempf.uva108;

import java.io.IOException;
import java.util.StringTokenizer;

class Main {

	void solve() {
		String input;
		StringTokenizer data;
		int size = -1;
		int[][] grid = null;
		int read = 0;
		int maxRead = -1;

		while ( ( input = Main.readln( 100000 ) ) != null ) {
			data = new StringTokenizer( input );

			if ( size == -1 ) {
				if ( data.hasMoreTokens() ) {
					size = Integer.parseInt( data.nextToken() );
					maxRead = size * size;
					grid = new int[ size ][ size ];
				}
			} else {
				while ( read < maxRead && data.hasMoreTokens() ) {
					grid[read / size][read % size] = Integer.parseInt( data.nextToken() );
					++read;
				}
			}
		}

		int max = Integer.MIN_VALUE;
		for ( int left = 0; left < grid.length; ++left ) {
			int[] rowSums = new int[ grid.length ];

			for ( int right = left; right < grid.length; ++right ) {
				for ( int r = 0; r < rowSums.length; ++r ) {
					rowSums[r] += grid[r][right];
				}

				int cur = kandane( rowSums );
				if ( cur > max ) {
					max = cur;
				}
			}
		}

		if ( max == Integer.MIN_VALUE ) {
			max = biggest( grid );
		}

		System.out.println( max );
	}

	private int biggest( int[][] grid ) {
		int max = grid[0][0];

		for ( int i = 0; i < grid.length; ++i ) {
			for ( int j = 0; j < grid.length; ++j ) {
				if ( grid[i][j] > max ) {
					max = grid[i][j];
				}
			}
		}

		return max;
	}

	private int kandane( int[] ints ) {
		int maxSoFar = 0;
		int maxEndingHere = 0;

		for ( int i = 0; i < ints.length; i++ ) {
			maxEndingHere = maxEndingHere + ints[i];

			if ( maxEndingHere < 0 ) {
				maxEndingHere = 0;
			}
			if ( maxEndingHere > maxSoFar ) {
				maxSoFar = maxEndingHere;
			}
		}

		return maxSoFar;
	}

	protected int[] readInts( int num ) {
		int[] ints = new int[ num ];

		String input = Main.readln( 1024 );
		StringTokenizer data = new StringTokenizer( input );
		for ( int i = 0; i < ints.length; ++i ) {
			ints[i] = Integer.parseInt( data.nextToken() );
		}

		return ints;
	}

	protected int readInt() {
		String input = Main.readln( 32 );
		StringTokenizer data = new StringTokenizer( input );
		return Integer.parseInt( data.nextToken() );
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
