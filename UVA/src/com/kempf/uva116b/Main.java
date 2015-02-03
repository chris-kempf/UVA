package com.kempf.uva116b;

import java.io.IOException;
import java.util.Arrays;
import java.util.StringTokenizer;

class Main {

	void solve() {
		String input;
		StringTokenizer data;

		while ( ( input = Main.readln( 255 ) ) != null ) {
			data = new StringTokenizer( input );
			int m = Integer.parseInt( data.nextToken() );
			int n = Integer.parseInt( data.nextToken() );
			processGrid( loadGrid( m, n ), m, n );
		}
	}

	private void processGrid( int[][] cost, int m, int n ) {
		int[][] totalCost = new int[ m ][ n ];
		int[][] pathTracker = new int[ m ][ n ];

		for ( int col = n - 1; col >= 0; --col ) {
			for ( int row = 0; row < m; ++row ) {
				if ( col == n - 1 ) {
					totalCost[row][n - 1] = cost[row][n - 1];
					pathTracker[row][n - 1] = row;
				} else {
					Path[] path = new Path[ 3 ];
					int costToHere = cost[row][col];
					int upperLeftIdx = row - 1 < 0 ? m - 1 : row - 1;
					int costFromUpperLeft = totalCost[upperLeftIdx][col + 1] + costToHere;
					path[0] = new Path( upperLeftIdx, costFromUpperLeft );

					int costFromLeft = totalCost[row][col + 1] + costToHere;
					path[1] = new Path( row, costFromLeft );

					int lowerleftIdx = row + 1 == m ? 0 : row + 1;
					int costFromlowerLeft = totalCost[lowerleftIdx][col + 1] + costToHere;
					path[2] = new Path( lowerleftIdx, costFromlowerLeft );

					Arrays.sort( path );
					totalCost[row][col] = path[0].cost;
					pathTracker[row][col] = path[0].rowIdx;
				}
			}
		}

		int min = Integer.MAX_VALUE;
		int rowStartIdx = -1;

		for ( int row = 0; row < m; ++row ) {
			if ( totalCost[row][0] < min ) {
				min = totalCost[row][0];
				rowStartIdx = row;
			}
		}

		buildPath( pathTracker, rowStartIdx );
		System.out.println( min );
	}

	private void buildPath( int[][] path, int startRow ) {
		int curRow = startRow;
		StringBuilder buffer = new StringBuilder( 256 );
		buffer.append( curRow + 1 ).append( ' ' );

		for ( int col = 0; col < path[0].length - 1; ++col ) {
			curRow = path[curRow][col];
			buffer.append( curRow + 1 ).append( ' ' );
		}

		System.out.println( buffer.toString().trim() );
	}

	private int[][] loadGrid( int m, int n ) {
		int[][] grid = new int[ m ][ n ];
		int numsProcessed = 0;
		int totalNums = m * n;
		String input;

		while ( numsProcessed < totalNums ) {
			input = Main.readln( 2048 );
			StringTokenizer data = new StringTokenizer( input );

			while ( data.hasMoreElements() ) {
				grid[numsProcessed / n][numsProcessed % n] = Integer.parseInt( data.nextToken() );
				++numsProcessed;
			}
		}

		return grid;
	}

	private static class Path implements Comparable<Path> {
		private int rowIdx;
		private int cost;

		public Path( int rowIdx, int cost ) {
			this.rowIdx = rowIdx;
			this.cost = cost;
		}

		@Override
		public int compareTo( Path o ) {
			int costDiff = cost - o.cost;

			if ( costDiff != 0 ) {
				return costDiff;
			}

			return rowIdx - o.rowIdx;
		}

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
