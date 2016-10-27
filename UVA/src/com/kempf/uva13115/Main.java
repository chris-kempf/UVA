package com.kempf.uva13115;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.Arrays;
import java.util.StringTokenizer;

class Main {
	private StringBuilder buffer = new StringBuilder( 16384 );
	private boolean[] seen;
	private int[][] sudoku;
	private int N;

	void solve() throws IOException {
		InputReader reader = new InputReader( System.in );
		int T = reader.nextInt();

		for ( int t = 0; t < T; ++t ) {
			N = reader.nextInt();
			sudoku = new int[ N ][ N ];
			seen = new boolean[ N + 1 ];
			boolean good = true;

			for ( int r = 0; r < N; ++r ) {
				Arrays.fill( seen, false );

				for ( int n = 0; n < N; ++n ) {
					sudoku[r][n] = reader.nextInt();

					if ( seen[sudoku[r][n]] ) {
						good = false;
					}
					seen[sudoku[r][n]] = true;
				}
			}

			if ( good ) {
				good = validCols();

				if ( good ) {
					good = validQuads();
				}
			}

			buffer.append( good ? "yes" : "no" ).append( '\n' );
		}

		System.out.print( buffer );
	}

	private boolean validQuads() {
		int qs = (int) Math.sqrt( N );
		for ( int qr = 0; qr < qs; ++qr ) {
			for ( int qc = 0; qc < qs; ++qc ) {
				Arrays.fill( seen, false );

				for ( int r = qr * qs; r < ( qr + 1 ) * qs; ++r ) {
					for ( int c = qc * qs; c < ( qc + 1 ) * qs; ++c ) {
						if ( seen[sudoku[r][c]] ) {
							return false;
						}

						seen[sudoku[r][c]] = true;
					}
				}
			}
		}

		return true;
	}

	private boolean validCols() {
		for ( int c = 0; c < N; ++c ) {
			Arrays.fill( seen, false );

			for ( int r = 0; r < N; ++r ) {
				if ( seen[sudoku[r][c]] ) {
					return false;
				}

				seen[sudoku[r][c]] = true;
			}
		}

		return true;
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

		public long nextLong() {
			String next = next();

			if ( next == null ) {
				return -1;
			}

			return Long.parseLong( next );
		}

		public int nextInt() {
			String next = next();

			if ( next == null ) {
				return -1;
			}

			return Integer.parseInt( next );
		}
	}

	public static void main( String args[] ) throws IOException {
		new Main().solve();
	}

}
