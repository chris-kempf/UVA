package com.kempf.uva159;

import java.io.IOException;
import java.util.StringTokenizer;

class Main {

	void solve() {
		String input;
		StringTokenizer data;

		boolean crossedOne = false;
		while ( ( input = Main.readln( 255 ) ) != null ) {
			if ( input.trim().startsWith( "#" ) ) {
				break;
			}

			if ( crossedOne ) {
				System.out.println();
			}

			data = new StringTokenizer( input );
			String[] words = new String[ 4 ];

			for ( int i = 0; i < words.length; ++i ) {
				words[i] = data.nextToken();
			}

			cross( words );
			crossedOne = true;
		}
	}

	private void cross( String[] words ) {
		Cross one = bestCross( words[0], words[1] );
		Cross two = bestCross( words[2], words[3] );

		if ( one.equals( Cross.NO_CROSS ) || two.equals( Cross.NO_CROSS ) ) {
			System.out.println( "Unable to make two crosses" );
		} else {
			printCross( one, two );
		}
	}

	private void printCross( Cross one, Cross two ) {
		int columns = one.horiz.length() + 3 + two.horiz.length();
		int rows = one.vert.length() + two.vert.length();
		int rowForHorizontal = Math.max( one.vIdx, two.vIdx );

		char[][] cross = new char[ rows ][ columns ];
		int oneVertStart = one.vIdx > two.vIdx ? 0 : two.vIdx - one.vIdx;
		int twoVertStart = two.vIdx > one.vIdx ? 0 : one.vIdx - two.vIdx;

		int lowestRowUsed = addCross( one, cross, rowForHorizontal, oneVertStart, 0 );
		lowestRowUsed = Math.max( lowestRowUsed, addCross( two, cross, rowForHorizontal, twoVertStart, one.horiz.length() + 3 ) );

		print( cross, lowestRowUsed );
	}

	private int charsInRow( char[] row ) {
		int chars = 0;

		for ( int i = 0; i < row.length; ++i ) {
			if ( Character.isAlphabetic( row[i] ) ) {
				++chars;
			}
		}

		return chars;
	}

	private void print( char[][] grid, int lowestRow ) {
		for ( int row = 0; row <= lowestRow; ++row ) {
			int charsToPrint = charsInRow( grid[row] );
			
			for ( int col = 0; col < grid[0].length && charsToPrint > 0; ++col ) {
				if ( Character.isAlphabetic( grid[row][col] ) ) {
					System.out.print( grid[row][col] );
					--charsToPrint;
				} else {
					System.out.print( " " );
				}
			}

			System.out.println();
		}
	}

	private int addCross( Cross cross, char[][] grid, int rowForHorizontal, int vertStart, int colStart ) {
		int lowestRowUsed = vertStart;

		for ( int i = 0; i < cross.vert.length(); ++i ) {
			int rowForChar = i + vertStart;
			grid[rowForChar][cross.hIdx + colStart] = cross.vert.charAt( i );
			lowestRowUsed = rowForChar;
		}

		for ( int i = 0; i < cross.horiz.length(); ++i ) {
			grid[rowForHorizontal][i + colStart] = cross.horiz.charAt( i );
		}

		return lowestRowUsed;
	}

	private Cross bestCross( String horiz, String vert ) {
		for ( int i = 0; i < horiz.length(); ++i ) {
			int cross = vert.indexOf( horiz.charAt( i ) );

			if ( cross != -1 ) {
				return new Cross( horiz, vert, i, cross );
			}
		}

		return Cross.NO_CROSS;
	}

	private static class Cross {
		private static final Cross NO_CROSS = new Cross( null, null, Integer.MAX_VALUE, Integer.MAX_VALUE );

		private String horiz;
		private String vert;
		private int hIdx;
		private int vIdx;

		public Cross( String horiz, String vert, int hIdx, int vIdx ) {
			this.horiz = horiz;
			this.vert = vert;
			this.hIdx = hIdx;
			this.vIdx = vIdx;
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
