package com.kempf.uva232;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.StringTokenizer;

class Main {

	void solve() throws IOException {
		InputReader reader = new InputReader( System.in );
		int puzzle = 1;

		while ( true ) {
			int rows = reader.nextInt();
			if ( rows == 0 ) {
				break;
			}

			if ( puzzle > 1 ) {
				System.out.println();
			}

			System.out.println( String.format( "puzzle #%d:", puzzle ) );
			int cols = reader.nextInt();
			char[][] grid = new char[ rows ][];
			for ( int i = 0; i < rows; ++i ) {
				grid[i] = reader.next().toCharArray();
			}

			generateClues( grid, rows, cols );
			++puzzle;
		}
	}

	private void generateClues( char[][] grid, int rows, int cols ) {
		List<CrossWordEntry> across = new ArrayList<CrossWordEntry>();
		List<CrossWordEntry> down = new ArrayList<CrossWordEntry>();

		StringBuilder buffer = new StringBuilder();
		int nextNum = 1;

		for ( int r = 0; r < rows; ++r ) {
			for ( int c = 0; c < cols; ++c ) {
				if ( eligible( r, c, grid ) ) {
					boolean addedOne = false;

					if ( c == 0 || grid[r][c - 1] == '*' ) {
						String acWord = processAcross( nextNum, cols, grid, r, c, buffer );
						if ( acWord.length() > 0 ) {
							across.add( new CrossWordEntry( nextNum, acWord ) );
							addedOne = true;
						}
					}

					if ( r == 0 || grid[r - 1][c] == '*' ) {
						String dWord = processDown( nextNum, rows, grid, r, c, buffer );
						if ( dWord.length() > 0 ) {
							down.add( new CrossWordEntry( nextNum, dWord ) );
							addedOne = true;
						}
					}

					if ( addedOne ) {
						++nextNum;
					}
				}
			}
		}

		print( across, down, buffer );
	}

	private void print( List<CrossWordEntry> across, List<CrossWordEntry> down, StringBuilder buffer ) {
		buffer.setLength( 0 );
		buffer.append( "Across" ).append( '\n' );
		Collections.sort( across );

		for ( CrossWordEntry entry : across ) {
			append( buffer, entry );
		}

		buffer.append( "Down" ).append( '\n' );
		Collections.sort( down );
		for ( CrossWordEntry entry : down ) {
			append( buffer, entry );
		}

		System.out.print( buffer );
	}

	private void append( StringBuilder buffer, CrossWordEntry entry ) {
		if ( entry.id >= 100 ) {
			buffer.append( entry.id ).append( '.' );
		} else if ( entry.id > 9 ) {
			buffer.append( ' ' ).append( entry.id ).append( '.' );
		} else {
			buffer.append( "  " ).append( entry.id ).append( '.' );
		}

		buffer.append( entry.word ).append( '\n' );
	}

	private String processDown( int num, int rows, char[][] grid, int r, int c, StringBuilder buffer ) {
		buffer.setLength( 0 );

		for ( int nr = r; nr < rows; ++nr ) {
			if ( grid[nr][c] != '*' ) {
				buffer.append( grid[nr][c] );
			} else {
				break;
			}
		}

		return buffer.toString();
	}

	private String processAcross( int num, int cols, char[][] grid, int r, int c, StringBuilder buffer ) {
		buffer.setLength( 0 );

		for ( int nc = c; nc < cols; ++nc ) {
			if ( grid[r][nc] != '*' ) {
				buffer.append( grid[r][nc] );
			} else {
				break;
			}
		}

		return buffer.toString();
	}

	private boolean eligible( int r, int c, char[][] grid ) {
		int aboveRow = r - 1;
		int leftCol = c - 1;

		if ( aboveRow < 0 || leftCol < 0 ) {
			return true;
		}

		return grid[aboveRow][c] == '*' || grid[r][leftCol] == '*';
	}

	private static class CrossWordEntry implements Comparable<CrossWordEntry> {
		private int id;
		private String word;

		public CrossWordEntry( int id, String word ) {
			this.id = id;
			this.word = word;
		}

		@Override
		public int compareTo( CrossWordEntry o ) {
			return id - o.id;
		}

	}

	static class InputReader {
		private BufferedReader reader;
		private StringTokenizer tokenizer;

		public InputReader( InputStream stream ) {
			reader = new BufferedReader( new InputStreamReader( stream ) );
			tokenizer = null;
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

		public int nextInt() {
			String next = next();

			if ( next == null ) {
				return -1;
			}

			return Integer.parseInt( next );
		}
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
