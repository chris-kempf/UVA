package com.kempf.uva10016;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.StringTokenizer;

class Main {
	protected StringBuilder buffer = new StringBuilder( 8096 );
	private StringBuilder aux = new StringBuilder( 1024 );

	void solve() throws IOException {
		InputReader reader = new InputReader( System.in );
		int cases = reader.nextInt();

		for ( int i = 0; i < cases; ++i ) {
			int N = reader.nextInt();
			int[][] sqTron = new int[ N ][ N ];

			for ( int j = 0; j < N; ++j ) {
				for ( int k = 0; k < N; ++k ) {
					sqTron[j][k] = reader.nextInt();
				}
			}

			process( sqTron, N, reader );
		}

		System.out.print( buffer );
	}

	private void process( int[][] sqTron, int N, InputReader reader ) {
		int numRings = numRings( N );

		for ( int ringId = 0; ringId < numRings; ++ringId ) {
			int T = reader.nextInt();

			for ( int j = 0; j < T; ++j ) {
				switch ( reader.nextInt() ) {
					case 1 :
						upsideDown( sqTron, ringId, N );
						break;
					case 2 :
						leftRight( sqTron, ringId, N );
						break;
					case 3 :
						mainDiag( sqTron, ringId, N );
						break;
					case 4 :
						inverseDiag( sqTron, ringId, N );
				}
			}
		}

		appendToBuffer( sqTron, N );
	}

	protected void appendToBuffer( int[][] sqTron, int N ) {
		aux.setLength( 0 );

		for ( int i = 0; i < N; ++i ) {
			for ( int j = 0; j < N; ++j ) {
				aux.append( sqTron[i][j] );

				if ( j < N - 1 ) {
					aux.append( ' ' );
				}
			}

			aux.append( '\n' );
		}

		buffer.append( aux.toString() );
	}

	private int numRings( int N ) {
		return N / 2 + N % 2;
	}

	protected void flipRows( int[][] sq, int ring, int N ) {
		int topRow = ring;
		int bottomRow = N - ring - 1;
		int startCol = ring;
		int endCol = N - ring - 1;

		for ( int c = startCol; c <= endCol; ++c ) {
			int temp = sq[topRow][c];
			sq[topRow][c] = sq[bottomRow][c];
			sq[bottomRow][c] = temp;
		}
	}

	protected void flipCols( int[][] sq, int ring, int N ) {
		int leftCol = ring;
		int rightCol = N - ring - 1;
		int startRow = ring;
		int endRow = N - ring - 1;

		for ( int r = startRow; r <= endRow; ++r ) {
			int temp = sq[r][leftCol];
			sq[r][leftCol] = sq[r][rightCol];
			sq[r][rightCol] = temp;
		}
	}

	protected void flipHalfCols( int[][] sq, int ring, int N ) {
		int[] cols = new int[] { ring, N - ring - 1 };
		int startRow = ring + 1;
		//		int endRow = ( N - ring - 1 ) / 2;
		int endRow = ( N - ring ) / 2;
		int flips = ( endRow - startRow ) / 2;

		//		int endRow = ( N - ring ) / 2 - 1;

		//		if ( startRow > endRow ) {
		//			endRow = startRow;
		//		}

		for ( int col : cols ) {
			int bottomRow = N - ring - 2;

			int flipCount = flips;
			for ( int r = startRow; r <= endRow && flipCount > 0; ++r ) {
				int temp = sq[r][col];
				sq[r][col] = sq[bottomRow][col];
				sq[bottomRow][col] = temp;
				--bottomRow;
				--flipCount;
			}
		}
	}

	protected void flipHalfRows( int[][] sq, int ring, int N ) {
		int[] rows = new int[] { ring, N - ring - 1 };
		int startCol = ring + 1;
		int endCol = N - ring - 1;
		int flips = ( endCol - startCol ) / 2;

		for ( int row : rows ) {
			int leftCol = N - ring - 2;
			int flipCount = flips;

			for ( int c = startCol; c <= endCol && flipCount > 0; ++c ) {
				int temp = sq[row][c];
				sq[row][c] = sq[row][leftCol];
				sq[row][leftCol] = temp;
				--leftCol;
				--flipCount;
			}
		}
	}

	protected void upsideDown( int[][] sq, int ring, int N ) {
		flipRows( sq, ring, N );
		flipHalfCols( sq, ring, N );
	}

	protected void leftRight( int[][] sq, int ring, int N ) {
		flipCols( sq, ring, N );
		flipHalfRows( sq, ring, N );
	}

	protected void mainDiag( int[][] sq, int ring, int N ) {
		int startIdx = ring;
		int endIdx = N - ring - 1;
		int[] rowCopy = copyRow( startIdx, sq );

		for ( int col = startIdx; col <= endIdx; ++col ) {
			sq[startIdx][col] = sq[col][startIdx];
			sq[col][startIdx] = rowCopy[col];
		}

		rowCopy = copyRow( endIdx, sq );
		for ( int col = startIdx + 1; col <= endIdx; ++col ) {
			sq[endIdx][col] = sq[col][endIdx];
			sq[col][endIdx] = rowCopy[col];
		}
	}

	protected void inverseDiag( int[][] sq, int ring, int N ) {
		int startIdx = ring;
		int endIdx = N - ring - 1;
		int[] rowCopy = copyRow( startIdx, sq );

		int assCol = startIdx;
		for ( int col = endIdx; col >= startIdx; --col ) {
			sq[startIdx][assCol] = sq[col][endIdx];
			sq[col][endIdx] = rowCopy[assCol];
			++assCol;
		}

		int[] colCopy = copyCol( startIdx, sq );
		assCol = startIdx + 1;
		for ( int col = endIdx - 1; col > startIdx; --col ) {
			sq[assCol][startIdx] = sq[endIdx][col];
			sq[endIdx][col] = colCopy[assCol];
			++assCol;
		}
	}

	private int[] copyCol( int col, int[][] sq ) {
		int[] copy = new int[ sq.length ];

		for ( int r = 0; r < sq.length; ++r ) {
			copy[r] = sq[r][col];
		}

		return copy;
	}

	private int[] copyRow( int row, int[][] sq ) {
		int[] copy = new int[ sq.length ];
		System.arraycopy( sq[row], 0, copy, 0, sq.length );
		return copy;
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
