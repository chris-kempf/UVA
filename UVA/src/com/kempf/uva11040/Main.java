package com.kempf.uva11040;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.Arrays;
import java.util.StringTokenizer;

class Main {
	private static final int[] countByRow = new int[] { 0, 1, 3, 6, 10, 15, 21, 28, 36 };

	void solve() throws IOException {
		InputReader reader = new InputReader( System.in );
		int cases = reader.nextInt();

		for ( int i = 0; i < cases; ++i ) {
			int[] tree = new int[ 45 ];

			for ( int row = 0; row < 9; row += 2 ) {
				for ( int col = 0; col < row + 1; col += 2 ) {
					tree[idx( row, col )] = reader.nextInt();
				}
			}

			for ( int row = 0; row < 9; row += 2 ) {
				for ( int col = 0; col < row + 1; col += 2 ) {
					if ( idx( row, col ) > 28 ) {
						break;
					}

					solveSubT( tree, idx( row, col ) );
				}
			}

			printTree( tree );
		}
	}

	private void solveSubT( int[] tree, int idx ) {
		int directLeft = leftChild( idx );
		int directRight = rightChild( idx );

		int leftsLeft = leftChild( directLeft );
		int rightsRight = rightChild( directRight );

		int middleBottom = ( tree[idx] - ( tree[leftsLeft] + tree[rightsRight] ) ) / 2;
		tree[rightChild( directLeft )] = middleBottom;

		tree[directLeft] = middleBottom + tree[leftsLeft];
		tree[directRight] = middleBottom + tree[rightsRight];
	}

	private void printTree( int[] tree ) {
		int printed = 0;
		int toPrint = 1;
		StringBuilder buffer = new StringBuilder( 256 );

		for ( int i = 0; i < tree.length; ++i ) {
			buffer.append( tree[i] );

			++printed;
			if ( printed == toPrint ) {
				buffer.append( '\n' );
				printed = 0;
				++toPrint;
			} else {
				buffer.append( ' ' );
			}
		}

		System.out.print( buffer );
	}

	private int leftChild( int idx ) {
		int childRow = Arrays.binarySearch( countByRow, idx );
		if ( childRow < 0 ) {
			childRow = -( childRow + 1 );
		} else {
			++childRow;
		}

		return idx + childRow;
	}

	private int rightChild( int idx ) {
		return leftChild( idx ) + 1;
	}

	private int idx( int row, int col ) {
		return countByRow[row] + col;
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
