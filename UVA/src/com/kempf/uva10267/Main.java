package com.kempf.uva10267;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.Arrays;
import java.util.HashSet;
import java.util.LinkedList;
import java.util.Queue;
import java.util.Set;
import java.util.StringTokenizer;

class Main {

	void solve() throws IOException {
		InputReader reader = new InputReader( System.in );
		boolean terminated = false;
		StringBuilder buffer = new StringBuilder( 16384 );
		Editor editor = new Editor( 1, 1 );

		while ( !terminated ) {
			StringTokenizer tokes = new StringTokenizer( reader.readln() );
			IntReader inty;
			char color;

			if ( tokes.hasMoreTokens() ) {
				Command command = Command.parse( tokes.nextToken().charAt( 0 ) );

				switch ( command ) {
					case I :
						inty = new IntReader( tokes, 2 );
						editor = new Editor( inty.ints[0] + 1, inty.ints[1] + 1 );
						break;
					case C :
						editor.clear();
						break;
					case L :
						inty = new IntReader( tokes, 2 );
						color = tokes.nextToken().charAt( 0 );
						editor.colorCell( inty.ints[0], inty.ints[1], color );
						break;
					case V :
						inty = new IntReader( tokes, 3 );
						color = tokes.nextToken().charAt( 0 );
						editor.colorVert( inty.ints[0], inty.ints[1], inty.ints[2], color );
						break;
					case H :
						inty = new IntReader( tokes, 3 );
						color = tokes.nextToken().charAt( 0 );
						editor.colorHoriz( inty.ints[0], inty.ints[1], inty.ints[2], color );
						break;
					case K :
						inty = new IntReader( tokes, 4 );
						color = tokes.nextToken().charAt( 0 );
						editor.colorRect( inty.ints[0], inty.ints[1], inty.ints[2], inty.ints[3], color );
						break;
					case F :
						inty = new IntReader( tokes, 2 );
						color = tokes.nextToken().charAt( 0 );
						editor.fillRegion( inty.ints[0], inty.ints[1], color );
						break;
					case S :
						editor.flush( tokes.nextToken(), buffer );
						break;
					case X :
						terminated = true;
				}
			}
		}

		System.out.print( buffer );
	}

	private static class IntReader {
		private int[] ints;

		public IntReader( StringTokenizer tokes, int N ) {
			ints = new int[ N ];

			for ( int i = 0; i < N; ++i ) {
				ints[i] = Integer.parseInt( tokes.nextToken() ) - 1;
			}
		}

	}

	private static class Editor {
		private int cols;
		private int rows;
		private char[][] grid;

		public Editor( int cols, int rows ) {
			this.cols = cols;
			this.rows = rows;
			clear();
		}

		public void flush( String file, StringBuilder buffer ) {
			buffer.append( file ).append( '\n' );

			for ( int r = 0; r < rows; ++r ) {
				buffer.append( new String( grid[r] ) ).append( '\n' );
			}
		}

		public void fillRegion( int col, int row, char c ) {
			Set<Coord> region = getCoordsInRegion( new Coord( col, row ) );

			for ( Coord coord : region ) {
				colorCell( coord.col, coord.row, c );
			}
		}

		public void colorRect( int c1, int r1, int c2, int r2, char c ) {
			if ( c1 > c2 ) {
				int temp = c1;
				c1 = c2;
				c2 = temp;
			}

			if ( r1 > r2 ) {
				int temp = r1;
				r1 = r2;
				r2 = temp;
			}

			for ( int row = r1; row <= r2; ++row ) {
				for ( int col = c1; col <= c2; ++col ) {
					grid[row][col] = c;
				}
			}
		}

		public void colorHoriz( int c1, int c2, int row, char c ) {
			if ( c1 > c2 ) {
				int temp = c1;
				c1 = c2;
				c2 = temp;
			}

			for ( int col = c1; col <= c2; ++col ) {
				grid[row][col] = c;
			}
		}

