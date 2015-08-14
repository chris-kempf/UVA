package com.kempf.uva11140;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.StringTokenizer;

class Main {

	void solve() throws IOException {
		InputReader reader = new InputReader( System.in );
		int T = reader.nextInt();
		StringBuilder buffer = new StringBuilder( 8096 );

		for ( int i = 0; i < T; ++i ) {
			int r = reader.nextInt();
			int c = reader.nextInt();
			int numPieces = reader.nextInt();

			char[][] board = new char[ r ][];
			for ( int j = 0; j < r; ++j ) {
				board[j] = reader.next().toCharArray();
			}

			for ( int j = 0; j < numPieces; ++j ) {
				Piece piece = new Piece( reader );

				if ( piece.fits( board, r, c ) ) {
					buffer.append( "Yes\n" );
				} else {
					buffer.append( "No\n" );
				}
			}

			buffer.append( '\n' );
		}

		System.out.print( buffer );
	}

	private static class Piece {
		private char[][] piece;
		private int rows;
		private int cols;
		private int sr;
		private int sc;
		private int er;
		private int ec;
		private int actualRows;
		private int actualCols;

		public Piece( InputReader reader ) {
			rows = er = reader.nextInt();
			cols = ec = reader.nextInt();
			piece = new char[ rows ][];

			for ( int i = 0; i < rows; ++i ) {
				piece[i] = reader.next().toCharArray();
			}

			shift();
			actualRows = er - sr;
			actualCols = ec - sc;
		}

		public boolean fits( char[][] board, int br, int bc ) {
			if ( br < actualRows || bc < actualCols ) {
				return false;
			}

			for ( int r = 0; r <= br - actualRows; ++r ) {
				for ( int c = 0; c <= bc - actualCols; ++c ) {
					if ( perfectFit( board, r, c ) ) {
						return true;
					}
				}
			}

			return false;
		}

		private boolean perfectFit( char[][] board, int br, int bc ) {
			for ( int dr = 0; dr < actualRows; ++dr ) {
				for ( int dc = 0; dc < actualCols; ++dc ) {
					char pieceChar = piece[sr + dr][sc + dc];
					char boardChar = board[br + dr][bc + dc];

					if ( pieceChar == '*' && boardChar != '*' ) {
						return false;
					}
				}
			}

			return true;
		}

		private void shift() {
			checkEmptyTopRows();
			checkEmptyBottomRows();
			checkEmptyLeftCols();
			checkEmptyRightCols();
		}

		private void checkEmptyRightCols() {
			for ( int col = cols - 1; col >= 0; --col ) {
				boolean empty = true;

				for ( int row = 0; row < rows; ++row ) {
					if ( piece[row][col] != '.' ) {
						empty = false;
						break;
					}
				}

				if ( !empty ) {
					break;
				} else {
					--ec;
				}
			}
		}

		private void checkEmptyLeftCols() {
			for ( int col = 0; col < cols; ++col ) {
				boolean empty = true;

				for ( int row = 0; row < rows; ++row ) {
					if ( piece[row][col] != '.' ) {
						empty = false;
						break;
					}
				}

				if ( !empty ) {
					break;
				} else {
					++sc;
				}
			}
		}

		private void checkEmptyBottomRows() {
			for ( int row = rows - 1; row >= 0; --row ) {
				boolean empty = true;

				for ( int col = 0; col < cols; ++col ) {
					if ( piece[row][col] != '.' ) {
						empty = false;
						break;
					}
				}

				if ( !empty ) {
					break;
				} else {
					--er;
				}
			}
		}

		private void checkEmptyTopRows() {
			for ( int row = 0; row < rows; ++row ) {
				boolean empty = true;

				for ( int col = 0; col < cols; ++col ) {
					if ( piece[row][col] != '.' ) {
						empty = false;
						break;
					}
				}

				if ( !empty ) {
					break;
				} else {
					++sr;
				}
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
