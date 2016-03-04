package com.kempf.uva989;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import java.util.StringTokenizer;

class Main {
	private static BoxManager[] boxes = new BoxManager[] { null, new BoxManager( 1 ), new BoxManager( 2 ), new BoxManager( 3 ) };
	private StringBuilder buffer = new StringBuilder( 16384 );
	private boolean solved;
	private int[][] sudoku;
	private int N;

	void solve() throws Exception {
		InputReader reader = new InputReader( System.in );
		boolean first = true;

		while ( ( N = reader.nextInt() ) != -1 ) {
			if ( !first ) {
				buffer.append( '\n' );
			}

			int dims = N * N;
			sudoku = new int[ dims ][ dims ];

			for ( int i = 0, lim = dims * dims; i < lim; ++i ) {
				sudoku[i / dims][i % dims] = reader.nextInt();
			}

			solved = false;
			backtrack( 0, 0, dims );

			if ( !solved ) {
				buffer.append( "NO SOLUTION\n" );
			}

			first = false;
		}

		System.out.print( buffer );
	}

	private void backtrack( int r, int c, int dims ) throws Exception {
		if ( solved ) {
			return;
		} else if ( r == dims ) {
			solved = true;
			print( dims );
			return;
		}

		if ( c == dims ) {
			backtrack( r + 1, 0, dims );
		}

		if ( c < dims ) {
			if ( sudoku[r][c] != 0 ) {
				backtrack( r, c + 1, dims );
			} else {
				for ( int pos : getPos( r, c, dims ) ) {
					int store = sudoku[r][c];
					sudoku[r][c] = pos;
					backtrack( r, c + 1, dims );
					sudoku[r][c] = store;
				}
			}
		}
	}

	private List<Integer> getPos( int r, int c, int dims ) throws Exception {
		List<Integer> pos = new ArrayList<Integer>();
		Set<Integer> unused = new HashSet<Integer>();

		for ( int i = 1; i <= dims; ++i ) {
			unused.add( i );
		}

		for ( Cell cell : getCells( r, c, dims ) ) {
			int num = sudoku[cell.r][cell.c];

			if ( num != 0 ) {
				unused.remove( num );
			}
		}

		pos.addAll( unused );
		Collections.sort( pos );
		return pos;
	}

	private Set<Cell> getCells( int row, int col, int dims ) throws Exception {
		Set<Cell> cells = new HashSet<Cell>();

		for ( int c = 0; c < dims; ++c ) {
			cells.add( new Cell( row, c ) );
		}

		for ( int r = 0; r < dims; ++r ) {
			cells.add( new Cell( r, col ) );
		}

		cells.addAll( boxes[N].getBox( new Cell( row, col ) ) );
		return cells;
	}

	private void print( int dims ) {
		for ( int r = 0; r < dims; ++r ) {
			for ( int c = 0; c < dims; ++c ) {
				buffer.append( sudoku[r][c] );

				if ( c != dims - 1 ) {
					buffer.append( ' ' );
				}
			}

			buffer.append( '\n' );
		}
	}

	private static class BoxManager {
		@SuppressWarnings( "rawtypes" )
		private Set[] boxes;

		public BoxManager( int n ) {
			init( n );
		}

		@SuppressWarnings( "unchecked" )
		public Set<Cell> getBox( Cell c ) throws Exception {
			for ( int i = 0; i < boxes.length; ++i ) {
				if ( boxes[i].contains( c ) ) {
					return boxes[i];
				}
			}

			throw new Exception( "bad sudoku" );
		}

		@SuppressWarnings( "unchecked" )
		private void init( int n ) {
			int dims = n * n;
			boxes = new Set[ dims ];

			for ( int i = 0; i < dims; ++i ) {
				boxes[i] = new HashSet<Cell>();
			}
			int boxid = 0;

			for ( int sr = 0; sr < dims; sr += n ) {
				for ( int sc = 0; sc < dims; sc += n ) {
					for ( int r = 0; r < n; ++r ) {
						for ( int c = 0; c < n; ++c ) {
							boxes[boxid].add( new Cell( sr + r, sc + c ) );
						}
					}

					++boxid;
				}
			}
		}

	}

	private static class Cell {
		private int r;
		private int c;

		public Cell( int r, int c ) {
			this.r = r;
			this.c = c;
		}

		@Override
		public int hashCode() {
			final int prime = 31;
			int result = 1;
			result = prime * result + c;
			result = prime * result + r;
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
			Cell other = (Cell) obj;
			if ( c != other.c )
				return false;
			if ( r != other.r )
				return false;
			return true;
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

		public double nextDouble() {
			String next = next();

			if ( next == null ) {
				return -1;
			}

			return Double.parseDouble( next );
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

	public static void main( String args[] ) throws Exception {
		new Main().solve();
	}

}
