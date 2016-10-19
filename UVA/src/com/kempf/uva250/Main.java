package com.kempf.uva250;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.StringTokenizer;

class Main {
	private static final double EPS = 1e-8;
	private StringBuilder buffer = new StringBuilder( 16384 );
	private int R;
	private int C;
	private double[][] image;

	void solve() throws IOException {
		InputReader reader = new InputReader( System.in );

		int serial = 1;
		while ( true ) {
			R = reader.nextInt();
			C = reader.nextInt();

			if ( R == 0 && C == 0 ) {
				break;
			}

			buffer.append( "Case " ).append( serial++ ).append( ": center at (" );
			image = new double[ R ][ C ];
			for ( int r = 0; r < R; ++r ) {
				for ( int c = 0; c < C; ++c ) {
					image[r][c] = reader.nextDouble();
				}
			}

			buffer.append( row() ).append( ", " ).append( col() ).append( ")\n" );
		}

		System.out.print( buffer );
	}

	private int row() {
		double[] rowSums = new double[ R ];
		double delta = Double.MAX_VALUE;

		for ( int r = 0; r < R; ++r ) {
			for ( int c = 0; c < C; ++c ) {
				rowSums[r] += image[r][c];
			}
		}

		int br = 0;
		for ( int rowSplit = 0; rowSplit < R; ++rowSplit ) {
			double top = 0.0;
			double bottom = 0.0;

			for ( int r = 0; r < R; ++r ) {
				if ( r < rowSplit ) {
					top += rowSums[r];
				} else if ( r > rowSplit ) {
					bottom += rowSums[r];
				}
			}

			double localDelta = Math.abs( top - bottom );
			if ( localDelta < delta ) {
				br = rowSplit;
				delta = localDelta;
			} else if ( Math.abs( delta - localDelta ) < EPS ) {
				br = rowSplit;
			}
		}

		return br + 1;
	}

	private int col() {
		double[] colSums = new double[ C ];
		double delta = Double.MAX_VALUE;

		for ( int c = 0; c < C; ++c ) {
			for ( int r = 0; r < R; ++r ) {
				colSums[c] += image[r][c];
			}
		}

		int bc = 0;
		for ( int colSplit = 0; colSplit < C; ++colSplit ) {
			double left = 0.0;
			double right = 0.0;

			for ( int c = 0; c < C; ++c ) {
				if ( c < colSplit ) {
					left += colSums[c];
				} else if ( c > colSplit ) {
					right += colSums[c];
				}
			}

			double localDelta = Math.abs( left - right );
			if ( localDelta < delta ) {
				bc = colSplit;
				delta = localDelta;
			} else if ( Math.abs( delta - localDelta ) < EPS ) {
				bc = colSplit;
			}
		}

		return bc + 1;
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
