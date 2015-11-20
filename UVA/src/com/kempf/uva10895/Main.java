package com.kempf.uva10895;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.StringTokenizer;

class Main {
	private StringBuilder buffer = new StringBuilder( 8096 );;
	private List<Integer> colIdxs = new ArrayList<Integer>();
	private List<MatrixElement> elements = new ArrayList<MatrixElement>();
	private List<MatrixElement> nextRow = new ArrayList<MatrixElement>();
	private int eidx;
	private int els;

	void solve() throws IOException {
		InputReader reader = new InputReader( System.in );

		while ( true ) {
			int m = reader.nextInt();

			if ( m == -1 ) {
				break;
			}

			int n = reader.nextInt();
			elements.clear();

			for ( int r = 1; r <= m; ++r ) {
				int els = reader.nextInt();
				colIdxs.clear();

				for ( int c = 0; c < els; ++c ) {
					colIdxs.add( reader.nextInt() );
				}

				for ( int c = 0; c < els; ++c ) {
					elements.add( new MatrixElement( colIdxs.get( c ), r, reader.nextInt() ) );
				}
			}

			Collections.sort( elements );
			els = elements.size();
			invert( m, n );
		}

		System.out.print( buffer );
	}

	private void invert( int m, int n ) {
		buffer.append( n ).append( ' ' ).append( m ).append( '\n' );
		eidx = 0;

		for ( int r = 1; r <= n; ++r ) {
			nextRow.clear();
			getNextRow( r );

			if ( nextRow.isEmpty() ) {
				buffer.append( "0\n\n" );
			} else {
				buffer.append( nextRow.size() );

				for ( MatrixElement element : nextRow ) {
					buffer.append( ' ' ).append( element.col );
				}

				buffer.append( '\n' );
				boolean appended = false;
				for ( MatrixElement element : nextRow ) {
					if ( appended ) {
						buffer.append( ' ' );
					}

					buffer.append( element.val );
					appended = true;
				}

				buffer.append( '\n' );
			}
		}
	}

	private void getNextRow( int r ) {
		while ( eidx < els ) {
			MatrixElement next = elements.get( eidx );

			if ( next.row == r ) {
				nextRow.add( next );
				++eidx;
			} else {
				return;
			}
		}
	}

	private static class MatrixElement implements Comparable<MatrixElement> {
		private int row;
		private int col;
		private int val;

		public MatrixElement( int row, int col, int val ) {
			this.row = row;
			this.col = col;
			this.val = val;
		}

		@Override
		public int compareTo( MatrixElement o ) {
			int rowDif = row - o.row;

			if ( rowDif != 0 ) {
				return rowDif;
			}

			return col - o.col;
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

	public static void main( String args[] ) {
		Main solver = new Main();

		try {
			solver.solve();
		} catch ( Throwable t ) {
			t.printStackTrace();
		}
	}

}