		public void colorVert( int col, int r1, int r2, char c ) {
			if ( r1 > r2 ) {
				int temp = r1;
				r1 = r2;
				r2 = temp;
			}

			for ( int r = r1; r <= r2; ++r ) {
				grid[r][col] = c;
			}
		}

		public void colorCell( int col, int row, char c ) {
			grid[row][col] = c;
		}

		public void clear() {
			grid = new char[ rows ][ cols ];

			for ( int r = 0; r < rows; ++r ) {
				Arrays.fill( grid[r], 'O' );
			}
		}

		private Set<Coord> getCoordsInRegion( Coord coord ) {
			char regionColor = grid[coord.row][coord.col];
			Set<Coord> region = new HashSet<Coord>();
			region.add( coord );
			Queue<Coord> bfsQ = new LinkedList<Coord>();
			bfsQ.add( coord );

			while ( !bfsQ.isEmpty() ) {
				Coord next = bfsQ.remove();

				if ( grid[next.row][next.col] == regionColor ) {
					for ( Coord adj : next.neighbors() ) {
						if ( !region.contains( adj ) && grid[adj.row][adj.col] == regionColor ) {
							region.add( adj );
							bfsQ.add( adj );
						}
					}
				}
			}

			return region;
		}

		private static int[] dr = new int[] { -1, 0, 1, 0 };
		private static int[] dc = new int[] { 0, -1, 0, 1 };

		private class Coord {
			private int col;
			private int row;

			public Coord( int col, int row ) {
				this.col = col;
				this.row = row;
			}

			public Set<Coord> neighbors() {
				Set<Coord> neighbors = new HashSet<Coord>();

				for ( int del = 0; del < dr.length; ++del ) {
					int nr = row + dr[del];
					int nc = col + dc[del];

					if ( nr >= 0 && nr < rows && nc >= 0 && nc < cols ) {
						neighbors.add( new Coord( nc, nr ) );
					}
				}

				return neighbors;
			}

			@Override
			public int hashCode() {
				final int prime = 31;
				int result = 1;
				result = prime * result + col;
				result = prime * result + row;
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
				Coord other = (Coord) obj;
				if ( col != other.col )
					return false;
				if ( row != other.row )
					return false;
				return true;
			}

		}
	}

	private static enum Command {
		I,
		C,
		L,
		V,
		H,
		K,
		F,
		S,
		BAD_COMMAND,
		X;

		public static Command parse( char com ) {
			switch ( com ) {
				case 'I' :
					return I;
				case 'C' :
					return C;
				case 'L' :
					return L;
				case 'V' :
					return V;
				case 'H' :
					return H;
				case 'K' :
					return K;
				case 'F' :
					return F;
				case 'S' :
					return S;
				case 'X' :
					return X;
				default:
					return BAD_COMMAND;
			}
		}
	}

	static class InputReader {
		private BufferedReader reader;
		private StringTokenizer tokenizer;

		public InputReader( InputStream stream ) {
			reader = new BufferedReader( new InputStreamReader( stream ) );
			tokenizer = null;
		}

		public String readln() throws IOException {
			return reader.readLine();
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

	static class FastIntInputReader {
		private BufferedReader reader;
		private int idx;
		private String next;
		private int len;

		public FastIntInputReader( InputStream stream ) {
			reader = new BufferedReader( new InputStreamReader( stream ) );
		}

		public void next() throws IOException {
			next = reader.readLine().trim();
			idx = 0;
			len = next.length();
		}

		public int nextInt() throws IOException {
			if ( next == null || idx >= len ) {
				next();
			}

			while ( idx < len && next.charAt( idx ) == ' ' ) {
				++idx;
			}

			int num = 0;
			char ch;
			boolean neg = false;
			while ( idx < len && ( ch = next.charAt( idx ) ) != ' ' ) {
				if ( ch == '-' ) {
					neg = true;
				} else {
					num *= 10;
					num += ch - 48;
				}

				++idx;
			}

			return neg ? -num : num;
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
