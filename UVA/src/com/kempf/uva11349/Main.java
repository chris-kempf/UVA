package com.kempf.uva11349;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.StringTokenizer;

class Main {

	void solve() throws IOException {
		InputReader reader = new InputReader( System.in );
		int cases = reader.nextInt();

		for ( int i = 1; i <= cases; ++i ) {
			reader.next();
			reader.next();
			int N = reader.nextInt();

			long[][] matrix = new long[ N ][ N ];
			for ( int r = 0; r < N; ++r ) {
				for ( int c = 0; c < N; ++c ) {
					matrix[r][c] = reader.nextLong();
				}
			}

			if ( symmetric( matrix, N ) ) {
				System.out.println( String.format( "Test #%d: Symmetric.", i ) );
			} else {
				System.out.println( String.format( "Test #%d: Non-symmetric.", i ) );
			}
		}
	}

	private boolean symmetric( long[][] matrix, int N ) {
		long[][] rotated = rotate180( matrix );

		for ( int r = 0; r < N; ++r ) {
			for ( int c = 0; c < N; ++c ) {
				if ( matrix[r][c] < 0 || matrix[c][r] < 0 || matrix[r][c] != rotated[r][c] ) {
					return false;
				}
			}
		}

		return true;
	}

	private long[][] rotate180( long[][] matrix ) {
		return rotate90( rotate90( matrix ) );
	}

	protected long[][] rotate90( long[][] matrix ) {
		int size = matrix.length;
		long[][] rot = new long[ size ][ size ];
		int curCol = size - 1;

		for ( int r = 0; r < size; ++r ) {
			for ( int c = 0; c < size; ++c ) {
				rot[c][curCol] = matrix[r][c];
			}

			--curCol;
		}

		return rot;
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

		public long nextLong() {
			String next = next();

			if ( next == null ) {
				return -1;
			}

			return Long.parseLong( next );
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
