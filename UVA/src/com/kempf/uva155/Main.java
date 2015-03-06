package com.kempf.uva155;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.ArrayList;
import java.util.List;
import java.util.Stack;
import java.util.StringTokenizer;

class Main {
	private static final int CENTER = 1024;

	void solve() throws IOException {
		String input;
		StringTokenizer data;

		while ( ( input = readNextNonEmptyLine() ) != null ) {
			data = new StringTokenizer( input );

			int k = Integer.parseInt( data.nextToken() );
			int x = Integer.parseInt( data.nextToken() );
			int y = Integer.parseInt( data.nextToken() );

			if ( k == 0 && x == 0 && y == 0 ) {
				break;
			}

			int[][] grid = new int[ 2049 ][ 2049 ];
			getSquareCount( k, grid );
			System.out.println( String.format( "%3d", grid[x][y] ) );
		}
	}

	private int[][] getSquareCount( int k, int[][] grid ) {
		Center center = new Center( CENTER, CENTER, k );
		Stack<Center> centers = new Stack<Center>();
		centers.add( center );

		while ( !centers.isEmpty() ) {
			center = centers.pop();
			int offset = center.getSize() / 2;
			int startRow = center.x - offset;
			int endRow = center.x + offset;
			int startCol = center.y - offset;
			int endCol = center.y + offset;

			for ( int r = startRow; r <= endRow; ++r ) {
				for ( int c = startCol; c <= endCol; ++c ) {
					++grid[r][c];
				}
			}

			centers.addAll( center.getCornerCenters() );
		}
		
		return grid;
	}

	private static class Center {
		private int x;
		private int y;
		private int k;

		public Center( int x, int y, int k ) {
			this.x = x;
			this.y = y;
			this.k = k;
		}

		public int getSize() {
			return getSizeForK( k );
		}

		private int getSizeForK( int k ) {
			return 2 * k + 1;
		}

		public List<Center> getCornerCenters() {
			List<Center> corners = new ArrayList<Center>();

			int nextK = k / 2;
			if ( nextK == 0 ) {
				return corners;
			}

			corners.add( new Center( x - k, y - k, nextK ) );
			corners.add( new Center( x - k, y + k, nextK ) );
			corners.add( new Center( x + k, y - k, nextK ) );
			corners.add( new Center( x + k, y + k, nextK ) );

			return corners;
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
