package com.kempf.uva10016;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.StringTokenizer;

class Main {

	void solve() throws IOException {
		InputReader reader = new InputReader( System.in );
		int cases = reader.nextInt();
		int[][] sqTron = new int[ 101 ][ 101 ];

		for ( int i = 0; i < cases; ++i ) {
			int N = reader.nextInt();

			for ( int j = 0; j < N; ++j ) {
				for ( int k = 0; k < N; ++k ) {
					sqTron[j][k] = reader.nextInt();
				}
			}

			process( sqTron, N, reader );
		}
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

		printSquareltron( sqTron, N );
	}

	private void printSquareltron( int[][] sqTron, int N ) {
		StringBuilder buffer = new StringBuilder( 1024 );

		for ( int i = 0; i < N; ++i ) {
			for ( int j = 0; j < N; ++j ) {
				buffer.append( sqTron[i][j] );

				if ( j < N - 1 ) {
					buffer.append( ' ' );
				}
			}

			buffer.append( '\n' );
		}

		System.out.print( buffer );
	}

	private int numRings( int N ) {
		return N / 2 + N % 2;
	}

	private int getStart( int N, int ring ) {
		return numRings( N ) - ring;
	}

	private void flipRows( int[][] sqTron, int ringId, int N ) {
		
	}
	
	private void upsideDown( int[][] sqTron, int ring, int N ) {
		int start = getStart( N, ring );
		int end = ( N - start ) / 2;

//		if ( N % 2 == 0 ) {
//			--end;
//		}

		int endIdx = N - start - 1;
		int[] bracketIdxs = new int[] { start, N - start - 1 };

		for ( int r = start; r <= end; ++r ) {
			if ( r == start ) {
				for ( int c = start; c < N - start; ++c ) {
					int temp = sqTron[r][c];
					sqTron[r][c] = sqTron[endIdx][c];
					sqTron[endIdx][c] = temp;
				}
			} else {
				for ( int c : bracketIdxs ) {
					int temp = sqTron[r][c];
					sqTron[r][c] = sqTron[endIdx][c];
					sqTron[endIdx][c] = temp;
				}
			}

			--endIdx;
		}
	}

	private void leftRight( int[][] sqTron, int ring, int N ) {
		int start = getStart( N, ring );
		int end = ( N - start ) / 2;

//		if ( N % 2 == 0 ) {
//			--end;
//		}

		int endIdx = N - start - 1;
		int[] bracketIdxs = new int[] { start, N - start - 1 };

		for ( int c = start; c <= end; ++c ) {
			if ( c == start ) {
				for ( int r = start; r < N - start; ++r ) {
					int temp = sqTron[r][c];
					sqTron[r][c] = sqTron[r][endIdx];
					sqTron[r][endIdx] = temp;
				}
			} else {
				for ( int r : bracketIdxs ) {
					int temp = sqTron[r][c];
					sqTron[r][c] = sqTron[r][endIdx];
					sqTron[r][endIdx] = temp;
				}
			}

			--endIdx;
		}
	}

	private void mainDiag( int[][] sqTron, int ring, int N ) {
		int start = N - getStart( N, ring ) - 1;
		int end = getStart( N, ring );

		for ( int r = start; r >= end; --r ) {
			int temp = sqTron[r][end];
			sqTron[r][end] = sqTron[end][r];
			sqTron[end][r] = temp;
		}

		for ( int c = end + 1; c < start; ++c ) {
			int temp = sqTron[start][c];
			sqTron[start][c] = sqTron[c][start];
			sqTron[c][start] = temp;
		}
	}

	private void inverseDiag( int[][] sqTron, int ring, int N ) {
		int start = getStart( N, ring );
		int end = N - getStart( N, ring );
		int lastCol = end - 1;

		for ( int r = start; r < end; ++r ) {
			int temp = sqTron[start][r];
			sqTron[start][r] = sqTron[lastCol][end - 1];
			sqTron[lastCol][end - 1] = temp;
			--lastCol;
		}

		lastCol = end - 2;
		for ( int r = start + 1; r < end - 1; ++r ) {
			int temp = sqTron[r][start];
			sqTron[r][start] = sqTron[end - 1][lastCol];
			sqTron[end - 1][lastCol] = temp;
			--lastCol;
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
