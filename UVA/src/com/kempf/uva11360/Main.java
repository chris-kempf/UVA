package com.kempf.uva11360;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.StringTokenizer;

class Main {

	void solve() throws IOException {
		InputReader reader = new InputReader( System.in );
		int cases = reader.nextInt();
		StringBuilder buffer = new StringBuilder( 500 );

		for ( int i = 1; i <= cases; ++i ) {
			int N = reader.nextInt();
			byte[][] matrix = new byte[ N ][ N ];

			for ( int r = 0; r < N; ++r ) {
				String row = reader.next();

				for ( int c = 0; c < N; ++c ) {
					matrix[r][c] = (byte) ( row.charAt( c ) - '0' );
				}
			}

			performOps( matrix, reader, N );
			print( i, matrix, buffer, N );
		}
	}

	private void print( int caseId, byte[][] matrix, StringBuilder buffer, int N ) {
		buffer.setLength( 0 );

		buffer.append( "Case #" ).append( caseId ).append( '\n' );
		for ( int r = 0; r < N; ++r ) {
			for ( int c = 0; c < N; ++c ) {
				buffer.append( matrix[r][c] );
			}

			buffer.append( '\n' );
		}

		System.out.println( buffer );
	}

	private void performOps( byte[][] matrix, InputReader reader, int N ) {
		int ops = reader.nextInt();

		for ( int i = 0; i < ops; ++i ) {
			Op op = Op.valueOf( reader.next() );

			int a = -1;
			int b = -1;

			if ( op == Op.row || op == Op.col ) {
				a = reader.nextInt() - 1;
				b = reader.nextInt() - 1;
			}

			op.execute( matrix, N, a, b );
		}
	}

	private static enum Op {
		row {
			public void execute( byte[][] matrix, int N, int a, int b ) {
				byte[] temp = copyRow( a, matrix, N );
				System.arraycopy( matrix[b], 0, matrix[a], 0, N );
				System.arraycopy( temp, 0, matrix[b], 0, N );
			}
		},
		col {
			public void execute( byte[][] matrix, int N, int a, int b ) {
				byte[] temp = copyCol( a, matrix, N );
				byte[] bCol = copyCol( b, matrix, N );
				copyColIntoMatrix( a, bCol, matrix, N );
				copyColIntoMatrix( b, temp, matrix, N );
			}
		},
		inc {
			public void execute( byte[][] matrix, int N, int a, int b ) {
				for ( int r = 0; r < N; ++r ) {
					for ( int c = 0; c < N; ++c ) {
						++matrix[r][c];

						if ( matrix[r][c] == 10 ) {
							matrix[r][c] = 0;
						}
					}
				}
			}
		},
		dec {
			public void execute( byte[][] matrix, int N, int a, int b ) {
				for ( int r = 0; r < N; ++r ) {
					for ( int c = 0; c < N; ++c ) {
						--matrix[r][c];

						if ( matrix[r][c] == -1 ) {
							matrix[r][c] = 9;
						}
					}
				}
			}
		},
		transpose {
			public void execute( byte[][] matrix, int N, int a, int b ) {
				byte[][] copy = copyMatrix( matrix, N );

				for ( int r = 0; r < N; ++r ) {
					for ( int c = 0; c < N; ++c ) {
						matrix[r][c] = copy[c][r];
					}
				}
			}
		};

		private static void copyColIntoMatrix( int c, byte[] col, byte[][] matrix, int N ) {
			for ( int r = 0; r < N; ++r ) {
				matrix[r][c] = col[r];
			}
		}

		private static byte[] copyRow( int r, byte[][] matrix, int N ) {
			byte[] row = new byte[ N ];
			System.arraycopy( matrix[r], 0, row, 0, N );
			return row;
		}

		private static byte[][] copyMatrix( byte[][] matrix, int N ) {
			byte[][] copy = new byte[ N ][ N ];

			for ( int r = 0; r < N; ++r ) {
				System.arraycopy( matrix[r], 0, copy[r], 0, N );
			}

			return copy;
		}

		private static byte[] copyCol( int c, byte[][] matrix, int N ) {
			byte[] col = new byte[ N ];

			for ( int r = 0; r < N; ++r ) {
				col[r] = matrix[r][c];
			}

			return col;
		}

		public abstract void execute( byte[][] matrix, int N, int a, int b );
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
